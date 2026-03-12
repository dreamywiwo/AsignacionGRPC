/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.entidades;

/**
 *
 * @author Dana Chavez
 */
public class Tarjeta {
    private String id;
    private String numero;
    private String bancoEmisor;
    private String ciudad;
    private String clienteId;

    public Tarjeta(String id, String numero, String bancoEmisor, String ciudad, String clienteId) {
        this.id = id;
        this.numero = numero;
        this.bancoEmisor = bancoEmisor;
        this.ciudad = ciudad;
        this.clienteId = clienteId;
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

    public String getCliente() {
        return clienteId;
    }
    
}
