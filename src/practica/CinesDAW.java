package practica;

import java.util.Arrays;
import java.util.Scanner;

public class CinesDAW {
    static String VERD = "\u001B[32m";
    static String VERMELL = "\u001B[31m";
    static String NEGRETA = "\u001B[1m";
    static String CURSIVA = "\u001B[3m";
    static String RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char sala[][] = new char[5][5]; // Array per a les butaques de la sala
        salaDefault(sala); // Assigna a totes les butaques una L (lliure)
        String vips[] = new String[0]; // Array pels VIPs

        menuCine(sc, sala, vips); // Inicialitza el menú

        sc.close();
    }

    // Omple la matriu de la sala de 'L's com a valors inicials, deixant totes les butaques lliures.
    static void salaDefault(char sala[][]) {
        for (int i = 0 ; i < sala.length ; i++) {
            for (int j = 0 ; j < sala[i].length ; j++) {
                sala[i][j] = 'L';
            }
        }
    }

    // Funció principal, controla les 7 opcions del menú mentres no s'introdueixi l'opció 7, sortint d'aquest si així fos.
    static void menuCine(Scanner sc, char sala[][], String vips[]) {
        String opcioMenu; // String i no int per controlar error per entrada no numèrica
        do {
            System.out.print(textMenu()); // Mostra el menú
            opcioMenu = sc.nextLine();
            System.out.println(); // Salt de línia

            switch (opcioMenu) {
                case "1":
                    imprimirSala(sc, sala); // Mostra una vista detallada de la sala
                    break;
                case "2":
                    // // FALTA AFEGIR CONTROL DE SALA PLENA
                    reservaButaca(sc, sala); // Sempre que surt del bucle és perquè ha reservat
                    break;
                case "3":
                    mostrarVips(sc, vips); // Mostra l'array dels VIPs formatat
                    break;
                case "4":
                    vips = afegirVip(sc, vips); // L'array antic es recicla i s'actualitza a l'adreça del nou array
                    // creat dins el mètode. Ara amb el nou vip afegit, i per tant 1 posició més llarg
                    break;
                case "5":
                    vips = eliminarVip(sc, vips); // La funció retorna un now array 1 posició més curt i fora el fip
                    // que s'hagi eliminat
                    break;
                case "6":
                    cercaVip(sc, vips); // Comprova si un nom es troba a la llista de VIPs
                    break;
                case "7":
                    System.out.print("Tingues un bon dia!"); // Mostra un missatge de sortida
                    sleep("", 1);
                    break;
                default:
                    System.out.println("Opció invàlida. Torna a provar."); // Qualsevol nombre fora del rang 1-7 o qualsevol
                    // altra cadena de texte, du aquí
                    sleep("", 1);
            }
        } while (!opcioMenu.equals("7"));
    }

    // Opció 1 del menú. Demana nombre de fila i butaca per a la reserva d'una butaca del cine.
    // Valida si la butaca està reservada o no, reservant-la i omplint-lasi està lliure.
    static void reservaButaca(Scanner sc, char sala[][]) {
        boolean salaPlena = determinarSalaPlena(sala);

        if (salaPlena) { //
           imprimirSalaSimple(sala);
           System.out.print("La sala està plena. Tornant al menú.");
           sleep("", 2);
       } else {
           boolean butacaValida = false; // Manté el bucle executant-se fins que s'introdueixi una butaca buida o surti
           while(!butacaValida) { // Demana una butaca fins que surt o introdueix una butaca buida
               imprimirSalaSimple(sala); // Mostra una vista de la sala i les butaques lliures i ocupades

               System.out.println(CURSIVA + "Introdueix un -1 a qualsevol opció per cancelar la reserva" + RESET);
               // Demana la fila de la butaca
               System.out.print("Introdueix la fila (1-5): ");
               int fila = sc.nextInt();
               sc.nextLine(); // Reset buffer
               if (comprovarCancelacio(fila)) return;

               // I el nombre de la butaca
               System.out.print("I butaca (1-5): ");
               int butaca = sc.nextInt();
               sc.nextLine(); // Reset buffer
               if (comprovarCancelacio(butaca)) return;

               String resultatReserva; // Variable per mostrar el resultat de la reserva depenent de diferents factors

               // Comprovació de valors introduïts
               if (fila < 1 || fila > sala.length || butaca < 1 || butaca > sala[fila - 1].length) { // Controla el rang de la fila i la butaca
                   System.out.println("Aquesta butaca no es troba a la sala.\n");

               } else { // Entra si són dins el rang acceptat
                   int indexFila = fila - 1;
                   int indexButaca = butaca - 1;

                   if (sala[indexFila][indexButaca] == 'L') { // Si està lliure ('L')
                       butacaValida = true; // Acaba el bucle
                       sala[indexFila][indexButaca] = 'O'; // Assigna la butaca a ocupada

                       System.out.print("La butaca seleccionada està " + VERD + "lliure" + RESET + ". Realitzant reserva");
                       sleep(".", 4); // Una pausa de 4 segons per simular que està processant
                       System.out.println(); // Doble salt de línea perquè es vegi millor

                       System.out.print("Reserva completada. Tornant al menú.");
                       sleep("", 2); // Pausa de dos segons perquè es vegi el missatge
                       System.out.println(); // Salt de línia

                   } else { // O si està ocupada ('O')
                       System.out.println("La butaca seleccionada ja està " + VERMELL + "ocupada" + RESET + ". Torna a provar.\n");
                   }
               }
           }
       }
    }

    // Determina si la sala té alguna butaca lliure
    private static boolean determinarSalaPlena(char[][] sala) {
        for (int i = 0; i < sala.length ; i++) { // Recorre l'array en cerca de butaques lliures
            for (int j = 0; j < sala[i].length ; j++) {
                if (sala[i][j] == 'L') {
                    return false; // Si en troba una, retorna false (sala no plena)
                }
            }
        }
        return true; // Si recorr tot l'array i no en troba, retorna true
    }

    // Part de l'opció 1 del menú. Comprova que el nombre intruduït per la fila o la butaca sigui -1.
    // Si és així, torna true, el qual desencadena a la cancelació de la reserva i tornar al menú.
    static boolean comprovarCancelacio(int a) {
        // Reb el nombre introduit tant a la fila com a la butaca. Si és -1, torna true, que provoca
        // que la funció principal faci un return
        if (a == -1) {
            System.out.print("Tornant al menú.");
            sleep("", 2);
            System.out.println(); // Salt de línia
            return true;
        } else {
            return false;
        }
    }

    // Retorna l'string del menú
    static String textMenu() {
        return """
               \s
                === GESTIÓ CINES DAW ===
                1. Veure Estat de la Sala
                2. Reservar Butaca
                3. Mostrar Llista VIP
                4. Afegir Convidat VIP
                5. Eliminar Convidat VIP
                6. Buscar si un VIP està a la llista
                7. Sortir
                ------------------------
                Tria una opció:\s""";
    }

    // Imprimeix una vista cenital de la sala de cine usant un format especial, incloent colors
    // per diferenciar les butaques lliures de les ocupades
    static void imprimirSala(Scanner sc, char sala[][]) {
        System.out.println("    ___________________________________");
        System.out.println("    \\                                 /");
        System.out.println("     \\                               /");
        System.out.println("      \\_____________________________/\n");

        // Imprimeix el nombre de les columnes
        System.out.print("       "); // Espai en blanc per format
        // Imprimeix cada nombre de columna adalt de tot
        for (int numColumna = 1 ; numColumna <= sala.length ; numColumna++)  {
            System.out.print("  " + NEGRETA + numColumna + RESET + "   ");
        }
        System.out.println("\n"); // Salt de línia

        // Imprimeix el nombre de les files i de cada butaca
        int numFila = 1; // La primera fila serà aquesta
        for (int i = 0 ; i < sala.length ; i++) {
            System.out.print("  " + NEGRETA + numFila + RESET + "    "); // Imprimeix al principi de la fila el seu nombre

            // Dins la fila, mostra cada una de les butaques de diferent manera, segons estiguin lliures o ocupades
            for (int j = 0 ; j < sala[i].length ; j++) {
                char butaca = sala[i][j]; // Emmagatzema el valor de l'índex corresponent a l'iteració
                String color = (butaca == 'L') ? VERD : VERMELL; // Tria un color depenent de si està lliure o no

                System.out.print("[" + color + " " + butaca + " " + RESET + "] "); // Imprimeix la butaca amb el seu format i color corresponent
            }
            System.out.println("\n"); // Salt de línia
            numFila++; // Incrementa el nombre de la fila (és diferent a l'iterador/índex)
        }

        System.out.print("Pitja Enter per sortir de la vista de la sala. "); // Pausa la consola per poder veure la vista
        sc.nextLine(); // Pausa fins que es pitgi Enter
    }

    // Idèntic a la funció original però simplificada per ocupar menys espai a la consola
    static void imprimirSalaSimple(char sala[][]) {
        System.out.print("    ");
        for (int numColumna = 1; numColumna <= sala.length; numColumna++) {
            System.out.print("  " + numColumna + "   ");
        }
        System.out.println();

        int numFila = 1;
        for (int i = 0 ; i < sala.length ; i++) {
            System.out.print("  " + NEGRETA + numFila + RESET + " ");
            for (int j = 0 ; j < sala[i].length ; j++) {
                char butaca = sala[i][j];
                String color = (butaca == 'L') ? VERD : VERMELL;

                System.out.print("[" + color + " " + butaca + " " + RESET + "] ");
            }
            System.out.println();
            numFila++;
        }
        System.out.println();
    }

    // Imrimeix la llista de VIPs formatada o notifica de que la llista està buida. També mostra la quantitat de VIPs
    static void mostrarVips(Scanner sc, String vips[]) {
        if (vips.length == 0) { // Controla que s'hagin afegit vips o no
            System.out.println("Encara no hi ha vips registrats. Tornant al menú.");
            sleep("", 2); // Pausa
        } else { // Si ja s'han afegit, els mostra
            System.out.println("VIPs registrats:");
            for (int i = 0 ; i < vips.length ; i++) { // Recorre l'array
                if (i < vips.length - 1) { // Si no és el darrer índex, afegeix una coma
                    System.out.print(vips[i] + ", ");
                } else { // Si és el darrer, simplement el mostra
                    System.out.println(vips[i]);
                }
            }
            System.out.println("Quantitat de VIPs total: " + vips.length + "\n");
            System.out.print("Pitja Enter per tornar al menú. "); // Deixa veure la llista
            sc.nextLine(); // Reset buffer
        }
    }

    // Reb l'array de la llista de VIPs i crea un nou array 1 posició més llarg, al qual afegeix el nou VIP mantenint
    // l'ordre alfabètic, retornant aquest array per actualitzar l'original
    static String[] afegirVip(Scanner sc, String vips[]) {
        System.out.print("Introdueix el nom a afegir: ");
        String nouVip = sc.nextLine();

        // Comprova que existeixi, i on hauria d'anar
        int index = Arrays.binarySearch(vips, nouVip); // Emmagatzema on hi ha/hauria d'haver el nom introduit
        if (index < 0) { // Si és negatiu, converteix el valor a l'índex positiu
            index = -(index+1); // Usant la següent fórmula
        }

        String vipsTemporal[] = new String[vips.length+1]; // Nou array 1 posició més llarg

        // Reorganitza les dades originals al nou array
        System.arraycopy(vips, 0, vipsTemporal, 0, index); // Copia la primera part abans de l'índex
        vipsTemporal[index] = nouVip; // Copia el nou VIP a l'índex
        System.arraycopy(vips, index, vipsTemporal, index+1, vipsTemporal.length - index - 1); // Copia la part després de l'índex

        // Notifica quan ha acabat
        System.out.print("VIP afegit. Tornant al menú."); // Notifica que s'ha afegit el VIP
        sleep("", 2); // Pausa
        System.out.println(); // Salt de línia
        return vipsTemporal; // Retorna aquest nou array, que acabarà sent assignat a l'array original
    }

    // De manera similar a l'anterior mètode, elimina un VIP de la llista
    static String[] eliminarVip(Scanner sc, String vips[]) {
        System.out.print("Introdueix el VIP a eliminar: ");
        String vipEliminar = sc.nextLine();

        // Comprova que el valor existeixi o no dins l'array
        int index = Arrays.binarySearch(vips, vipEliminar);
        if (index < 0) { // Si no existeix (valor negatiu):
            System.out.print("Aquest nom no es troba a la llista. Tornant al menú."); // Notifica
            sleep("", 2); // Pausa
            System.out.println(); // Salt de línia
            return vips; // Torna el mateix array que ja existia fora fer canvis
        } else { // Si sí existeix:
            String vipsTemporal[] = new String[vips.length - 1]; // Nou array

            // Reordena
            System.arraycopy(vips, 0, vipsTemporal, 0, index);
            System.arraycopy(vips, index+1, vipsTemporal, index, vipsTemporal.length - index);

            // Notifica
            System.out.print("Esborrant \"" + vipEliminar +  "\" de la llista");
            sleep(".", 2); // Pausa
            System.out.println(); // Salt de línia
            return vipsTemporal; // Retorna el nou array
        }
    }

    // Reutilitzant la mateixa tècnica, cerca un VIP a la llista
    static void cercaVip(Scanner sc, String[] vips) {
        System.out.print("Introdueix el VIP a cercar: ");
        String vipCercar = sc.nextLine();

        System.out.print("Cercant"); // Simula un procés
        sleep(".", 3);

        // Comprova l'existència del VIP a la llista
        int index = Arrays.binarySearch(vips, vipCercar);
        if (index < 0) { // No existeix
            System.out.println(" Aquest nom no es troba a la llista.");
        } else { // Existeix
            System.out.println(" \"" + vipCercar + "\" s'ha trobat a la llista.");
        }

        // Finalitza
        System.out.print("Tornant al menú.");
        sleep("", 2);
        System.out.print(""); // Salt de línia
    }

    // Funció personalitzada per afegir pauses a les opcions del menú
    static void sleep(String text, int segons) { // Mètode per afegir pauses a les opcions del menú
        for (int i = 0 ; i < segons ; i++) { // Itera la quantitat de vegades que s'introdueixi com a paràmetre
            try {
                System.out.print(text);
                Thread.sleep(1000); // Com s'ha assignat com a unitat de temps 1000 milisegons, cada iteració serà 1 segon complet
            } catch (InterruptedException e) {
                System.out.println("Error."); // S'executa si s'interromp la pausa per alguna raó
            }
        }
    }

}
