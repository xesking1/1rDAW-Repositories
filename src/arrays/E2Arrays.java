package arrays;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class E2Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //-----------------------------------------------
        System.out.println("#1");
        int temperaturaMensual[] = {7, 12, 13, 20, 22, 25, 36, 33, 28, 18, 19, 8};

        int tempMitjana = calcularMitjana(temperaturaMensual);

        int tempMax = calcularTempAlta(temperaturaMensual);
        int tempMin = calcularTempBaixa(temperaturaMensual);

        System.out.println("La mitjana de temperatures anual és: " + tempMitjana + "ºC");
        System.out.println("El mes més calorós ha estat el mes de " + mesAString(temperaturaMensual, tempMax) + " amb " + tempMax + "ºC");
        System.out.println("El mes més fred ha estat el mes de " + mesAString(temperaturaMensual, tempMin) + " amb " + tempMin + "ºC");

        //-----------------------------------------------
        System.out.println("#2");
        int[] n = {1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.toString(n));
        System.out.println(Arrays.toString(invertirArray(n)));

        //-----------------------------------------------
        System.out.println("#3");
        System.out.println(Arrays.toString(guardarFrases(sc)));

        //-----------------------------------------------
        System.out.println("#4");
        int[] grupA = {1, 2, 3};
        int[] grupB = {4, 5, 6, 7};
        int[] grupCManual = arrayContenidorManual(grupA, grupB);
        int[] grupC = arrayContenidor(grupA, grupB);

        System.out.println(Arrays.toString(grupCManual));
        System.out.println(Arrays.toString(grupC));

        //-----------------------------------------------
        System.out.println("#5");
        int[] punts = {1000, 800, 500, 200, 100};
        int puntuacioUsuari = 650;
        int posicioCorrecta = cercaPosicio(punts, puntuacioUsuari);

        int[] puntsActualitzats = afegirPuntuacio(punts, puntuacioUsuari, posicioCorrecta);

        System.out.println(Arrays.toString(puntsActualitzats));

        //-----------------------------------------------
        System.out.println("#6");
        String noms[] = {"Anna", "Bernat", "Carles", "Anna", "David"};
        String esborrar = "Anna";

        noms = esborrarNom(noms, esborrar);

        System.out.println(Arrays.toString(noms));


        sc.close();
    }

    //#6
    static String[] esborrarNom (String noms[], String esborrar) {
        int comptadorAparicions = 0;
        for (int i = 0 ; i < noms.length ; i++) {
            if (noms[i].equals(esborrar)) {
                noms[i] = ""; // Deixa buit l'índex on troba el nom
                comptadorAparicions++; // Compta les vegades que surt el nom a esborrar

                for (int j = i ; j < noms.length - 1 ; j++) { // -1 a la condició per evitar que es surti de l'array quan arribi al darrer índex
                    noms[j] = noms[j+1];
                }
            }
        }

        noms = Arrays.copyOf(noms, noms.length - comptadorAparicions);

        return noms;
    }

    //#5
    static int cercaPosicio(int a[], int puntuacio) {
        int index = 0;
        boolean acabat = false;
        while (index < a.length && !acabat) {
            if (a[index] < puntuacio) {
                acabat = true;
            } else {
                index++;
            }
        }

        return index;
    }

    static int[] afegirPuntuacio(int a[], int puntuacio, int index) {
        int b[] = new int[a.length+1];

        System.arraycopy(a, 0, b, 0, index); // Es copia abans de l'índex
        b[index] = puntuacio; // On hi havia el 500 (el primer nombre menor a 650), ara hi va el 650 (puntuació del jugador)
        System.arraycopy(a, index, b, index+1, b.length - index - 1);  // Es copia l'array des del 500 (index) i es copia al now array des d'un índex més

        // *Aquests apunts són per entendre-ho jo
        // És important restar 1 quan es resta una longitud a un índex, ja que surt un nombre més gran del que tocaria. En aquest cas
        // fa 6-2, donant 4, quan en realitat a partir del 500 hi ha només tres nombres. Això es provoca perquè els índex van un nombre
        // atrassats per cupa de l'ús del 0 com a posició real, "estant 1 unitat més allunyat d'un nombre de longitud"


        return b;
    }

    //#4
    static int[] arrayContenidorManual(int a[], int b[]) {
        int c[] = new int[a.length + b.length];

        int i = 0;
        for (int n : a) {
            c[i] = n;
            i++;
        }

        i = a.length; // Marca com a nou inici el fi de l'array a
        for (int n : b) {
            c[i] = n;
            i++;
        }

        return c;
    }

    static int[] arrayContenidor(int a[], int b[]) {
        int c[] = new int[a.length + b.length];

        System.arraycopy(a, 0, c, 0, a.length); // Copia l'array a al c
        System.arraycopy(b, 0, c, a.length, b.length); // Copia l'array b al c des d'on acaba el contingut de l'a

        return c;
    }

    //#3
    static String[] guardarFrases(Scanner sc) {
        String xat[] = new String[0];

        String resposta = "";
        int i = 0;
        while (!resposta.equalsIgnoreCase("FI")) {
            System.out.print("Escriu algo: ");
            resposta = sc.nextLine();

            xat = Arrays.copyOf(xat, xat.length + 1); // Allarga l'array 1 espai
            xat[i] = resposta; // Assigna al darrer índex (iterador) el now "missatge"

            i++;
        }

        return xat;
    }

    //#2
    private static int[] invertirArray(int a[]) {
        int valorPerdut;
        int indexFinal = a.length - 1;

        for (int i = 0 ; i < a.length / 2 ; i++) { // Un bucle que recorre l'array des de cada costat fins al centre
            valorPerdut= a[i]; // Emmagatzema el valor de l'esquerra que es perdrà
            indexFinal = indexFinal-i; // Actualitza el valor de la dreta per anar "apropant-se" al centre

            a[i] = a[indexFinal]; // El valor de l'esquerra adquereix el valor de la dreta
            a[indexFinal] = valorPerdut; // El valor de la dreta, adquereix el de l'esquerra que s'hauria perdut
            // però s'ha guardat a la variable temporal
        }

        return a;
    }

    //#1
    private static int calcularMitjana(int[] temperaturaMensual) {
        int mitjana = 0;
        for (int temp : temperaturaMensual) {
            mitjana+= temp;
        }
        mitjana = mitjana / temperaturaMensual.length;
        return mitjana;
    }

    private static int calcularTempAlta(int[] mensual) {
        int temp = mensual[0];
        for (int n : mensual) {
            if (n > temp) temp = n;
        }
        return temp;
    }

    private static int calcularTempBaixa(int[] mensual) {
        int temp = mensual[0];
        for (int n : mensual) {
            if (n < temp) temp = n;
        }
        return temp;
    }

    private static String mesAString(int[] mensual, int tempATrobar) {
        int nombreMes = 0;
        while (tempATrobar != mensual[nombreMes]) {
            nombreMes++;
        }

        String[] mesos = {"gener", "febrer", "març", "abril",
                "maig", "juny", "juliol", "agost",
                "setembre", "octubre", "novembre", "desembre"};

        return mesos[nombreMes];
    }
    



}
