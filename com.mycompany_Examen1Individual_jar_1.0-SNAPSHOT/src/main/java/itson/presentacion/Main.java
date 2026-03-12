package itson.presentacion;

import itson.entidades.fachada.Dominio;
import itson.entidades.fachada.IDominio;
import itson.grpc.TiendaClient;
import itson.presentacion.control.ControlComprarProducto;
import itson.presentacion.modelo.Modelo;
import itson.presentacion.vista.IU_ComprarProducto;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {

            String input = JOptionPane.showInputDialog(
                null,
                "¿Cuántos clientes deseas abrir? (1-5)",
                "Tienda de Libros",
                JOptionPane.QUESTION_MESSAGE
            );

            int numClientes = 1;
            try {
                numClientes = Integer.parseInt(input.trim());
                numClientes = Math.max(1, Math.min(numClientes, 5));
            } catch (Exception ignored) {}

            for (int i = 1; i <= numClientes; i++) {
                abrirCliente(i);
            }
        });
    }

    private static void abrirCliente(int numero) {
        TiendaClient grpcClient = new TiendaClient("localhost", 9090);
        IDominio dominio = new Dominio(grpcClient);
        Modelo modelo = new Modelo(dominio);
        ControlComprarProducto control = new ControlComprarProducto(modelo);
        IU_ComprarProducto vista = new IU_ComprarProducto(control);

        vista.setTitle("Tienda de Libros – Cliente " + numero);

        vista.setLocation(100 + (numero - 1) * 60, 80 + (numero - 1) * 40);

        modelo.subscribe(vista);
        vista.setVisible(true);
        modelo.cargarCatalogo(); 
        vista.update(modelo);
    }
}