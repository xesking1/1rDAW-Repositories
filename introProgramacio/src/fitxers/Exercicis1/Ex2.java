package fitxers.Exercicis1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Ex2 {
    void main() {
        try (BufferedReader br = new BufferedReader(new FileReader("mesures.txt"))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                Scanner sc = new Scanner(linia);
                sc.useLocale(Locale.US);

                while (sc.hasNextDouble()) {
                    double valor = sc.nextDouble();
                    System.out.println("Mesura detectada: " + valor);
                }
                sc.close();
            }
        } catch (IOException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }
}
