package itson.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import itson.vista.IU_Servidor;

import javax.swing.*;

/**
 * Punto de entrada del servidor. Arranca la GUI y el servidor gRPC en el puerto
 * 9090.
 */
public class ServidorMain {

    public static void main(String[] args) throws Exception {

        IU_Servidor[] vistaRef = new IU_Servidor[1];
        SwingUtilities.invokeAndWait(() -> {
            IU_Servidor vista = new IU_Servidor();
            vista.setVisible(true);
            vista.agregarLog("Iniciando servidor gRPC en puerto 9090");
            vistaRef[0] = vista;
        });

        IU_Servidor vista = vistaRef[0];

        // 2. Configurar e iniciar el servidor gRPC
        TiendaServiceImpl servicio = new TiendaServiceImpl();
        servicio.setVista(vista);

        Server servidor = ServerBuilder.forPort(9090)
                .addService(servicio)
                .build()
                .start();

        SwingUtilities.invokeLater(() -> {
            vista.setEstado("En línea – Puerto 9090", new java.awt.Color(0xA5FFB5));
        });

        System.out.println("[SERVIDOR] Escuchando en puerto 9090");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            servidor.shutdown();
        }));

        servidor.awaitTermination();
    }
}
