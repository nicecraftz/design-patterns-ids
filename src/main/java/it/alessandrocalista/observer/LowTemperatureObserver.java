package it.alessandrocalista.observer;

public class LowTemperatureObserver implements Observer {

    public static final int LOW_TEMPERATURE = 8;

    @Override
    public void update(Publisher publisher) {
        double temperature = publisher.getTemperature();
        if(temperature > LOW_TEMPERATURE) return;
        System.out.println("e' presente una temperatura bassa nella stanza.");
    }
}
