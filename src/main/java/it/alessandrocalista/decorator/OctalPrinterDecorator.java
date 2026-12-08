package it.alessandrocalista.decorator;

public class OctalPrinterDecorator extends BaseDecorator {
    public OctalPrinterDecorator(Component wrapped) {
        super(wrapped);
    }

    @Override
    public void execute(String toPrint) {
        super.execute(toOctal(toPrint));
    }

    public String toOctal(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(Long.toOctalString((int) c).toUpperCase()).append(" ");
        }
        return sb.toString();
    }
}
