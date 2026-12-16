package arrays;

import javax.swing.*;
import java.util.Arrays;
import java.util.Scanner;

public class E4Arrays {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("#1");
        int assistencia[] = {45, 30, 55, 50, 40, 45, 50, 60, 40, 30};
        analisiDarrers10Dies(assistencia);
        imprimirConcurrencia(menorConcurrencia(assistencia));

        //----------------------------
        System.out.println("#2");

        int places[] = new int[10];
        menuParquing(sc, places);

        //----------------------------
        System.out.println("#3");
        String cançons[] = {"Intro", "Hit Mundial", "Balada"};
        menuCançons(sc, cançons);

        //----------------------------
        System.out.println("#4");
        double vendes[][] = new double[4][3];

        double sumaComercials[] = new double[4];
        double sumaMesos[] = new double[3];

        omplirMatriuVendes(vendes, sumaComercials, sumaMesos);

        System.out.println("El mes més productiu ha estat el mes " + trobarMesProductiu(sumaMesos));


        sc.close();
    }

    //#4
    private static void omplirMatriuVendes(double[][] vendes, double[] sumaComercials, double[] sumaMesos) {
        for (int i = 0; i < vendes.length ; i++) {
            for (int j = 0; j < vendes[i].length ; j++) {
                vendes[i][j] = Math.random() * 1300;

                sumaComercials[i] += vendes[i][j];

                sumaMesos[j] += vendes[i][j];
            }
            System.out.println("El venedor " + i + " ha venut un total de: " + sumaComercials[i] + "€");
        }
    }

    private static int trobarMesProductiu(double[] sumaMesos) {
        double mesProductiu = sumaMesos[0];
        int index = 0;
        for (int i = 0; i < sumaMesos.length ; i++) {
            if (sumaMesos[i] > mesProductiu) {
                mesProductiu = sumaMesos[i];
                index = i;
            }
        }
        return index;
    }

    //#3
    private static void menuCançons(Scanner sc, String cançons[]) {
        boolean sortir = false;
        while (!sortir) {
            System.out.println("-Menú-" +
                    "\n1. Afegir cançó" +
                    "\n2. Colar cançó" +
                    "\n3. Esborrar Cançó");
            String resposta = sc.nextLine();
            switch (resposta) {
                case "1":
                    System.out.print("Introdueix la cançó: ");
                    String cançoAfegir = sc.nextLine();

                    cançons = Arrays.copyOf(cançons, cançons.length+1);
                    cançons[cançons.length-1] = cançoAfegir;
                    System.out.println("Cançó afegida.\n" + Arrays.toString(cançons));
                    break;

                case "2":
                    System.out.print("Introdueix la cançó: ");
                    String cançoColar = sc.nextLine();
                    System.out.print(Arrays.toString(cançons) +
                            "\nA quina posició (de 0 a " + (cançons.length) + ") vols colar la cançó? ");
                    int indexColar = sc.nextInt();
                    sc.nextLine();

                    cançons = inserirColarCanço(cançons, indexColar, cançoColar);

                    System.out.println("Cançó afegida a la posició " + indexColar + ".\n" +
                            Arrays.toString(cançons));
                    break;

                case "3":
                    int indexEsborrar = trobarCançoEsborrar(sc, cançons);
                    if (indexEsborrar == -1) {
                        System.out.println("No s'ha trobat la cançó.");
                    } else {
                        cançons = treureCanço(cançons, indexEsborrar);
                        System.out.println("Cançó esborrada de la posició " + indexEsborrar + ".\n" +
                                Arrays.toString(cançons));
                    }
                    break;

                case "4":
                    sortir = true;
                    break;

                default:
                    System.out.println("Resposta no disponible al menú.");
            }
        }
    }

    private static String[] inserirColarCanço(String[] cançons, int indexColar, String cançoColar) {
        cançons = Arrays.copyOf(cançons, cançons.length+1);
        System.arraycopy(cançons, indexColar, cançons, indexColar +1, cançons.length - indexColar - 1);
        cançons[indexColar] = cançoColar;
        return cançons;
    }

    private static String[] treureCanço(String[] cançons, int indexEsborrar) {
        System.arraycopy(cançons, indexEsborrar + 1, cançons, indexEsborrar, cançons.length - indexEsborrar - 1);
        cançons = Arrays.copyOf(cançons, cançons.length - 1);
        return cançons;
    }

    private static int trobarCançoEsborrar (Scanner sc, String cançons[]) {
        System.out.print(Arrays.toString(cançons) +
                "\nIntrodueix la cançó a esborrar: ");
        String cançoEsborrar = sc.nextLine();
        int indexEsborrar = -1;
        for (int i = 0 ; i < cançons.length ; i++) {
            if (cançons[i].equalsIgnoreCase(cançoEsborrar)) {
                indexEsborrar = i;
                break;
            }
        }
        return indexEsborrar;
    }

    //#2
    private static void menuParquing(Scanner sc, int[] places) {
        boolean sortir = false;
        while (!sortir) {
            System.out.println("-Menú-\n" +
                    "1. Entrar cotxe\n" +
                    "2. Sortir cotxe\n" +
                    "3. Anar-se'n del pàrquing");
            String resposta = sc.nextLine();
            switch (resposta) {
                case "1":
                    entrarCotxe(places);
                    break;
                case "2":
                    treureCotxe(sc, places);
                    break;
                case "3":
                    sortir = true;
                    break;
                default:
                    System.out.println("Resposta no disponible al menú.");
            }
        }
    }

    private static void entrarCotxe(int[] places) {
        boolean aparcat = false;
        int placesLliures = 0;
        int indexAparcat = 0;

        for (int i = 0; i < places.length ; i++) { // Recorre l'array usant un for per aprofitar el bucle per també comptar les places
            if (places[i] == 0) { // Si la plaça està buida:
                if (!aparcat) { // I si tampoc s'ha aparcat encara:
                    places[i] = 1; // L'emplena
                    indexAparcat = i; // Guarda la plaça (índex) on s'ha aparcat
                    aparcat = true; // I fa que no es torni a emplenar cap altra
                }
                placesLliures++; // Mentres tant, el bucle segueix iterant per trobar totes les places buides
            }
        }
        mostrarCotxeAparcat(places, placesLliures, indexAparcat); // I finalment, mostra el resultat
    }

    private static void mostrarCotxeAparcat(int[] places, int placesLliures, int indexAparcat) {
        if (placesLliures > 0) { // Usant la variable acumulada, comprova que ha hagut alguna plaça lliure
            System.out.println("Places lliures: " + placesLliures +
                    "\n" + Arrays.toString(places) +
                    "\nAparcat a la plaça " + indexAparcat);
        } else { // Si no s'ha acumulat, significa que l'altre mètode tampoc ha aparcat cap cotxe
            System.out.println("Pàrquing ple\n" +
                    Arrays.toString(places));
        }
    }

    private static void treureCotxe(Scanner sc, int[] places) {
        System.out.print("Introdueix el nombre de plaça (0-9): ");
        int nombrePlaca = sc.nextInt(); // Nombre de la plaça seleccioanda
        if (places[nombrePlaca] == 1) { // Si la plaça estava plena, la buida
            places[nombrePlaca] = 0;
        } else { // Si no estava plena, ho notifica
            System.out.println("No hi havia cap cotxe a la plaça " + nombrePlaca);
        }
    }

    //#1
    private static void analisiDarrers10Dies(int[] assistencia) {
        System.out.println("Als darrers 10 dies: ");
        System.out.println("La mitjana d'assistents diaris ha estat: " + mitjanaAssistencia(assistencia));
        System.out.println("Dies on l'assistència ha estat major a la mitjana: " + diesMesQueMitjana(assistencia));
        System.out.println("Dia més concorregut: " + majorConcurrencia(assistencia));
    }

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
        System.out.print(a.length == 1 ? "Dia menys concorregut: " : "Dies menys concorreguts: "); // Determina l'string depenent de si només ha trobat 1 dia o més
        for (int i = 0 ; i < a.length ; i++) { // Recorre l'array
            if (i < a.length-1) { // Per als índexs abans del darrer afegeix coma
                System.out.print(a[i] + ", ");
            } else { // Al darrer índex, ja no posa coma
                System.out.print(a[i] + "\n");
            }
        }
    }
}
