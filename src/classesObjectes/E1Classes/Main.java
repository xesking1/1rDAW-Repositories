package classesObjectes.E1Classes;

import javax.xml.transform.Source;

public class Main {
    void main() {
        System.out.println("#1");
        Cotxe c1 = new Cotxe();
        c1.marca = "bmw";
        c1.model = "i5";
        c1.mostrarInfo();
        c1.conduir(10); // Primer canvi a km
        System.out.println(c1.km); // Mostra canvi
        c1.conduir(50); // Segon canvi a km
        System.out.println(c1.km); // Mostra canvi


        System.out.println("#2");
        Persona p1 = new Persona();
        p1.nom = "joan";
        p1.edat = 20;

        Persona p2 = p1;
        System.out.println(p1.edat); // Edat abans del canvi
        p2.edat = 30;
        System.out.println(p1.edat); // Edat després del canvi


        System.out.println("#3");
        Cercle cercle1 = new Cercle(1.3);
        Cercle cercle2 = new Cercle(5.3);
        double areaCercle1 = cercle1.calcularArea();
        double areaCercle2 = cercle2.calcularArea();

        System.out.println((cercle1.esgran(areaCercle1)) ? // Mètode que retorna true si l'àrea és major a 50
                "El cercle és gran."
                : "El cercle és petit.");

        System.out.println((cercle2.esgran(areaCercle2)) ?
                "El cercle és gran."
                : "El cercle és petit.");


        System.out.println("#4");
        Gladiador g1 = new Gladiador("Espàrtac", 100);
        Gladiador g2 = new Gladiador("Còmmode", 100);
        final String NOM_G1 = "\u001B[36mEspàrtac\u001B[0m"; // Noms colorits
        final String NOM_G2 = "\u001B[31mCòmmode\u001B[0m";

        combatGladiadors(g1, g2, NOM_G1, NOM_G2); // Primer el combat

        System.out.println(resultatCombat(g1, g2, NOM_G1, NOM_G2)); // Una vegada mor un, mostra el resultat
    }

    //#4
    // Els gladiadors s'ataquen aleatòriament
    static void combatGladiadors(Gladiador g1, Gladiador g2, String NOM_COLOR_G1, String NOM_COLOR_G2) {
        while (g1.estaViu() && g2.estaViu()) { // Aleatoritza atacs mentres els dos gladiadors siguin vius
            switch ((int)(Math.random()*2 + 1)) { // Genera un nombre aleatori entre l'1 i el 2
                case 1: // Toca l'1: g1 ataca a g2
                    atacGladiador(NOM_COLOR_G1, g1, g2);
                    break;
                case 2: // Toca el 2: g2 ataca a g1
                    atacGladiador(NOM_COLOR_G2, g2, g1);
                    break;
            }
        }
    }

    // Anuncia l'atac i el resta a la vida del contrincant
    static void atacGladiador(String NOM_ATACANT_COLOR, Gladiador atacant, Gladiador ferit) {
        System.out.println(NOM_ATACANT_COLOR + " ha atacat.\n" + // Qui ha atacat
                ferit.nom + ": " + ferit.vida + " -> " + (ferit.vida - 10) + " HP\n" + // Mostra la vida del contrincant
                atacant.nom + ": " + atacant.vida + " HP\n"); // Mostra la vida del que ha atacat
        ferit.vida -= 10; // Resta 10 de vida al contrincant
    }

    // Torna String amb el resultat
    static String resultatCombat(Gladiador g1, Gladiador g2, String NOM_COLOR_G1, String NOM_COLOR_G2) {
        return "Ha guanyat " + (g1.estaViu() ? g1.nom : g2.nom + "\n" + // Si la funció retorna true, g1 està viu (g1 guanya). Si no, g2 està viu (g2 guanya) ja que només s'executa després de que un dels dos mori
                NOM_COLOR_G1 + ": " + g1.vida + " HP\n" +
                NOM_COLOR_G2 + ": " + g2.vida + " HP\n");
    }
}
