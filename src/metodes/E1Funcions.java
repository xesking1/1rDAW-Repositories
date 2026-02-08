package metodes;
import java.util.Scanner;

public class E1Funcions {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("#1");
        mostrarTitol("PROGRAMACIÓ");

        System.out.println("#2");
        imprimirTaula(5);

        System.out.println("#3");
        canviMoneda(10, "USD");
        canviMoneda(10, "GBP");
        canviMoneda(10, "YEN");

        System.out.println("#4");
        System.out.println("8ºC a Fahrenheit -> " + celsiusToFahrenheit(8));

        System.out.println("#5");
        int n;
        do {
            System.out.print("Introdueix un nombre: ");
            n = sc.nextInt();
        } while (esParell(n));

        System.out.println("#6");
        System.out.println("La lletra de 72571328 és: " + calcularLletraDNI(72571328) +
                "\nI la de 65004204 és: " + calcularLletraDNI(65004204));

        System.out.println("#7");
        System.out.println("Radi gran: 14\n" +
                "Radi petit: 4\n" +
                "Àrea part grisa: " + areaAnella(14, 4));

        System.out.println("#8");
        System.out.print("Introdueix la quantitat de files de la piràmide: ");
        dibuixarPiramide(sc.nextInt());
        dibuixarPiramide(10, '@');
        dibuixarPiramide();

        System.out.println("#9");
        System.out.println(sumaRecursiva(4));

        System.out.println("#10");
        invertirParaula("hola");
    }

    // #1
    static void mostrarTitol(String titol) {
        System.out.println("*****************\n" +
                "*  " + titol + "  *\n" +
                "*****************");
    }

    // #2
    static void imprimirTaula(int n) {
        for (int i = 1 ; i <= 10 ; i++) {
            System.out.println(n + " * " + i + " = " + n*i);
        }
    }

    // #3
    static void canviMoneda (double n, String moneda) {
        switch (moneda) {
            case "USD":
                System.out.println(n + " a USD -> " + n*1.16);
                break;
            case "GBP":
                System.out.println(n + " a GBP -> " + n*0.87);
                break;
            default:
                System.out.println("Divisa/moneda no vàlida.");
                break;
        }
    }

    // #4
    static double celsiusToFahrenheit(double c) {
        return (c * 9/5) + 32;

        // opció alternativa
        // double resultat = (c * 9/5) + 32;
        // return resultat;
    }

    // #5
    static boolean esParell(int n) {
        if (n%2 == 0) return true;
        else return false;

        // opció oferida per IntelliJ
        // return n%2 == 0;
    }

    // #6
    static char calcularLletraDNI(int numerosDNI) {
        int modul = numerosDNI % 23;
        String lletra = "TRWAGMYFPDXBNJZSQVHLCKE";

        return lletra.charAt(modul);
    }

    // #7
    static double areaCercle (double radi) {
        return 3.1415 * Math.pow(radi, 2);
    }

    static double areaAnella (double radiGran, double radiPetit) {
        return areaCercle(radiGran) - areaCercle(radiPetit);
    }

    // #8.1
    static void dibuixarPiramide(int alcada) {

        int asteriscs = 1;
        for ( ; alcada > 0 ; alcada--) {

            for (int espais = 1 ; espais <= alcada ; espais++) {
                // introdueix espais necessaris per crear la piràmide i no un
                // triangle rectangle
                System.out.print(" ");
            }

            for (int i = 1 ; i <= asteriscs ; i++) {
                // introdueix els asteriscs necessaris per a cada fila
                System.out.print("*");
            }

            System.out.print("\n");
            asteriscs += 2; // suma 2 per fila, un per cada costat (esquerra i dreta)
        }
    }
    // #8.2
    static void dibuixarPiramide(int alcada, char simbol) {

        int caracters = 1;
        for ( ; alcada > 0 ; alcada--) {

            for (int espais = 1 ; espais <= alcada ; espais++) {
                // introdueix espais necessaris per crear la piràmide i no un
                // triangle rectangle
                System.out.print(" ");
            }

            for (int i = 1 ; i <= caracters ; i++) {
                // introdueix els asteriscs necessaris per a cada fila
                System.out.print(simbol);
            }

            System.out.print("\n");
            caracters += 2; // suma 2 per fila, un per cada costat (esquerra i dreta)
        }
    }
    // #8.3
    static void dibuixarPiramide () {
        int caracters = 1;
        for (int alcada = 10 ; alcada > 0 ; alcada--) {

            for (int espais = 1 ; espais <= alcada ; espais++) {
                // introdueix espais necessaris per crear la piràmide i no un
                // triangle rectangle
                System.out.print(" ");
            }

            for (int i = 1 ; i <= caracters ; i++) {
                // introdueix els asteriscs necessaris per a cada fila
                System.out.print("ッ");
            }

            System.out.print("\n");
            caracters++; // he intentat que quedi millor amb aquest caràcter, però queda descentrat
        }
    }

    // #9
    static int sumaRecursiva(int n) {
        if (n == 1) {
            return 1;
        }
        else if (n > 1) {
            return n + sumaRecursiva(n-1);
        } else {
            return 0;
        }
    }

    // #10
    static void invertirParaula(String paraula) {
        for (int i = paraula.length()-1 ; i >= 0 ; i--) {

            System.out.print(paraula.charAt(i));

            if (i == 0) {
                System.out.println();
            }
        }
    }
}
