package it.alessandrocalista.composite;

public class Product implements Component {
    private final int price;

    public Product(int price) {
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }
}
