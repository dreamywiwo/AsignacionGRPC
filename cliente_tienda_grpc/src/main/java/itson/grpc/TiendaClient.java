/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;
import itson.entidades.DTOs.ProductoDTO;
import itson.entidades.DTOs.ProductoEnCarritoDTO;
import itson.grpc.proto.CarritoProto;
import itson.grpc.proto.ItemCarritoProto;
import itson.grpc.proto.ListaProductos;
import itson.grpc.proto.ProductoProto;
import itson.grpc.proto.RespuestaOrden;
import itson.grpc.proto.SolicitudVacia;
import itson.grpc.proto.TiendaServiceGrpc;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author Dana Chavez
 */
public class TiendaClient {

    private final ManagedChannel channel;
    private final TiendaServiceGrpc.TiendaServiceBlockingStub stub;

    public TiendaClient(String host, int port) {
        channel = ManagedChannelBuilder.forAddress(host, port).
                usePlaintext().build();
        stub = TiendaServiceGrpc.newBlockingStub(channel);
    }

    public List<ProductoDTO> obtenerCatalogo() {
        List<ProductoDTO> lista = new ArrayList<>();
        try {
            ListaProductos resp = stub.withDeadlineAfter(5, TimeUnit.SECONDS).obtenerCatalogo(SolicitudVacia.getDefaultInstance());

            for (ProductoProto p : resp.getProductosList()) {
                lista.add(new ProductoDTO(p.getId(), p.getNombre(), p.getAutor(), p.getPrecio()));
            }
        } catch (StatusRuntimeException e) {
            System.err.println("CLIENTE Error al obtener catalogo: " + e.getStatus());
        }

        return lista;
    }

    public Object[] enviarCarrito(List<ProductoEnCarritoDTO> items, double total) {
        try {
            CarritoProto.Builder builder = CarritoProto.newBuilder().setTotal(total);

            for (ProductoEnCarritoDTO item : items) {
                builder.addItems(
                        ItemCarritoProto.newBuilder().
                                setProductoId(item.getProducto().getId()).
                                setNombre(item.getProducto().getNombre()).
                                setPrecio(item.getProducto().getCosto()).
                                setCantidad(item.getCantidad()).
                                build()
                );
            }

            RespuestaOrden resp = stub.withDeadlineAfter(10, TimeUnit.SECONDS).enviarCarrito(builder.build());

            return new Object[]{resp.getExito(), resp.getMensaje(), resp.getIdOrden()};

        } catch (StatusRuntimeException e) {
            return new Object[]{false, "Error de conexión: " + e.getStatus().getDescription(), ""};
        }
    }
    
    public void cerrar() throws InterruptedException {
        channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    }
}


