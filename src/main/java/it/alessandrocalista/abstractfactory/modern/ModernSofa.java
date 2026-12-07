package it.alessandrocalista.abstractfactory.modern;

import it.alessandrocalista.abstractfactory.Sofa;

public class ModernSofa implements Sofa  {
    @Override
    public void lay() {
        System.out.println("Laying on the Modern Sofa!");
    }
}
