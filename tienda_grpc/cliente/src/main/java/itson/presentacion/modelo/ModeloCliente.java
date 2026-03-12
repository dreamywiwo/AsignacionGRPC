package itson.presentacion.modelo;

import itson.entidades.DTOs.CarritoDTO;
import itson.entidades.DTOs.ProductoDTO;
import itson.grpc.TiendaClient;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo MVC del cliente.
 * Implementa el patrón Observer/Subject para notificar a las vistas.
 */
public class ModeloCliente implements ISubject {

    // ── Estado ────────────────────────────────────────────────────────────────
    private List<ProductoDTO> catalogo   = new ArrayList<>();
    private final CarritoDTO  carrito    = new CarritoDTO();
    private String            mensaje    = null;
    private boolean           exitoUltimaOperacion = false;
    private boolean           cargando   = false;

    // ── gRPC ──────────────────────────────────────────────────────────────────
    private final TiendaClient grpcClient;

    // ── Observers ─────────────────────────────────────────────────────────────
    private final List<IObserver> observers = new ArrayList<>();

    public ModeloCliente(TiendaClient client) {
        this.grpcClient = client;
    }

    // ── Acciones (llamadas por el controlador) ────────────────────────────────

    /** Carga el catálogo desde el servidor en un hilo separado. */
    public void cargarCatalogo() {
        cargando = true;
        mensaje  = null;
        notifyObservers();

        new Thread(() -> {
            List<ProductoDTO> productos = grpcClient.obtenerCatalogo();
            catalogo = productos;

            if (productos.isEmpty()) {
                mensaje = "No se pudo conectar al servidor o catálogo vacío.";
                exitoUltimaOperacion = false;
            } else {
                mensaje = null;
                exitoUltimaOperacion = true;
            }
            cargando = false;
            notifyObservers();
        }, "hilo-cargar-catalogo").start();
    }

    public void agregarAlCarrito(String productoId) {
        catalogo.stream()
            .filter(p -> p.getId().equals(productoId))
            .findFirst()
            .ifPresent(carrito::agregar);
        notifyObservers();
    }

    public void incrementar(String productoId) {
        carrito.incrementar(productoId);
        notifyObservers();
    }

    public void decrementar(String productoId) {
        carrito.decrementar(productoId);
        notifyObservers();
    }

    /** Envía el carrito al servidor en un hilo separado. */
    public void enviarCarrito() {
        if (carrito.isEmpty()) {
            mensaje = "El carrito está vacío.";
            exitoUltimaOperacion = false;
            notifyObservers();
            return;
        }

        cargando = true;
        mensaje  = null;
        notifyObservers();

        new Thread(() -> {
            Object[] resultado = grpcClient.enviarCarrito(carrito);
            boolean exito    = (boolean) resultado[0];
            String  msj      = (String)  resultado[1];
            String  idOrden  = (String)  resultado[2];

            exitoUltimaOperacion = exito;
            if (exito) {
                carrito.limpiar();
                mensaje = "✅ " + msj + (idOrden.isEmpty() ? "" : "\nID Orden: " + idOrden);
            } else {
                mensaje = "❌ " + msj;
            }
            cargando = false;
            notifyObservers();
        }, "hilo-enviar-carrito").start();
    }

    public void limpiarMensaje() {
        mensaje = null;
        notifyObservers();
    }

    // ── Getters (para la vista) ───────────────────────────────────────────────

    public List<ProductoDTO> getCatalogo()           { return new ArrayList<>(catalogo); }
    public CarritoDTO        getCarrito()             { return carrito; }
    public String            getMensaje()             { return mensaje; }
    public boolean           isExito()                { return exitoUltimaOperacion; }
    public boolean           isCargando()             { return cargando; }

    // ── Observer ──────────────────────────────────────────────────────────────

    @Override public void subscribe(IObserver o) { if (!observers.contains(o)) observers.add(o); }
    @Override public void unsubscribe(IObserver o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        for (IObserver o : observers) {
            javax.swing.SwingUtilities.invokeLater(() -> o.update(this));
        }
    }
}
