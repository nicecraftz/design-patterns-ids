package it.alessandrocalista.observer;

public class ObserverMain {
    public static void main(String[] args) {
        Publisher termostato = new Publisher();
        termostato.setTemperature(20);
        termostato.subscribe(new HighTemperatureObserver());
        termostato.setTemperature(28);
        termostato.subscribe(new LowTemperatureObserver());
        termostato.setTemperature(7);
    }
}
