package itson.entidades;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Inventario del servidor. Mantiene la lista de productos y su
 * stock disponible.
 */
public class Inventario {

    private static final Map<String, Producto> CATALOGO;

    static {
        Map<String, Producto> m = new LinkedHashMap<>();
        m.put("1", new Producto("1", "El Principito", "Antoine de Saint-Exupéry", 150.0));
        m.put("2", new Producto("2", "Cien años de soledad", "Gabriel García Márquez", 300.0));
        m.put("3", new Producto("3", "1984", "George Orwell", 200.0));
        m.put("4", new Producto("4", "Don Quijote de la Mancha", "Miguel de Cervantes", 250.0));
        m.put("5", new Producto("5", "Fahrenheit 451", "Ray Bradbury", 180.0));
        CATALOGO = Collections.unmodifiableMap(m);
    }

    private final Map<String, Integer> stock = new ConcurrentHashMap<>();

    private static final Inventario INSTANCIA = new Inventario();

    private Inventario() {
        CATALOGO.keySet().forEach(id -> stock.put(id, 10));
    }

    public static Inventario get() {
        return INSTANCIA;
    }

    public Map<String, Producto> getCatalogo() {
        return CATALOGO;
    }

    public Map<String, Integer> getStock() {
        return Collections.unmodifiableMap(stock);
    }

    public int stockDe(String productoId) {
        return stock.getOrDefault(productoId, 0);
    }

    public synchronized boolean descontar(Map<String, Integer> cantidades) {
        for (Map.Entry<String, Integer> e : cantidades.entrySet()) {
            int disponible = stock.getOrDefault(e.getKey(), 0);
            if (disponible < e.getValue()) {
                return false;
            }
        }
        cantidades.forEach((id, cant) -> stock.merge(id, -cant, Integer::sum));
        return true;
    }

    public synchronized void reset() {
        CATALOGO.keySet().forEach(id -> stock.put(id, 10));
    }
}
