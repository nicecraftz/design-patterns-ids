package it.alessandrocalista.composite;

public class CompositeMain {
    static void main() {
        final Component p1 = new Product(10);
        final Component p2 = new Product(5);
        final Component p3 = new Product(15);

        System.out.println("p1.getPrice() = " + p1.getPrice());
        System.out.println("p2.getPrice() = " + p2.getPrice());
        System.out.println("p3.getPrice() = " + p3.getPrice());

        final Component box = new Box(p1, p2, p3);
        System.out.println("box.getPrice() = " + box.getPrice());
    }
}
