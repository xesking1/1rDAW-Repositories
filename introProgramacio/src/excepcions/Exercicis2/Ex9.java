package excepcions.Exercicis2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex9 {
    void main() {
        Scanner sc = new Scanner(System.in);
        int intents = 0;
        int edat;

        while (true) {
            try {
                System.out.print("Introdueix la teva edat: ");
                edat = sc.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: No has introduït un número.");
                sc.nextLine();
            } finally {
                intents++;
                System.out.println("Intent número: " + intents + " realitzat");
            }
        }
        System.out.println("Edat guardada: " + edat);
        sc.close();
    }
}
