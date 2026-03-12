/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package itson.presentacion.modelo;

/**
 *
 * @author Dana Chavez
 */
public interface ISubject {
    public void subscribe(IObserver observer);
    public void notify(IObserver observer);
    public void notifyObservers();
}
