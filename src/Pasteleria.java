import java.util.Scanner;

public class Pasteleria {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            double precioTarta = 0, conNata = 2.50, conNombre = 2.75;
            String chocolate = "";
            System.out.print("Elija un sabor (manzana,fresa,chocolate): ");
            String sabor = sc.nextLine();
            if (sabor.equals("chocolate")) {
                System.out.print("Que tipo de chocolate quiere? (negro o blanco): ");
                chocolate = sc.nextLine();
            }
            System.out.print("¿Quiere nata? (s/n) ");
            String decisionNata = sc.nextLine();
            System.out.print("¿Quiere ponerle un nombre? (s/n) ");
            String decisionNom = sc.nextLine();

            switch (sabor) {
                case "manzana" -> {
                    precioTarta = 18;
                    System.out.printf("Tarta de manzana:  %.2f\n", precioTarta);
                }
                case "fresa" -> {
                    precioTarta = 16;
                    System.out.printf("Tarta de fresa:    %.2f\n", precioTarta);
                }
                case "chocolate" -> {
                    if (chocolate.equals("negro")) {
                        precioTarta = 14;
                    } else {
                        precioTarta = 15;
                    }
                    System.out.printf("Tarta de chocolate:  %.2f\n", precioTarta);
                }
                default -> {
                }
            }

            double total = precioTarta;
            
            if (decisionNata.equals("s")) {
                total += conNata;
                System.out.printf("Con Nata              %.2f\n", conNata);
            }

            if (decisionNom.equals("s")) {
                total += conNata;
                System.out.printf("Con nombre            %.2f\n", conNombre);
            }

            System.out.printf("Total:               %.2f", total);

        }
    }
}
