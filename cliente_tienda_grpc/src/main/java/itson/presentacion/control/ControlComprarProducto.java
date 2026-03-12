/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.presentacion.control;

import itson.presentacion.modelo.Modelo;

public class ControlComprarProducto {

    private Modelo modelo;

    public ControlComprarProducto(Modelo modelo) {
        this.modelo = modelo;
    }

    public void clickAgregarProductoAlCarrito(String productoId, String clienteId) {
        modelo.agregarProductoAlCarrito(productoId, clienteId);
    }

    public void clickProcederPago(String clienteId) {
        modelo.procederPago(clienteId);
    }

    public void clickSeleccionarTarjeta(String tarjetaId) {
        modelo.seleccionarTarjeta(tarjetaId);
    }

    public void clickPagar(String clienteId) {
        modelo.pagar(clienteId);
    }

    public void incrementarCantidadProducto(String productoId, String clienteId) {
        modelo.incrementarCantidadProducto(productoId, clienteId);
    }

    public void decrementarCantidadProducto(String productoId, String clienteId) {
        modelo.decrementarCantidadProducto(productoId, clienteId);
    }

    public void limpiarSeleccionTarjeta() {
        modelo.limpiarSeleccionTarjeta();
    }

    public void limpiarParaNuevaCompra() {
        modelo.limpiarEstadoCompra();
    }

    public void limpiarError() {
        modelo.limpiarError();
    }
}
