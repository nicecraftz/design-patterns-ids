package it.alessandrocalista.decorator;

public class OctalPrinterDecorator extends BaseDecorator {
    public OctalPrinterDecorator(Component wrapped) {
        super(wrapped);
    }

    @Override
    public void execute(String toPrint) {
        StringBuilder sb = new StringBuilder();
        for (char c : toPrint.toCharArray()) {
            sb.append(Long.toOctalString((int) c).toUpperCase()).append(" ");
        }
        super.execute(sb.toString());
    }
}
