package it.alessandrocalista.prototype;

public interface UIComponent extends Prototype {
    void setPosition(int x, int y);
    void render();

    @Override
    UIComponent clone();
}
