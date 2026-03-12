package itson.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;
import itson.entidades.DTOs.CarritoDTO;
import itson.entidades.DTOs.ItemCarritoDTO;
import itson.entidades.DTOs.ProductoDTO;
import itson.grpc.proto.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Wrapper del stub gRPC para el cliente.
 * Abstrae la comunicación con el servidor.
 */
public class TiendaClient {

    private final ManagedChannel channel;
    private final TiendaServiceGrpc.TiendaServiceBlockingStub stub;

    public TiendaClient(String host, int port) {
        channel = ManagedChannelBuilder.forAddress(host, port)
                .usePlaintext()
                .build();
        stub = TiendaServiceGrpc.newBlockingStub(channel);
    }

    /** Obtiene el catálogo de productos desde el servidor. */
    public List<ProductoDTO> obtenerCatalogo() {
        List<ProductoDTO> lista = new ArrayList<>();
        try {
            ListaProductos respuesta = stub
                .withDeadlineAfter(5, TimeUnit.SECONDS)
                .obtenerCatalogo(SolicitudVacia.getDefaultInstance());

            for (ProductoProto p : respuesta.getProductosList()) {
                lista.add(new ProductoDTO(p.getId(), p.getNombre(), p.getAutor(), p.getPrecio()));
            }
        } catch (StatusRuntimeException e) {
            System.err.println("[CLIENTE] Error al obtener catálogo: " + e.getStatus());
        }
        return lista;
    }

    /**
     * Envía el carrito al servidor.
     * @return arreglo [exito(boolean), mensaje(String), idOrden(String)]
     */
    public Object[] enviarCarrito(CarritoDTO carrito) {
        try {
            CarritoProto.Builder builder = CarritoProto.newBuilder()
                .setTotal(carrito.getTotal());

            for (ItemCarritoDTO item : carrito.getItems()) {
                builder.addItems(
                    ItemCarritoProto.newBuilder()
                        .setProductoId(item.getProducto().getId())
                        .setNombre(item.getProducto().getNombre())
                        .setPrecio(item.getProducto().getPrecio())
                        .setCantidad(item.getCantidad())
                        .build()
                );
            }

            RespuestaOrden resp = stub
                .withDeadlineAfter(10, TimeUnit.SECONDS)
                .enviarCarrito(builder.build());

            return new Object[]{ resp.getExito(), resp.getMensaje(), resp.getIdOrden() };

        } catch (StatusRuntimeException e) {
            return new Object[]{ false, "Error de conexión: " + e.getStatus().getDescription(), "" };
        }
    }

    public void cerrar() throws InterruptedException {
        channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    }
}
