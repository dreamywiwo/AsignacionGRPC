/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package itson.presentacion.modelo;

import itson.entidades.DTOs.CompraDTO;
import itson.entidades.DTOs.ProductoDTO;
import itson.entidades.DTOs.TarjetaDTO;
import java.util.List;

/**
 *
 * @author Dana Chavez
 */
public interface IModelo {
    public List<ProductoDTO> obtenerProductos();
    public CompraDTO getCarrito();
    public List<TarjetaDTO> getTarjetasCliente();
    public TarjetaDTO getTarjetaSeleccionada();
    public CompraDTO getTicket();
    public String getMensaje();
    public boolean debeMostrarSeleccionTarjeta();
}
