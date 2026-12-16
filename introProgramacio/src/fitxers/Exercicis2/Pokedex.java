package fitxers.Exercicis2;

import java.io.*;
import java.util.Scanner;

public class Pokedex {
    void main() {
        Scanner sc = new Scanner(System.in);
        int opcio;

        do {
            System.out.println("\n--- POKEDEX ---");
            System.out.println("1. Capturar Pokémon");
            System.out.println("2. Llistar Pokémons");
            System.out.println("0. Sortir");
            System.out.print("Tria opció: ");
            opcio = sc.nextInt();
            sc.nextLine(); // Netegem el buffer

            switch (opcio) {
                case 1:
                    capturar(sc);
                    break;
                case 2:
                    llistar();
                    break;
            }
        } while (opcio != 0);
    }

    void capturar(Scanner sc) {
        System.out.print("Nom: "); String nom = sc.nextLine();
        System.out.print("Tipus: "); String tipus = sc.nextLine();
        System.out.print("Nivell: "); int nivell = sc.nextInt();

//        Pokemon p = new Pokemon(nom, tipus, nivell);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pokedex.dat"))) {
//            oos.writeObject(p);
            System.out.println("Pokémon guardat!");
        } catch (IOException e) {
            System.out.println("Error al guardar.");
        }
    }

    void llistar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pokedex.dat"))) {
//            Pokemon p = (Pokemon) ois.readObject();
//            System.out.println("Dades al fitxer: " + p);
        } catch (FileNotFoundException e) {
            System.out.println("La Pokedex està buida.");
        } catch (Exception e) {
            System.out.println("Error al llegir la Pokedex.");
        }
    }
}