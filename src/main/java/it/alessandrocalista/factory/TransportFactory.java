package it.alessandrocalista.factory;

public class TransportFactory {

    public enum TransportType {
        SHIP, TRUCK
    }

    public Transport getTransport(TransportType type) {
        if(type == TransportType.SHIP) return new Ship();
        return new Truck();
    }
}
