package itson.entidades.DTOs;

public class ItemCarritoDTO {
    private final ProductoDTO producto;
    private int cantidad;

    public ItemCarritoDTO(ProductoDTO producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public ProductoDTO getProducto() { return producto; }
    public int getCantidad()         { return cantidad; }
    public void setCantidad(int c)   { this.cantidad = c; }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}
