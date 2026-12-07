package it.alessandrocalista.abstractfactory.modern;

import it.alessandrocalista.abstractfactory.Chair;

import java.text.CharacterIterator;

public class ModernChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Sitting on the Modern Chair!");
    }
}
