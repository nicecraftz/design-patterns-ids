package it.alessandrocalista.abstractfactory;

public interface IFurnitureFactory {

    Chair createChair();

    CoffeeTable createCoffeeTable();

    Sofa createSofa();
}
