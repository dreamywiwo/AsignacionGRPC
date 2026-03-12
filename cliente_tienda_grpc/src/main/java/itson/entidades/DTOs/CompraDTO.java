/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades.DTOs;

import java.util.List;

public class CompraDTO {
    private final List<ProductoEnCarritoDTO> productos;
    private final double total;
    private final TarjetaDTO tarjetaUsada;
    private final boolean pagada;
    private final String idTransaccion;
    
    public CompraDTO(List<ProductoEnCarritoDTO> productos, double total, TarjetaDTO tarjetaUsada, 
                    boolean pagada, String idTransaccion) {
        this.productos = productos;
        this.total = total;
        this.tarjetaUsada = tarjetaUsada;
        this.pagada = pagada;
        this.idTransaccion = idTransaccion;
    }

    public List<ProductoEnCarritoDTO> getProductos() {
        return productos;
    }

    public double getTotal() {
        return total;
    }

    public TarjetaDTO getTarjetaUsada() {
        return tarjetaUsada;
    }

    public boolean isPagada() {
        return pagada;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }
    
    // Método para generar ticket
    public String generarTicket() {
        if (!pagada || tarjetaUsada == null) {
            return "Compra no finalizada";
        }
        
        StringBuilder ticket = new StringBuilder();
        ticket.append("=== TICKET DE COMPRA ===\n\n");
        ticket.append("Productos:\n");
        for (ProductoEnCarritoDTO item : productos) {
            ticket.append("- ").append(item.getProducto().getNombre())
                  .append(" x").append(item.getCantidad())
                  .append(" - Autor: ").append(item.getProducto().getAutor())
                  .append(": $").append(item.getSubtotal()).append("\n");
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
}