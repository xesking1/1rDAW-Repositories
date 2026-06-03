package fitxers.Exercicis2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Ex2 {
    void main() {
        File fitxer = new File("puntuacions.txt");
        List<String> novesLinies = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fitxer))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                String[] parts = linia.split(":"); // Separem per l'indicador ":"
                if (parts.length == 2) {
                    String nom = parts[0];
                    int punts = Integer.parseInt(parts[1]) + 50;
                    novesLinies.add(nom + ":" + punts);
                }
            }
        } catch (IOException e) {
            System.out.println("Error en llegir: " + e.getMessage());
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(fitxer))) {
            for (String l : novesLinies) {
                pw.println(l);
            }
            System.out.println("Puntuacions actualitzades amb l'extra de 50 punts.");
        } catch (IOException e) {
            System.out.println("Error en escriure: " + e.getMessage());
        }
    }
}
