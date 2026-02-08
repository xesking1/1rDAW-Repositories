package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class E4Arrays {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*System.out.println("#1");
        int assistencia[] = {45, 30, 55, 50, 40, 45, 50, 60, 40, 30};
        analisiDarrers10Dies(assistencia);
        System.out.println("" + majorConcurrencia(assistencia));
        imprimirConcurrencia(menorConcurrencia(assistencia));*/


        System.out.println("#2");
        int places[] = new int[10];
        System.out.println("-Menú-\n" +
                "1. Entrar cotxe\n" +
                "2. Sortir cotxe\n" +
                "3. Anar-se'n del pàrquing");
        String resposta = sc.nextLine();
        switch (resposta) {
            case "1":
                entrarCotxe(places);
            case "2":
                System.out.print("Introdueix el nombre de plaça (0-9): ");
                int nombrePlaca = sc.nextInt();
                if (places[nombrePlaca] == 1) {
                    places[nombrePlaca] = 0;
                } else {
                    System.out.println();
                }
            case "3":
            default:
        }

        System.out.println("#3");


        System.out.println("#4");



    }

    private static void entrarCotxe(int[] places) {
        boolean aparcat = false;
        int placesLliures = 0;
        int indexAparcat = 0;

        for (int i = 0; i < places.length ; i++) {
            if (places[i] == 0) {
                if (!aparcat) {
                    places[i] = 1;
                    indexAparcat = i;
                    aparcat = true;
                }
                placesLliures++;
            }
        }
        if (placesLliures > 0) {
            System.out.println("Places lliures: " + placesLliures +
                    "\nAparca a la plaça " + indexAparcat);
        } else {
            System.out.println("Pàrquing ple");
        }
    }

    private static void analisiDarrers10Dies(int[] assistencia) {
        System.out.println("Als darrers 10 dies: ");
        System.out.println("La mitjana d'assistents diaris ha estat: " + mitjanaAssistencia(assistencia));
        System.out.println("Dies on l'assistència ha estat major a la mitjana: " + diesMesQueMitjana(assistencia));
        System.out.println("Dia més concorregut: " + majorConcurrencia(assistencia));
        System.out.print("Dia menys concorregut: ");
    }

    //#1
    static int mitjanaAssistencia(int a[]) {
        int mitjana = 0;
        for (int n : a) {
            mitjana += n;
        }
        return mitjana/a.length;
    }

    static int diesMesQueMitjana(int a[]) {
        int dies = 0;
        for (int n : a) {
            if (n > mitjanaAssistencia(a)) dies++;
        }
        return dies;
    }

    static int majorConcurrencia(int a[]) { // Aquí he usat la versió simple
        int diaMajor = 0;
        int index = 0;
        for (int i = 1 ; i < a.length ; i++) {
            if (a[i] > diaMajor) {
                diaMajor = a[i];
                index = i;
            }
        }
        return index;
    }

    static int[] menorConcurrencia(int a[]) { // Aquí, tenc en compte que pugui haver més d'un dia amb la mateixa mínima concurrència
        int base = a[0]; // Base des d'on es compara
        int multiplesDies[] = new int[0]; // Array per emmagatzemar més d'un dia mínim si és que n'hi ha
        for (int i = 1 ; i < a.length ; i++) { // Recorre l'array
            if (a[i] < base) { // Si el valor de l'índex és major a la base que es va actualitzant
                base = a[i]; // Aquest índex passa a ser la nova base
                multiplesDies = Arrays.copyOf(multiplesDies, 1); // L'array passa a ser de llargària 1, o si s'havia allargat, es reinicia
                multiplesDies[0] = i;
            } else if (a[i] == base) { // Si el valor de l'índex es troba un valor igual al mínim
                multiplesDies = Arrays.copyOf(multiplesDies, multiplesDies.length+1); // L'array s'allarga 1 posició
                multiplesDies[multiplesDies.length-1] = i; // El darrer índex emmagatzema l'índex del darrer mínim
            }
        }
        return multiplesDies;
    }

    static void imprimirConcurrencia(int a[]) {
        System.out.print(a.length == 1 ? "El dia més concorregut és: " : "Els dies més concorreguts són: "); // Determina l'string depenent de si només ha trobat 1 dia o més
        for (int i = 0 ; i < a.length ; i++) { // Recorre l'array
            if (i < a.length-1) { // Per als índexs abans del darrer afegeix coma
                System.out.print(a[i] + ", ");
            } else { // Al darrer índex, ja no posa coma
                System.out.print(a[i] + "\n");
            }
        }
    }
}
