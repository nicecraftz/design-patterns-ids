package it.alessandrocalista.abstractfactory;

import it.alessandrocalista.abstractfactory.modern.ModernChair;
import it.alessandrocalista.abstractfactory.modern.ModernCoffeeTable;
import it.alessandrocalista.abstractfactory.modern.ModernSofa;

public class ModernFurnitureFactory implements IFurnitureFactory {
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public CoffeeTable createCoffeeTable() {
        return new ModernCoffeeTable();
    }

    @Override
    public Sofa createSofa() {
        return new ModernSofa();
    }
}
