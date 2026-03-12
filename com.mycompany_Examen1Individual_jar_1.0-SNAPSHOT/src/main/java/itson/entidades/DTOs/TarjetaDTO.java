/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades.DTOs;

/**
 *
 * @author Dana Chavez
 */
public class TarjetaDTO {
    private final String id;
    private final String numero;
    private final String bancoEmisor;
    private final String ciudad;
    
    public TarjetaDTO(String id, String numero, String bancoEmisor, String ciudad) {
        this.id = id;
        this.numero = numero;
        this.bancoEmisor = bancoEmisor;
        this.ciudad = ciudad;
    }
    
    public String getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public String getBancoEmisor() {
        return bancoEmisor;
    }

    public String getCiudad() {
        return ciudad;
    }
}
