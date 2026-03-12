package itson.entidades.DTOs;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarritoDTO {
    private final List<ItemCarritoDTO> items = new ArrayList<>();

    public void agregar(ProductoDTO producto) {
        Optional<ItemCarritoDTO> existente = items.stream()
            .filter(i -> i.getProducto().getId().equals(producto.getId()))
            .findFirst();

        if (existente.isPresent()) {
            existente.get().setCantidad(existente.get().getCantidad() + 1);
        } else {
            items.add(new ItemCarritoDTO(producto, 1));
        }
    }

    public void incrementar(String productoId) {
        items.stream()
            .filter(i -> i.getProducto().getId().equals(productoId))
            .findFirst()
            .ifPresent(i -> i.setCantidad(i.getCantidad() + 1));
    }

    public void decrementar(String productoId) {
        items.stream()
            .filter(i -> i.getProducto().getId().equals(productoId))
            .findFirst()
            .ifPresent(i -> {
                if (i.getCantidad() > 1) {
                    i.setCantidad(i.getCantidad() - 1);
                } else {
                    items.removeIf(it -> it.getProducto().getId().equals(productoId));
                }
            });
    }

    public void limpiar() { items.clear(); }

    public boolean isEmpty() { return items.isEmpty(); }

    public List<ItemCarritoDTO> getItems() { return new ArrayList<>(items); }

    public double getTotal() {
        return items.stream().mapToDouble(ItemCarritoDTO::getSubtotal).sum();
    }
}
