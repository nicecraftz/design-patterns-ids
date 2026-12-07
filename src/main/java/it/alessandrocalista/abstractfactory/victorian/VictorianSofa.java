package it.alessandrocalista.abstractfactory.victorian;

import it.alessandrocalista.abstractfactory.Sofa;

public class VictorianSofa implements Sofa  {
    @Override
    public void lay() {
        System.out.println("Laying on the Victorian Sofa!");
    }
}
