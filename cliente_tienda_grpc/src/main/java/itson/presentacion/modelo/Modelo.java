/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.presentacion.modelo;

import itson.entidades.Compra;
import itson.entidades.DTOs.CompraDTO;
import itson.entidades.DTOs.ProductoDTO;
import itson.entidades.DTOs.ProductoEnCarritoDTO;
import itson.entidades.DTOs.TarjetaDTO;
import itson.entidades.Producto;
import itson.entidades.Tarjeta;
import itson.entidades.fachada.IDominio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Modelo implements IModelo, ISubject {

    private IDominio dominio;
    private Compra carrito;
    private List<Tarjeta> tarjetasCliente;
    private Tarjeta tarjetaSeleccionada;
    private Compra ticket;
    private String mensaje;

    private List<IObserver> observers = new ArrayList<>();
    private boolean mostrarSeleccionTarjeta = false;

    public Modelo(IDominio dominio) {
        this.dominio = dominio;
    }

    public void agregarProductoAlCarrito(String productoId, String clienteId) {
        System.out.println("=== DEBUG AGREGAR PRODUCTO ===");
        System.out.println("Producto ID: " + productoId);
        System.out.println("Cliente ID: " + clienteId);

        Producto producto = dominio.obtenerProductoPorId(productoId);
        if (producto != null) {
            System.out.println("Producto encontrado: " + producto.getNombre() + " - $" + producto.getCosto());

            dominio.agregarProductoACarrito(clienteId, producto);
            this.carrito = dominio.obtenerCarrito(clienteId);

            if (this.carrito != null) {
                System.out.println("Carrito actualizado:");
                System.out.println("Total productos: " + this.carrito.getProductos().size());
                System.out.println("Total compra: $" + this.carrito.getTotal());

                // Debug detallado de productos en carrito
                for (Producto p : this.carrito.getProductos()) {
                    System.out.println(" - " + p.getNombre() + " (ID: " + p.getId() + ")");
                }
            }
        } else {
            System.out.println("Producto no encontrado para ID: " + productoId);
        }

        notifyObservers();
    }

    public void procederPago(String clienteId) {

        this.carrito = dominio.obtenerCarrito(clienteId);
        if (carrito == null || carrito.getProductos().isEmpty()) {
            this.mensaje = "El carrito está vacío";
            this.mostrarSeleccionTarjeta = false;
        } else {
            this.tarjetasCliente = dominio.obtenerTarjetasCliente(clienteId);
            this.mensaje = null;
            this.mostrarSeleccionTarjeta = true;

        }
        notifyObservers();
    }

    public void seleccionarTarjeta(String tarjetaId) {

        this.tarjetaSeleccionada = dominio.obtenerDatosTarjeta(tarjetaId);
        this.mostrarSeleccionTarjeta = false;

        notifyObservers();
    }

    public void pagar(String clienteId) {
        if (tarjetaSeleccionada != null) {
            this.ticket = dominio.realizarPago(clienteId, tarjetaSeleccionada.getId());

            if (this.ticket == null) {
                String errorServidor = dominio.getUltimoMensajeError();
                this.mensaje = errorServidor != null ? errorServidor : "No se pudo procesar la orden";
            }

            this.tarjetaSeleccionada = null;
            this.tarjetasCliente = null;
            this.mostrarSeleccionTarjeta = false;
            this.carrito = dominio.obtenerCarrito(clienteId);
        } else {
            this.mensaje = "No hay tarjeta seleccionada";
        }
        notifyObservers();
    }

    public void limpiarError() {
        this.mensaje = null;
        this.tarjetaSeleccionada = null;
        this.tarjetasCliente = null;
        this.ticket = null;
        this.mostrarSeleccionTarjeta = false;
        notifyObservers();
    }

    public void incrementarCantidadProducto(String productoId, String clienteId) {
        dominio.incrementarCantidadProducto(clienteId, productoId);
        this.carrito = dominio.obtenerCarrito(clienteId);
        notifyObservers();
    }

    public void decrementarCantidadProducto(String productoId, String clienteId) {
        dominio.decrementarCantidadProducto(clienteId, productoId);
        this.carrito = dominio.obtenerCarrito(clienteId);
        notifyObservers();
    }

    public void limpiarSeleccionTarjeta() {
        this.tarjetaSeleccionada = null;
        this.tarjetasCliente = null;
        this.mostrarSeleccionTarjeta = false;
        notifyObservers();
    }

    public void cargarCatalogo() {
        dominio.obtenerTodosLosProductos();
        notifyObservers();
    }

    // Métodos de la interfaz IModelo 
    @Override
    public List<ProductoDTO> obtenerProductos() {
        return dominio.obtenerTodosLosProductos().stream()
                .map(this::convertirProductoADTO)
                .collect(Collectors.toList());
    }

    @Override
    public CompraDTO getCarrito() {
        return convertirCompraADTO(carrito);
    }

    @Override
    public List<TarjetaDTO> getTarjetasCliente() {
        if (tarjetasCliente == null) {
            return null;
        }
        return tarjetasCliente.stream()
                .map(this::convertirTarjetaADTO)
                .collect(Collectors.toList());
    }

    @Override
    public TarjetaDTO getTarjetaSeleccionada() {
        return tarjetaSeleccionada != null
                ? convertirTarjetaADTO(tarjetaSeleccionada) : null;
    }

    @Override
    public CompraDTO getTicket() {
        return convertirCompraADTO(ticket);
    }

    @Override
    public String getMensaje() {
        return mensaje;
    }

    @Override
    public boolean debeMostrarSeleccionTarjeta() {
        return mostrarSeleccionTarjeta;
    }

    // Métodos de conversión de Entidades a DTOs
    private ProductoDTO convertirProductoADTO(Producto producto) {
        if (producto == null) {
            return null;
        }
        return new ProductoDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getAutor(),
                producto.getCosto()
        );
    }

    private TarjetaDTO convertirTarjetaADTO(Tarjeta tarjeta) {
        if (tarjeta == null) {
            return null;
        }
        return new TarjetaDTO(
                tarjeta.getId(),
                tarjeta.getNumero(),
                tarjeta.getBancoEmisor(),
                tarjeta.getCiudad()
        );
    }

    private CompraDTO convertirCompraADTO(Compra compra) {
        if (compra == null) {
            return null;
        }

        List<ProductoEnCarritoDTO> productosDTO = new ArrayList<>();
        for (Map.Entry<Producto, Integer> entry : compra.getProductosCantidad().entrySet()) {
            ProductoDTO productoDTO = convertirProductoADTO(entry.getKey());
            int cantidad = entry.getValue();
            productosDTO.add(new ProductoEnCarritoDTO(productoDTO, cantidad));
        }

        TarjetaDTO tarjetaDTO = compra.getTarjetaUsada() != null
                ? convertirTarjetaADTO(compra.getTarjetaUsada()) : null;

        return new CompraDTO(
                productosDTO,
                compra.getTotal(),
                tarjetaDTO,
                compra.isPagada(),
                compra.getIdTransaccion()
        );
    }

    // Métodos del patrón Observer
    @Override
    public void subscribe(IObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void notify(IObserver observer) {
        observer.update(this);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(this);
        }
    }

    public void limpiarEstadoCompra() {
        this.tarjetaSeleccionada = null;
        this.tarjetasCliente = null;
        this.ticket = null;
        this.mensaje = null;
        this.mostrarSeleccionTarjeta = false;
        this.carrito = null;
        notifyObservers();
    }
}
