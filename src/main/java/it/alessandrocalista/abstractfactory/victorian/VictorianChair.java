package it.alessandrocalista.abstractfactory.victorian;

import it.alessandrocalista.abstractfactory.Chair;

public class VictorianChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Sitting on the Victorian Chair!");
    }
}
