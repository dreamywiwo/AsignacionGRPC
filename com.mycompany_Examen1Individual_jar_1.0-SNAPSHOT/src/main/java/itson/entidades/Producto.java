/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades;

/**
 *
 * @author Dana Chavez
 */
public class Producto {
    private String id;
    private String nombre;
    private String imagen;
    private String autor;
    private double costo;

    public Producto(String id, String nombre, String imagen, String autor, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.imagen = imagen;
        this.autor = autor;
        this.costo = costo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public String getAutor() {
        return autor;
    }

    public double getCosto() {
        return costo;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Producto otroProducto = (Producto) obj;
        return this.id != null && this.id.equals(otroProducto.id); 
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
    
}
