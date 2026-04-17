package practicaPOO;

import java.util.Scanner;

public class Main {
    void main() {
        System.out.println("\nBenvingut al menú d'Areolínies Iberia");
        GestorIberia gestor = new GestorIberia();
        menuIberia(gestor);
    }

    private void menuIberia(GestorIberia gestor) {
        Scanner sc = new Scanner(System.in);
        boolean sortir = false;
        while (!sortir) {
            textMenuIberia();

            int opcioMenu = sc.nextInt();
            switch (opcioMenu) {
                case 1:
                    gestor.crearVol();
                    break;
                case 2:
                    gestor.generadorDades();
                    break;
                case 3:
                    gestor.llistarCatalegVols();
                    break;
                case 4:
                    gestor.realitzarReserva();
                    break;
                case 5:
                    gestor.mostrarHistorialUsuari();
                    break;
                case 6:
                    gestor.cancelarReserva();
                    break;
                default:

            }
        }

    }

    private void textMenuIberia() {
        System.out.print(
                "\n--- Menú ---\n" +
                        "1. Afegir vol\n" +
                        "2. Generador de dades\n" +
                        "3. Catàleg de vols\n" +
                        "4. Reserva d'un vol\n" +
                        "5. Historial de reserves (usuari)\n" +
                        "6. Cancel·lació de reserva\n" +
                        "------------\n" +
                        "Tria una opció: "
        );
    }
}
