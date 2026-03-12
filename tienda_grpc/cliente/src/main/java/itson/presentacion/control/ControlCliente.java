package itson.presentacion.control;

import itson.presentacion.modelo.ModeloCliente;

public class ControlCliente {

    private final ModeloCliente modelo;

    public ControlCliente(ModeloCliente modelo) {
        this.modelo = modelo;
    }

    public void clickCargarCatalogo() {
        modelo.cargarCatalogo();
    }

    public void clickAgregarAlCarrito(String productoId) {
        modelo.agregarAlCarrito(productoId);
    }

    public void clickIncrementar(String productoId) {
        modelo.incrementar(productoId);
    }

    public void clickDecrementar(String productoId) {
        modelo.decrementar(productoId);
    }

    public void clickEnviarCarrito() {
        modelo.enviarCarrito();
    }

    public void clickCerrarMensaje() {
        modelo.limpiarMensaje();
    }
}
