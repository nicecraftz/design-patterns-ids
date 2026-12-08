package it.alessandrocalista.prototype;

public final class Button implements UIComponent {
    private int x;
    private int y;

    public Button() {}
    public Button(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Button(Button target) {
        this.x = target.x;
        this.y = target.y;
    }

    @Override
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void render() {
        System.out.println("Rendered button: " + hashCode());
    }

    @Override
    public UIComponent clone() {
        return new Button(this);
    }
}