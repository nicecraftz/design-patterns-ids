package it.alessandrocalista.composite;

import java.util.Arrays;

public class Box implements Component {
    private final Component[] components;

    public Box(Component... components) {
        this.components = components;
    }

    @Override
    public double getPrice() {
        return Arrays.stream(components).mapToDouble(Component::getPrice).sum();
    }

}
