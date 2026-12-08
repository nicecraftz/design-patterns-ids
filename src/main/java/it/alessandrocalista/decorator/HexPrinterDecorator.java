package it.alessandrocalista.decorator;

public class HexPrinterDecorator extends BaseDecorator {
    public HexPrinterDecorator(Component wrapped) {
        super(wrapped);
    }

    @Override
    public void execute(String toPrint) {
        super.execute(toHex(toPrint));
    }

    public String toHex(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(Long.toHexString((int) c).toUpperCase()).append(" ");
        }
        return sb.toString();
    }
}
