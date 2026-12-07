package it.alessandrocalista.abstractfactory.victorian;

import it.alessandrocalista.abstractfactory.CoffeeTable;

public class VictorianCoffeeTable implements CoffeeTable {
    @Override
    public void drinkCoffe() {
        System.out.println("Sipping coffee on the Victorian Coffee Table!");
    }
}
