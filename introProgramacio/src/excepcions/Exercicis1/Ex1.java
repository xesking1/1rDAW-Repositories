package excepcions.Exercicis1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex1 {
    void main() {
        Scanner sc = new Scanner(System.in);
        int n1, n2, resultat;

        while (true) {
            try {
                System.out.println("Introdueix un nombre enter: ");
                n1 = sc.nextInt();
                System.out.println("Un altre: ");
                n2 = sc.nextInt();

                resultat = n1 / n2;

                System.out.println("Resultat de la divisió: " + resultat);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Has d'introduir números enters, no text.");
                sc.nextLine(); // Neteja buffer
            } catch (ArithmeticException e) {
                System.out.println("Error, no es pot dividir per zero.");
            }
        }

        sc.close();
    }
}
