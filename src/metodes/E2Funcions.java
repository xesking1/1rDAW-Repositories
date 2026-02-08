package metodes;

import java.sql.SQLOutput;
import java.util.Scanner;
import java.lang.Math;

public class E2Funcions {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("#1");
        String user = introduirUsuari(sc);
        String contra = introduirContrasenya(sc);

        System.out.println((validarUsuari(user) && validarPassword(contra)) ? "Login correcte" : "Login incorrecte");

        System.out.println("#2");
        System.out.println((esCapicua("kaiak")) ? "És capicua" : "No és capicua");
        System.out.println((esCapicua("kaiac")) ? "És capicua" : "No és capicua");

        System.out.println("#3");
        System.out.println((dataValida(29, 2, 2004)) ? "Data vàlida" : "Data invàlida");
        System.out.println((dataValida(29, 2, 2002)) ? "Data vàlida" : "Data invàlida");

        System.out.println("#4");
        int jugadaUsuari = demanarJugada(sc);
        int jugadaOrdinador = generarJugadaOrdinador();
        System.out.println("Usuari: " + traduirJugada(jugadaUsuari)
                        + "\nOrdinador: " + traduirJugada(jugadaOrdinador));
        System.out.println("Resultat: " + determinarGuanyador(jugadaUsuari, jugadaOrdinador));

        System.out.println("#5");
        parchis(sc);

        System.out.println("#6");
        System.out.println(calcularArea(5));
        System.out.println(calcularArea(2, 5));
        System.out.println(calcularArea(10, true));

        System.out.println("#7");
        System.out.println(fibonacci(7));

        System.out.println("#8");
        System.out.println(comptarDigits(3459));

        System.out.println("#9");
        String nom = demanarNom(sc);
        double sou = demanarSou(sc);

        double percentatgeIrpf = calcularIRPF(sou);
        double descompte = sou * (percentatgeIrpf/100);
        double souNet = sou - descompte;

        imprimirNomina(nom, descompte, souNet);

        sc.close();
    }

    // #1.1
    private static String introduirContrasenya(Scanner sc) {
        System.out.print("Introdueix la contrasenya: ");
        return sc.nextLine();
    }
    // #1.2
    private static String introduirUsuari(Scanner sc) {
        System.out.print("Introdueix l'usuari: ");
        return sc.nextLine();
    }
    // #1.3
    static boolean validarPassword(String pass) {
        if (pass.length() > 8) {
            if (pass.contains("!") || pass.contains("?")) {
                return true;
            } else {
                return false;
            }

            // opció alternativa
            // return pass.contains("!") || pass.contains("?");
        } else {
            return false;
        }
    }
    // #1.4
    static boolean validarUsuari(String user) {
        return !user.contains(" ");
    }

    // #2
    static boolean esCapicua(String text) {
        int f = text.length() - 1; // final string

        for (int i = 0; i < f / 2; i++) { // quan arriba a la meitat (o 1 menys si és senar), atura
            if (text.charAt(i) != text.charAt(f - i)) { // es compara amb el seu "mirall" o contrapart
                return false;
            }
        }
        return true; // si el bucle acaba, torna true ja que no ha trobat diferències
    }

    // #3
    static boolean dataValida(int dia, int mes, int any) {
        if (mes < 1 || mes > 12) return false;

        switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12: // mesos amb 31 dies
                return (dia >= 1 && dia <= 31);

            case 2: // febrer
                return ((any % 4 == 0 && any % 100 != 0) || any % 400 == 0) ? (dia >= 1 && dia <= 29) : (dia >= 1 && dia <= 28);

            // opció més bona de veure
            // if ((mes % 4 == 0 && mes % 100 != 0) || mes % 400 == 0) {
            //      return (dia >= 1 && dia <= 29);
            // }
            // else {
            //      return (dia >= 1 && dia <= 28);
            // }

            default: // la resta de mesos (30 dies)
                return (dia >= 1 && dia <= 30);
        }
    }

    // #4.1
    static int demanarJugada(Scanner sc) {
        System.out.print("Introdueix la teva jugada (1-3): ");
        return sc.nextInt();
    }
    // #4.2
    static int generarJugadaOrdinador() {
        return (int) (Math.random() * 3) + 1;
    }
    // #4.3
    static String traduirJugada(int jugada) {
        return switch (jugada) {
            case 1 -> "Pedra";
            case 2 -> "Paper";
            case 3 -> "Tisores";
            default -> "Jugada invàlida";
        };
    }
    // #4.4
    static int determinarGuanyador(int jUsuari, int jOrdinador) {
        return switch (jUsuari) {
            case 1 -> switch (jOrdinador) {
                case 1 -> 0; // pedra vs pedra -> empat
                case 2 -> 2; // pedra vs paper -> guanya cpu
                default -> 1; // pedra vs tisores -> guanya usuari
            };
            case 2 -> switch (jOrdinador) {
                case 1 -> 1; // paper vs pedra
                case 2 -> 0; // paper vs paper
                default -> 2; // paper vs tisores
            };
            case 3 -> switch (jOrdinador) {
                case 1 -> 2; // tisores vs pedra
                case 2 -> 1; // tisores vs paper
                default -> 0; // tisores vs tisores
            };
            default -> 2; // guanya CPU per jugada invàlida de l'usuari
        };
    }
    // #4.5
    static void traduirGuanyador(int a, int b) {

    }

    // #5.1
    static int tirarDau() {
        return (int) (Math.random() * 6) + 1;
    }
    // #5.2
    static int tirarDau(int cares) {
        return (int) (Math.random() * cares) + 1;
    }
    // #5.3
    static void parchis(Scanner sc) {
        System.out.print("Tira els daus (pitja Intro)");
        sc.nextLine();

        int dau1 = tirarDau();
        int dau2 = tirarDau();

        System.out.print("Ha sortit " + dau1 + " i " + dau2 + ". ");
        if (dau1 == dau2) {
            System.out.println("Com han sortit dos iguals, pots tornar a tirar:");
            parchis(sc);
        } else {
            System.out.println("Fes la teva jugada.");
        }
    }

    // #6.1
    static double calcularArea(double costat) {
        return costat * costat;
    }
    // #6.2
    static double calcularArea(double base, double altura) {
        return base * altura;
    }
    // #6.3
    static double calcularArea(double radi, boolean esCercle) {
        return (esCercle) ? Math.PI * Math.pow(radi, 2) : radi;
    }

    // #7
    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // #8
    static int comptarDigits(int n) {
        if (n < 10) {
            return 1;
        }

        return 1 + comptarDigits(n / 10);
    }

    // #9.1
    static double calcularIRPF(double sou) {
        if (sou < 12000) return 10;
        else if (sou < 25000) return 15;
        else return 20;
    }
    // #9.2
    static void imprimirNomina(String nom, double descompte, double souNet) {
        System.out.println("--- NÒMINA ---");
        System.out.println("Client: " + nom);
        System.out.println("Retenció: " + descompte);
        System.out.println("Net: " + souNet);
    }
    // #9.3
    private static double demanarSou(Scanner sc) {
        System.out.print("Sou brut? ");
        return sc.nextDouble();
    }
    // #9.4
    private static String demanarNom(Scanner sc) {
        System.out.print("Nom? ");
        String nom = sc.next();
        return nom;
    }
}
