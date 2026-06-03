package fitxers.Exercicis2;

import java.io.*;

public class Ex1 {
    void main() {
        try (BufferedReader br = new BufferedReader(new FileReader("server.log"));
             PrintWriter pw = new PrintWriter(new FileWriter("errors_critics.log"))) {

            String linia;
            while ((linia = br.readLine()) != null) {
                if (linia.contains("[ERROR]")) {
                    pw.println(linia);
                }
            }
            System.out.println("Fitxer d'errors generat correctament.");

        } catch (IOException e) {
            System.err.println("Error en processar els fitxers: " + e.getMessage());
        }
    }
}