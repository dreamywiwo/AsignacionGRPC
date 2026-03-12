package itson.presentacion;

import itson.grpc.TiendaClient;
import itson.presentacion.control.ControlCliente;
import itson.presentacion.modelo.ModeloCliente;
import itson.presentacion.vista.IU_Cliente;

import javax.swing.*;

/**
 * Punto de entrada del cliente.
 * Lanza una o varias instancias de la GUI del cliente,
 * cada una con su propio canal gRPC (para simular varios clientes).
 */
public class ClienteMain {

    public static void main(String[] args) {
        // Pedir cuántos clientes simular
        String input = JOptionPane.showInputDialog(
            null,
            "¿Cuántos clientes deseas abrir?\n(1–5)",
            "Tienda de Libros – gRPC",
            JOptionPane.QUESTION_MESSAGE
        );

        int numClientes = 1;
        try {
            numClientes = Integer.parseInt(input.trim());
            numClientes = Math.max(1, Math.min(numClientes, 5));
        } catch (Exception ignored) {}

        final int total = numClientes;

        SwingUtilities.invokeLater(() -> {
            for (int i = 1; i <= total; i++) {
                String nombre = "Cliente " + i;
                abrirCliente(nombre, i);
            }
        });
    }

    private static void abrirCliente(String nombre, int offset) {
        TiendaClient grpcClient = new TiendaClient("localhost", 9090);
        ModeloCliente modelo    = new ModeloCliente(grpcClient);
        ControlCliente control  = new ControlCliente(modelo);
        IU_Cliente vista        = new IU_Cliente(control, nombre);

        modelo.subscribe(vista);

        // Desplazar ventanas para que no se solapen
        vista.setLocation(100 + (offset - 1) * 80, 80 + (offset - 1) * 50);
        vista.setVisible(true);
    }
}
