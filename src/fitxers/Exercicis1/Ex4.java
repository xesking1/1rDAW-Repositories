package fitxers.Exercicis1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class Ex4 {
    void main() {
        try (FileWriter fw = new FileWriter("resultats.txt");
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println("Processament completat");

        } catch (IOException ex) {
            System.err.println("Error en l'escriptura: " + ex.getMessage());
        }
    }
}
