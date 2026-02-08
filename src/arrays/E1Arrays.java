package arrays;
import java.util.Arrays;
import java.util.Scanner;

public class E1Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("#1----");
        String mesos[] = {"Gener", "Febrer", "Març", "Abril", "Maig", "Juny",
                "Juliol", "Agost", "Setembre", "Octubre", "Novembre", "Desembre"};

        imprimirIndexMesos(mesos);
        trobarAgost(mesos);

        //-----------------------------------------------
        System.out.println("#2----");
        double decimals[] = new double[50];
        modificarArrayDouble(decimals);
        System.out.println(Arrays.toString(decimals));

        //-----------------------------------------------
        System.out.println("#3----");
        int aleatori[] = new int[20];
        umplirArray(aleatori);
        System.out.println(Arrays.toString(aleatori));

        int suma = sumaArray(aleatori);
        System.out.println(suma);

        double mitjana = (double) suma / (double) aleatori.length;
        System.out.println(mitjana);

        int maxim = calcularMaxim(aleatori);
        System.out.println(maxim);

        //-----------------------------------------------
        System.out.println("#4----");
        int aparicions[] = {1, 5, 3, 5, 2, 5, 8, 5, 0};
        int buscar = nombreABuscar(sc);

        comptarAparicions(aparicions, buscar);

        //-----------------------------------------------
        System.out.println("#5----");
        int quantProductes = obtenirQuantProductes(sc);

        String llista[] = new String[quantProductes];

        introduirProductes(llista, sc);
        imprimirProductes(llista);

        //-----------------------------------------------
        System.out.println("#6----");
        int mirall[] = new int[5];

        introduirNombresMiralls(mirall, sc);
        System.out.println(Arrays.toString(mirall));

        mostrarMirallInvertit(mirall);

        //-----------------------------------------------
        System.out.println("7----");
        double notes[] = {4.5, 8.0, 9.5, 2.0};

        System.out.println(Arrays.toString(notes));
        pujarNota(notes);
        System.out.println(Arrays.toString(notes));

        respostaPregunta();

        //-----------------------------------------------
        System.out.println("#8----");
        int a[] = {10, 20, 30};
        int b[] = a;

        b[0] = 99;
        System.out.println(a[0]);

        int c[] = new int[3];

        clonarArrayA(c, a);
        System.out.println(Arrays.toString(a));


        sc.close();
    }

    // #1
    private static void imprimirIndexMesos(String[] mesos) {
        System.out.println(mesos[0]);
        System.out.println(mesos[11]);
        System.out.println(mesos.length);
    }

    private static void trobarAgost(String[] mesos) {
        for (String mes : mesos) {
            if (mes.equalsIgnoreCase("Agost")) {
                System.out.println(mes);
                break;
            }
        }
    }

    // #2
    private static void modificarArrayDouble(double[] decimals) {
        Arrays.fill(decimals, -1);
        Arrays.fill(decimals, 0, 10, 5.5); // no umpl fins l'index 10, ho fa fins 1 menys (9)
    }

    // #3
    private static void umplirArray(int[] aleatori) {
        for (int i = 0; i < aleatori.length ; i++) {
            aleatori[i] = (int) (Math.random()*100) + 1;
        }
    }

    private static int sumaArray(int[] aleatori) {
        int suma = 0;
        for (int nombre : aleatori) {
            suma += nombre;
        }
        return suma;
    }

    private static int calcularMaxim(int[] aleatori) {
        int maxim = 0;
        for (int nombre : aleatori) {
            if (nombre > maxim) maxim = nombre;
        }
        return maxim;
    }

    // #4
    private static int nombreABuscar(Scanner sc) {
        System.out.print("Quin nombre vols buscar? ");
        return sc.nextInt();
    }

    private static void comptarAparicions(int[] aparicions, int buscar) {
        int compteAparicions = 0;
        for (int nombre : aparicions) {
            if (nombre == buscar) compteAparicions++;
        }
        System.out.println(buscar + " apareix " + compteAparicions + " vegades");
    }

    // #5
    private static int obtenirQuantProductes(Scanner sc) {
        System.out.print("Quants productes vols comprar? ");
        int quantProductes = sc.nextInt();
        sc.nextLine();
        return quantProductes;
    }

    private static void introduirProductes(String[] llista, Scanner sc) {
        for (int i = 0; i < llista.length ; i++) {
            System.out.print("Introdueix el producte " + (i+1) + ": ");
            llista[i] = sc.nextLine();
        }
    }

    private static void imprimirProductes(String[] llista) {
        for (int i = 0; i < llista.length ; i++) {
            System.out.println(i+1 + ". " + llista[i]);
        }
    }

    // #6
    private static void introduirNombresMiralls(int[] mirall, Scanner sc) {
        for (int i = 0 ; i < 5 ; i++) {
            System.out.print("Introdueix un nombre: ");
            mirall[i] = sc.nextInt();
        }
    }

    private static void mostrarMirallInvertit(int[] mirall) {
        for (int i = mirall.length - 1; i >= 0 ; i--) {
            System.out.println(mirall[i]);
        }
    }

    // #7
    private static void pujarNota(double[] notes) {
        for (int i = 0 ; i < notes.length ; i++) {
            if (notes[i] <= 9) notes[i] += 1;
            else notes[i] += 10-notes[i];
        }
    }

    private static void respostaPregunta() {
        System.out.println("És irrelevant que no retorni res. La funció obté com a paràmetre l'adreça on s'emmagatzema\n" +
                "l'array del main, modificant així els seus índexs usant com a referència aquesta.");
    }

    // #8
    private static void clonarArrayA(int[] c, int[] a) {
        for (int i = 0 ; i < 3 ; i++) {
            c[i] = a[i];
        }
    }
}
