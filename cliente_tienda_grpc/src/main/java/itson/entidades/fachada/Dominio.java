/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades.fachada;

import itson.entidades.Compra;
import itson.entidades.DTOs.ProductoDTO;
import itson.entidades.DTOs.ProductoEnCarritoDTO;
import itson.entidades.Producto;
import itson.entidades.Tarjeta;
import itson.grpc.TiendaClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Dana Chavez
 */
public class Dominio implements IDominio {

    private final TiendaClient grpcClient;
    private List<Producto> productos = new ArrayList<>();

    // Datos mock para tarjetas
    private List<Tarjeta> tarjetas = Arrays.asList(
            new Tarjeta("1", "1234-5678-9012-3456", "Banco Azteca", "Ciudad de México", "1"),
            new Tarjeta("2", "6543-2109-8765-4321", "BBVA", "Monterrey", "1"),
            new Tarjeta("3", "9876-5432-1098-7654", "Santander", "Guadalajara", "1")
    );

    private Compra carritoActual;

    public Dominio(TiendaClient grpcClient) {
        this.grpcClient = grpcClient;
    }

    @Override
    public Producto obtenerProductoPorId(String productoId) {
        return productos.stream()
                .filter(p -> p.getId().equals(productoId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Producto> obtenerTodosLosProductos() {
        if (productos.isEmpty()) {
            List<ProductoDTO> dtos = grpcClient.obtenerCatalogo();
            productos = new ArrayList<>();
            for (ProductoDTO dto : dtos) {
                productos.add(new Producto(
                        dto.getId(), dto.getNombre(), "",
                        dto.getAutor(), dto.getCosto()));
            }
        }
        return new ArrayList<>(productos);
    }

    @Override
    public List<Tarjeta> obtenerTarjetasCliente(String clienteId) {
        return tarjetas.stream()
                .filter(t -> t.getCliente().equals(clienteId))
                .toList();
    }

    @Override
    public Tarjeta obtenerDatosTarjeta(String tarjetaId) {
        return tarjetas.stream()
                .filter(t -> t.getId().equals(tarjetaId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void agregarProductoACarrito(String clienteId, Producto producto) {
        System.out.println("DEBUG Dominio: Agregando producto al carrito - " + producto.getNombre());

        if (carritoActual == null) {
            System.out.println("DEBUG Dominio: Creando nuevo carrito para cliente " + clienteId);
            carritoActual = new Compra(clienteId);
        }
        carritoActual.agregarProducto(producto);

        System.out.println("DEBUG Dominio: Carrito ahora tiene " + carritoActual.getProductos().size() + " productos");
    }

    @Override
    public Compra obtenerCarrito(String clienteId) {
        System.out.println("DEBUG Dominio: Obteniendo carrito para cliente " + clienteId);
        if (carritoActual != null) {
            System.out.println("DEBUG Dominio: Carrito devuelto con " + carritoActual.getProductos().size() + " productos");
        } else {
            System.out.println("DEBUG Dominio: Carrito es NULL");
        }
        return carritoActual;
    }

    @Override
    public void limpiarCarrito(String clienteId) {
        System.out.println("DEBUG Dominio.limpiarCarrito: Limpiando carrito para cliente " + clienteId);
        if (carritoActual != null && carritoActual.getClienteId().equals(clienteId)) {
            carritoActual = null; 
        }
    }

    @Override
    public Compra realizarPago(String clienteId, String tarjetaId) {
        Compra carrito = obtenerCarrito(clienteId);
        Tarjeta tarjeta = obtenerDatosTarjeta(tarjetaId);

        if (carrito == null || carrito.getProductos().isEmpty() || tarjeta == null) {
            return null;
        }

        List<ProductoEnCarritoDTO> items = new ArrayList<>();
        for (Map.Entry<Producto, Integer> e : carrito.getProductosCantidad().entrySet()) {
            ProductoDTO pDto = new ProductoDTO(
                    e.getKey().getId(), e.getKey().getNombre(),
                    e.getKey().getAutor(), e.getKey().getCosto()
            );
            items.add(new ProductoEnCarritoDTO(pDto, e.getValue()));
        }

        Object[] resp = grpcClient.enviarCarrito(items, carrito.getTotal());
        boolean exito = (boolean) resp[0];
        String mensaje = (String) resp[1];
        String idOrden = (String) resp[2];

        if (!exito) {
            ultimoMensajeError = mensaje;
            return null;
        }

        Compra ticket = new Compra(clienteId);
        for (Map.Entry<Producto, Integer> e : carrito.getProductosCantidad().entrySet()) {
            ticket.agregarProducto(e.getKey(), e.getValue());
        }
        ticket.setTarjetaUsada(tarjeta);
        ticket.setPagada(true);
        ticket.setIdTransaccion(idOrden.isEmpty() ? "TXN-" + System.currentTimeMillis() : idOrden);

        limpiarCarrito(clienteId);
        ultimoMensajeError = null;
        return ticket;
    }

    private String ultimoMensajeError = null;

    public String getUltimoMensajeError() {
        return ultimoMensajeError;
    }

    @Override
    public boolean validarCarritoNoVacio(String clienteId) {
        Compra carrito = obtenerCarrito(clienteId);
        return carrito != null && !carrito.getProductos().isEmpty();
    }

    @Override
    public void incrementarCantidadProducto(String clienteId, String productoId) {
        Compra carrito = obtenerCarrito(clienteId);
        Producto producto = obtenerProductoPorId(productoId);
        if (carrito != null && producto != null) {
            carrito.incrementarCantidad(producto);
        }
    }

    @Override
    public void decrementarCantidadProducto(String clienteId, String productoId) {
        Compra carrito = obtenerCarrito(clienteId);
        Producto producto = obtenerProductoPorId(productoId);
        if (carrito != null && producto != null) {
            carrito.decrementarCantidad(producto);
        }
    }
}
