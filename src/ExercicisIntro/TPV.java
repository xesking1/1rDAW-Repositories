package ExercicisIntro;

import java.util.Scanner;

public class TPV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("--ExercicisIntro.TPV--");
        boolean cont = false;
        int c = 1; // num client
        double resum = 0; // resum del dia
        do {
            int prod = 1; // num producte

            System.out.println("\nClient " + c + ":"); // enuncia nombre client
            double preu = 0; // declaracio i reset preu producte
            double suma = 0; // mateix suma total client

            do {
                System.out.print("Introdueix el preu del producte " + prod + ": ");
                do {
                    if (!sc.hasNextDouble()) {
                        System.out.print("S'ha d'usar un nombre com a preu (decimals amb ,): ");
                        sc.next();
                    }
                } while (!sc.hasNextDouble());
                preu = sc.nextDouble();
                suma += preu;
                prod++;
            } while (preu != 0);

            System.out.println("\nSubtotal Client " + c + ": " + suma + "€\n");

            if (suma >= 100) { // descompte per superar els 100€
                System.out.println("Descompte del 10% (" + (suma * 0.1) + "€) per superar els 100€ --> " + (suma *= 0.9) + " €");
            }

            System.out.print("Preu a pagar: " + suma + "€.");
            double pagament = 0;
            do {
                System.out.print(" Amb quina quantitat pagarà el client? ");
                do {

                } while (false);

                if (pagament < suma) {
                    System.out.print("No es pot pagar amb menys doblers del total a pagar (" + suma + ").");
                }
            } while (pagament < suma);


            double canvi = pagament-suma;
            System.out.println("Canvi: " + canvi + "€");

            resum += suma; // s'afegeix el total de cada client

            System.out.print("\nHi ha més clients a la cua? (S/N) ");
            String siNo = sc.next();
            if (siNo.equalsIgnoreCase("S")) {
                c++;
            } else if (siNo.equalsIgnoreCase("N")) {
                cont = true;
            }
        } while (!cont);

        System.out.println("Resum del dia: " + resum + "€");
    }
}