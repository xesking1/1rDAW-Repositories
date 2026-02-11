package practica;

import java.util.Arrays;
import java.util.Scanner;

public class CinesDAW {
    static String VERD = "\u001B[32m";
    static String VERMELL = "\u001B[31m";
    static String RESET = "\u001B[0m";
    static String BOLD = "\u001B[1m";

    void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char sala[][] = new char[5][5];
        salaDefault(sala);
        String vips[] = new String[0];

        menuCine(sc, sala, vips);

        imprimirSala(sala);
    }

    static void menuCine(Scanner sc, char sala[][], String vips[]) {
        int opcioMenu;
        do {
            System.out.print(textMenu()); // Mostra el menú
            opcioMenu = sc.nextInt();
            sc.nextLine(); // Reset buffer
            System.out.println(); // Salt de línea
            switch (opcioMenu) {
                case 1:
                    imprimirSala(sala); // Mostra una vista detallada de la sala
                    System.out.print("Pitja Enter per sortir de la vista de la sala. "); // Atura la consola per poder veure la vista
                    sc.nextLine(); // Reset buffer
                    break;
                case 2:
                    // // FALTA AFEGIR CONTROL DE SALA PLENA
                    reservaButaca(sc, sala); // Sempre que surt del bucle és perquè ha reservat
                    break;
                case 3:
                    mostrarVips(sc, vips); // Mostra l'array vips
                    break;
                case 4:
                    vips = afegirVip(sc, vips); // L'array antic es recicla i s'actualitza a l'adreça del nou array
                    // creat dins el mètode. Ara amb el nou vip i 1 posició més llarg
                    break;
                case 5:
                    vips = eliminarVip(sc, vips);
                    break;
                case 6:
                    break;
                case 7:
                    break;

            }
        } while (opcioMenu != 7);
    }

    static void reservaButaca(Scanner sc, char sala[][]) {
        boolean butacaValida = false;
        while(!butacaValida) { // 0
            imprimirSalaSimple(sala); // Mostra una vista de la sala i les butaques lliures i ocupades
            System.out.println("Introdueix un -1 a qualsevol opció per cancelar la reserva");
            System.out.print("Introdueix la fila (1-5: ");
            int fila = sc.nextInt() - 1; // Resta 1 perquè coincideixi amb l'índex de l'array
            if (comprovarCancelacio(fila)) return;

            System.out.print("I butaca (1-5): ");
            int butaca = sc.nextInt() - 1;
            sc.nextLine(); // Reset buffer
            if (comprovarCancelacio(butaca)) return;

            String resultatReserva; // Variable per mostrar el resultat de la reserva depenent de diferents factors
            if (fila < 1 || fila > 5) { // Controla el rang de la fila
                resultatReserva = "La fila és incorrecta\n";

            } else if (butaca < 1 || butaca > 5) { // I el de la columna/butaca
                resultatReserva = "La butaca és incorrecta.\n";

            } else { // Entra si són dins el rang
                if (sala[fila][butaca] == 'L') { // Si està lliure ('L')
                    resultatReserva = "La butaca seleccionada està " + VERD + "lliure" + RESET + ". Realitzant reserva";
                    butacaValida = true;
                    sala[fila][butaca] = 'O';
                } else { // O si està ocupada ('O')
                    resultatReserva = "La butaca seleccionada ja està " + VERMELL + "ocupada" + RESET + ". Torna a provar.\n";
                }
            }
            System.out.print(resultatReserva); // Imprimeix la resposta assignada
        }
        sleep(".", 4); // Una pausa de 4 segons per simular que està processant
        System.out.println(); // Doble salt de línea perquè es vegi millor

        System.out.print("Reserva completada. Tornant al menú.");
        sleep("", 2); // Pausa de dos segons perquè es vegi el missatge
        System.out.println(); // Salt de línia
    }

    static boolean comprovarCancelacio(int a) {
        if (a == -2) {
            System.out.print("Tornant al menú.");
            sleep("", 2);
            System.out.println(); // Salt de línia
            return true;
        } else {
            return false;
        }
    }

    static void salaDefault(char sala[][]) {
        for (int i = 0 ; i < sala.length ; i++) {
            for (int j = 0 ; j < sala[i].length ; j++) {
                sala[i][j] = 'L';
            }
        }
    }

    static String textMenu() {
        return """
               \s
                === GESTIÓ CINES DAW ===
                1. Veure Estat de la Sala
                2. Reservar Butaca
                3. Mostrar Llista VIP
                4. Afegir Convidat VIP (Inserció Ordenada)
                5. Eliminar Convidat VIP
                6. Buscar si un VIP està a la llista
                7. Sortir
                ------------------------
                Tria una opció:\s""";
    }

    static void imprimirSala(char sala[][]) {
        System.out.println("    ___________________________________");
        System.out.println("    \\                                 /");
        System.out.println("     \\                               /");
        System.out.println("      \\_____________________________/\n");

        // Imprimir columnes
        System.out.print("       ");
        for (int numColumna = 1; numColumna <= 5; numColumna++)  {
            System.out.print("  " + numColumna + "   ");
        }
        System.out.println("\n");

        // Imprimir files (butaques)
        int numFila = 1;
        for (int i = 0; i < 5; i++) {
            System.out.print("  " + BOLD + numFila + RESET + "    "); // Letra de la fila
            for (int j = 0; j < 5; j++) {
                char estado = sala[i][j];
                String color = (estado == 'L') ? VERD : VERMELL;

                // Format de la butaca: [ L ] o [ O ]
                System.out.print("[" + color + " " + estado + " " + RESET + "] ");
            }
            System.out.println("\n");
            numFila++;
        }
    }

    static void imprimirSalaSimple(char sala[][]) {
        // 2. Imprimir las columnas (números)
        System.out.print("    ");
        for (int columna = 1; columna <= 5; columna++) System.out.print("  " + columna + "   ");
        System.out.println();

        // 3. Imprimir las filas (números)
        int fila = 1;
        for (int i = 0; i < 5; i++) {
            System.out.print("  " + BOLD + fila + RESET + " "); // Letra de la fila
            for (int j = 0; j < 5; j++) {
                char estado = sala[i][j];
                String color = (estado == 'L') ? VERD : VERMELL;

                // Formato de la butaca: [ L ] o [ O ]
                System.out.print("[" + color + " " + estado + " " + RESET + "] ");
            }
            System.out.println();
            fila++;
        }
    }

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
                    System.out.println(vips[i] + "\n");
                }
            }
            System.out.print("Pitja Enter per tornar al menú. "); // Deixa veure la llista
            sc.nextLine(); // Reset buffer
        }
    }

    static String[] afegirVip(Scanner sc, String vips[]) {
        System.out.print("Introdueix el nom a afegir: ");
        String nouVip = sc.nextLine();

        int index = Arrays.binarySearch(vips, nouVip); // Emmagatzema on hi ha/hauria d'haver el nom introduit
        if (index < 0) { // Si és negatiu, converteix el valor a l'índex real que es necessita
            index = -(index+1);
        }

        String vipsTemporal[] = new String[vips.length+1]; // Nou array 1 posició més llarg

        System.arraycopy(vips, 0, vipsTemporal, 0, index); // Copia la primera part abans de l'índex
        vipsTemporal[index] = nouVip; // Copia el nou VIP a l'índex
        System.arraycopy(vips, index, vipsTemporal, index+1, vipsTemporal.length - index - 1); // Copia la part després de l'índex


        System.out.print("VIP afegit. Tornant al menú."); // Notifica que s'ha afegit el VIP
        sleep("", 2); // Pausa
        System.out.println(); // Salt de línia
        return vipsTemporal; // Retorna aquest nou array, que acabarà sent assignat a l'array original
    }

    static String[] eliminarVip(Scanner sc, String vips[]) {
        System.out.print("Introdueix el VIP a eliminar: ");
        String vipEliminar = sc.nextLine();

        int index = Arrays.binarySearch(vips, vipEliminar);
        if (index < 0) {
            System.out.print("Aquest nom no es troba a la llista. Tornant al menú.");
            sleep("", 2); // Pausa
            System.out.println(); // Salt de línia
            return vips; // Torna el mateix array que ja existia
        } else {
            String vipsTemporal[] = new String[vips.length - 1];

            System.arraycopy(vips, 0, vipsTemporal, 0, index);
            System.arraycopy(vips, index+1, vipsTemporal, index, vipsTemporal.length - index - 1);

            System.out.print("Esborrant el VIP de la llista");
            sleep(".", 2); // Pausa
            System.out.println(); // Salt de línia
            return vipsTemporal;

        }
    }

    static void sleep(String text, int segons) { // Mètode per afegir pauses a les opcions del menú
        for (int i = 0 ; i < segons ; i++) {
            try {
                System.out.print(text);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // S'executa si s'interromp la pausa
                System.out.println("Error.");
            }
        }
    }

}
