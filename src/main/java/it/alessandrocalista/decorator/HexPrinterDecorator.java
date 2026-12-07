package it.alessandrocalista.decorator;

public class HexPrinterDecorator extends BaseDecorator {
    public HexPrinterDecorator(Component wrapped) {
        super(wrapped);
    }

    @Override
    public void execute(String toPrint) {
        StringBuilder sb = new StringBuilder();
        for (char c : toPrint.toCharArray()) {
            sb.append(Long.toHexString((int) c).toUpperCase()).append(" ");
        }
        super.execute(sb.toString());
    }
}
