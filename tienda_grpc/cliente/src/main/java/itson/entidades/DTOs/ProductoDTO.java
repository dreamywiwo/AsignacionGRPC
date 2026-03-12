package itson.entidades.DTOs;

public class ProductoDTO {
    private final String id;
    private final String nombre;
    private final String autor;
    private final double precio;

    public ProductoDTO(String id, String nombre, String autor, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.autor = autor;
        this.precio = precio;
    }

    public String getId()     { return id; }
    public String getNombre() { return nombre; }
    public String getAutor()  { return autor; }
    public double getPrecio() { return precio; }
}
