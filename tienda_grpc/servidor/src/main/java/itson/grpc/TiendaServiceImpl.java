package itson.grpc;

import io.grpc.stub.StreamObserver;
import itson.entidades.Inventario;
import itson.entidades.Producto;
import itson.grpc.proto.*;
import itson.vista.IU_Servidor;

import java.util.HashMap;
import java.util.Map;

/**
 * Implementación del servicio gRPC TiendaService. Expone dos RPCs: -
 * ObtenerCatalogo : devuelve la lista de productos (sin stock) - EnviarCarrito
 * : valida, descuenta inventario y responde
 */
public class TiendaServiceImpl extends TiendaServiceGrpc.TiendaServiceImplBase {

    private final Inventario inventario = Inventario.get();
    private IU_Servidor vistaServidor;   

    public void setVista(IU_Servidor vista) {
        this.vistaServidor = vista;
    }

    @Override
    public void obtenerCatalogo(SolicitudVacia request,
            StreamObserver<ListaProductos> responseObserver) {
        log("Cliente solicitó el catálogo");

        ListaProductos.Builder builder = ListaProductos.newBuilder();

        for (Producto p : inventario.getCatalogo().values()) {
            builder.addProductos(
                    ProductoProto.newBuilder()
                            .setId(p.getId())
                            .setNombre(p.getNombre())
                            .setAutor(p.getAutor())
                            .setPrecio(p.getPrecio())
                            .build()
            );
        }

        responseObserver.onNext(builder.build());
        responseObserver.onCompleted();
    }

    @Override
    public void enviarCarrito(CarritoProto request,
            StreamObserver<RespuestaOrden> responseObserver) {

        String hilo = Thread.currentThread().getName();
        log("Carrito recibido en hilo: " + hilo);

        // 1. Validar carrito no vacío
        if (request.getItemsList().isEmpty()) {
            responder(responseObserver, false, "El carrito está vacío", "");
            log("Carrito vacío rechazado");
            return;
        }

        // 2. Validar que cada ítem tiene cantidad y precio > 0
        for (ItemCarritoProto item : request.getItemsList()) {
            if (item.getCantidad() <= 0) {
                responder(responseObserver, false,
                        "El producto '" + item.getNombre() + "' tiene cantidad inválida (" + item.getCantidad() + ")", "");
                log("Cantidad inválida en producto: " + item.getNombre());
                return;
            }
            if (item.getPrecio() <= 0) {
                responder(responseObserver, false,
                        "El producto '" + item.getNombre() + "' tiene precio inválido (" + item.getPrecio() + ")", "");
                log("Precio inválido en producto: " + item.getNombre());
                return;
            }
        }

        // 3. Construir mapa productoId → cantidad pedida
        Map<String, Integer> pedido = new HashMap<>();
        for (ItemCarritoProto item : request.getItemsList()) {
            pedido.merge(item.getProductoId(), item.getCantidad(), Integer::sum);
        }

        // 4. Intentar descontar del inventario 
        boolean exito = inventario.descontar(pedido);

        if (!exito) {
            // Encontrar cuál producto no tiene stock suficiente
            StringBuilder detalle = new StringBuilder("Stock insuficiente para: ");
            for (Map.Entry<String, Integer> e : pedido.entrySet()) {
                int disp = inventario.stockDe(e.getKey());
                if (disp < e.getValue()) {
                    String nombre = inventario.getCatalogo().containsKey(e.getKey())
                            ? inventario.getCatalogo().get(e.getKey()).getNombre()
                            : e.getKey();
                    detalle.append(nombre)
                            .append(" (pedido: ").append(e.getValue())
                            .append(", disponible: ").append(disp).append(") ");
                }
            }
            responder(responseObserver, false, detalle.toString(), "");
            log("" + detalle);
        } else {
            String idOrden = "ORD-" + System.currentTimeMillis();
            responder(responseObserver, true,
                    "Orden procesada correctamente. Total: $" + String.format("%.2f", request.getTotal()),
                    idOrden);
            log("Orden " + idOrden + " procesada. Total: $" + String.format("%.2f", request.getTotal()));
        }

        // 5. Notificar a la GUI del servidor
        if (vistaServidor != null) {
            javax.swing.SwingUtilities.invokeLater(() -> vistaServidor.actualizarInventario());
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void responder(StreamObserver<RespuestaOrden> obs,
            boolean exito, String mensaje, String idOrden) {
        obs.onNext(RespuestaOrden.newBuilder()
                .setExito(exito)
                .setMensaje(mensaje)
                .setIdOrden(idOrden)
                .build());
        obs.onCompleted();
    }

    private void log(String msg) {
        System.out.println("[SERVIDOR] " + msg);
        if (vistaServidor != null) {
            javax.swing.SwingUtilities.invokeLater(() -> vistaServidor.agregarLog(msg));
        }
    }
}
