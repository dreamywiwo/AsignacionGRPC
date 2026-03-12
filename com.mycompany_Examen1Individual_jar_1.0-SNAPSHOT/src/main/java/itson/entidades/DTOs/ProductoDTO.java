/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades.DTOs;

public class ProductoDTO {
    private final String id;
    private final String nombre;
    private final String autor;
    private final double costo;
    
    public ProductoDTO(String id, String nombre, String autor, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.autor = autor;
        this.costo = costo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public double getCosto() {
        return costo;
    }
}