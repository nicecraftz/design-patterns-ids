package it.alessandrocalista.decorator;

public class StringPrinter implements Component {
    @Override
    public void execute(String toPrint) {
        System.out.println(toPrint);
    }
}
