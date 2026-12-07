package it.alessandrocalista.abstractfactory;

import java.util.Scanner;

public class AbstractFactoryMain {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String furniture;
        IFurnitureFactory factory = null;
        do {
            System.out.println("Che tipo di fornitura vuoi ordinare, scegli tra 'modern' e 'victorian'");
            furniture = scanner.nextLine();
            switch(furniture) {
                case "victorian":
                    factory = new VictorianFurnitureFactory();
                    break;
                case "modern":
                    factory = new ModernFurnitureFactory();
                    break;
                default:
                    System.out.println("Opzione non valida, le disponibili sono 'modern' e 'victorian'!");
                    break;
            }

        } while(!"victorian".equalsIgnoreCase(furniture) && !"modern".equalsIgnoreCase(furniture));

        if(factory == null) {
            System.out.println("La factory non e' stata inizializzata.");
            return;
        }

        Chair chair = factory.createChair();
        Sofa sofa = factory.createSofa();
        CoffeeTable table = factory.createCoffeeTable();

        chair.sit();
        sofa.lay();
        table.drinkCoffe();
    }
}
