/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Compra {
    private String clienteId;
    private Map<Producto, Integer> productosCantidad; 
    private double total;
    private Tarjeta tarjetaUsada;
    private String idTransaccion;
    private boolean pagada;
    
    public Compra(String clienteId) {
        this.clienteId = clienteId;
        this.productosCantidad = new HashMap<>();
        this.total = 0.0;
        this.pagada = false;
    }
    
    // Agregar producto con cantidad específica
    public void agregarProducto(Producto producto, int cantidad) {
        int cantidadActual = productosCantidad.getOrDefault(producto, 0);
        productosCantidad.put(producto, cantidadActual + cantidad);
        this.total += producto.getCosto() * cantidad;
    }
    
    // Agregar un solo producto (cantidad = 1)
    public void agregarProducto(Producto producto) {
        agregarProducto(producto, 1);
    }
    
    // Incrementar cantidad de un producto
    public void incrementarCantidad(Producto producto) {
        agregarProducto(producto, 1);
    }
    
    // Decrementar cantidad de un producto
    public void decrementarCantidad(Producto producto) {
        if (productosCantidad.containsKey(producto)) {
            int cantidadActual = productosCantidad.get(producto);
            if (cantidadActual > 1) {
                productosCantidad.put(producto, cantidadActual - 1);
                this.total -= producto.getCosto();
            } else {
                // Si la cantidad es 1, eliminar el producto
                productosCantidad.remove(producto);
                this.total -= producto.getCosto();
            }
        }
    }
    
    // Obtener cantidad de un producto específico
    public int getCantidad(Producto producto) {
        return productosCantidad.getOrDefault(producto, 0);
    }
    
    // Obtener lista de productos 
    public List<Producto> getProductos() {
        return new ArrayList<>(productosCantidad.keySet());
    }
    
    // Obtener el mapa completo de productos con cantidades
    public Map<Producto, Integer> getProductosCantidad() {
        return productosCantidad;
    }
    
    public void limpiarCarrito() {
        this.productosCantidad.clear();
        this.total = 0.0;
        this.tarjetaUsada = null;
        this.pagada = false;
        this.idTransaccion = null;
    }
    
    /**
     * Genera la representación en texto del ticket de compra
     */
    public String generarTicket() {
        if (!pagada || tarjetaUsada == null) {
            return "Compra no finalizada";
        }
        
        StringBuilder ticket = new StringBuilder();
        ticket.append("=== TICKET DE COMPRA ===\n\n");
        ticket.append("Productos:\n");
        for (Map.Entry<Producto, Integer> entry : productosCantidad.entrySet()) {
            Producto producto = entry.getKey();
            int cantidad = entry.getValue();
            double subtotal = producto.getCosto() * cantidad;
            ticket.append("- ").append(producto.getNombre())
                  .append(" x").append(cantidad)
                  .append(" - Autor: ").append(producto.getAutor())
                  .append(": $").append(subtotal).append("\n");
        }
        ticket.append("\nTotal: $").append(total).append("\n\n");
        ticket.append("Datos de pago:\n");
        ticket.append("Tarjeta: ").append(tarjetaUsada.getNumero()).append("\n");
        ticket.append("Banco: ").append(tarjetaUsada.getBancoEmisor()).append("\n");
        ticket.append("Ciudad: ").append(tarjetaUsada.getCiudad()).append("\n");
        if (idTransaccion != null) {
            ticket.append("ID Transacción: ").append(idTransaccion).append("\n");
        }
        
        return ticket.toString();
    }

    public double getTotal() {
        return total;
    }

    public String getClienteId() {
        return clienteId;
    }

    public Tarjeta getTarjetaUsada() {
        return tarjetaUsada;
    }

    public void setTarjetaUsada(Tarjeta tarjetaUsada) {
        this.tarjetaUsada = tarjetaUsada;
    }

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(String idTransaccion) {
        this.idTransaccion = idTransaccion;
    }
}