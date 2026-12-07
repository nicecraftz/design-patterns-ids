package it.alessandrocalista.abstractfactory;

import it.alessandrocalista.abstractfactory.victorian.VictorianChair;
import it.alessandrocalista.abstractfactory.victorian.VictorianCoffeeTable;
import it.alessandrocalista.abstractfactory.victorian.VictorianSofa;

public class VictorianFurnitureFactory implements IFurnitureFactory {
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public CoffeeTable createCoffeeTable() {
        return new VictorianCoffeeTable();
    }

    @Override
    public Sofa createSofa() {
        return new VictorianSofa();
    }
}
