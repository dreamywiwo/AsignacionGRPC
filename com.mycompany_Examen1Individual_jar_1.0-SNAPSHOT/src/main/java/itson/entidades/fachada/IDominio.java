/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package itson.entidades.fachada;

import itson.entidades.Compra;
import itson.entidades.Producto;
import itson.entidades.Tarjeta;
import java.util.List;

/**
 * Interfaz que actúa como fachada para las entidades del dominio.
 * Define los métodos necesarios para las operaciones de compra de productos.
 */
public interface IDominio {
    
    /**
     * Obtiene un producto por su identificador
     * @param productoId Identificador del producto
     * @return Producto encontrado o null si no existe
     */
    Producto obtenerProductoPorId(String productoId);
    
    /**
     * Obtiene todos los productos disponibles
     * @return Lista de todos los productos
     */
    List<Producto> obtenerTodosLosProductos();
    
    /**
     * Obtiene las tarjetas asociadas a un cliente
     * @param clienteId Identificador del cliente
     * @return Lista de tarjetas del cliente
     */
    List<Tarjeta> obtenerTarjetasCliente(String clienteId);
    
    /**
     * Obtiene los datos completos de una tarjeta específica
     * @param tarjetaId Identificador de la tarjeta
     * @return Tarjeta con todos sus datos
     */
    Tarjeta obtenerDatosTarjeta(String tarjetaId);
    
    /**
     * Agrega un producto al carrito de compras del cliente
     * @param clienteId Identificador del cliente
     * @param producto Producto a agregar
     */
    void agregarProductoACarrito(String clienteId, Producto producto);
    
    /**
     * Obtiene el carrito de compras actual del cliente
     * @param clienteId Identificador del cliente
     * @return Compra que representa el carrito actual
     */
    Compra obtenerCarrito(String clienteId);
    
    /**
     * Limpia el carrito de compras del cliente
     * @param clienteId Identificador del cliente
     */
    void limpiarCarrito(String clienteId);
    
    /**
     * Genera un ticket de compra para el cliente con la tarjeta seleccionada
     * @param clienteId Identificador del cliente
     * @param tarjetaId Identificador de la tarjeta seleccionada
     * @return Ticket generado con los datos de la compra
     */
    Compra realizarPago(String clienteId, String tarjetaId);
    
    /**
     * Valida que el carrito del cliente no esté vacío
     * @param clienteId Identificador del cliente
     * @return true si el carrito no está vacío, false en caso contrario
     */
    boolean validarCarritoNoVacio(String clienteId);
    
    void incrementarCantidadProducto(String clienteId, String productoId);
    void decrementarCantidadProducto(String clienteId, String productoId);
    
    public abstract String getUltimoMensajeError();
}
