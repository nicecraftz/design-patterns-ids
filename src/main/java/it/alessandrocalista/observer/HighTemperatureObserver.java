package it.alessandrocalista.observer;

public class HighTemperatureObserver implements Observer {
    public static final int HIGH_TEMPERATURE = 27;

    @Override
    public void update(Publisher publisher) {
        double temperature = publisher.getTemperature();
        if(temperature < HIGH_TEMPERATURE) return;
        System.out.println("e' presente una temperatura alta nella stanza.");
    }
}
