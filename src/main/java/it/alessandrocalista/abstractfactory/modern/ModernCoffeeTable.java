package it.alessandrocalista.abstractfactory.modern;

import it.alessandrocalista.abstractfactory.CoffeeTable;

public class ModernCoffeeTable implements CoffeeTable {
    @Override
    public void drinkCoffe() {
        System.out.println("Sipping coffee on the Modern Coffee Table!");
    }
}
