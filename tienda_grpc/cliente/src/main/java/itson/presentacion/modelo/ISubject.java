package itson.presentacion.modelo;

public interface ISubject {
    void subscribe(IObserver o);
    void unsubscribe(IObserver o);
    void notifyObservers();
}
