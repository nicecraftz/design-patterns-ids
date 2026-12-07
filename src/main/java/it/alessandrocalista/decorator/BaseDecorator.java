package it.alessandrocalista.decorator;

public class BaseDecorator implements Component {
    private final Component wrapped;

    public BaseDecorator(Component wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void execute(String toPrint) {
        wrapped.execute(toPrint);
    }
}
