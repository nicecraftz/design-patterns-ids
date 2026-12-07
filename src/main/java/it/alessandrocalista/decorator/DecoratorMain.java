package it.alessandrocalista.decorator;

public class DecoratorMain {
    static void main() {
        Component stringPrinter = new StringPrinter();
        stringPrinter.execute("Something Epic!");

        Component hexPrinterDecorator = new HexPrinterDecorator(stringPrinter);
        hexPrinterDecorator.execute("Something Epic!");

        Component octalDecorator = new OctalPrinterDecorator(stringPrinter);
        octalDecorator.execute("Something Epic!");
    }
}
