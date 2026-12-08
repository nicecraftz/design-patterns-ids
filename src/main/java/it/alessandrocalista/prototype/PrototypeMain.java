package it.alessandrocalista.prototype;

public class PrototypeMain {
    static void main() {
        UIComponentRegistry registry = UIComponentRegistry.getInstance();
        registry.register("button", new Button(10,10));

        UIComponent button = registry.getClonedComponent("button");
        UIComponent button1 = registry.getClonedComponent("button");

        button.render();
        button1.render();
    }
}
