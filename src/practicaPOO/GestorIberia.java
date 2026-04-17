package practicaPOO;

import practicaPOO.comptabilitat.Reserva;
import practicaPOO.enums.EstatReserva;
import practicaPOO.interficies.AccionsGestor;
import practicaPOO.usuaris.Usuari;
import practicaPOO.usuaris.UsuariPremium;
import practicaPOO.vols.Vol;
import practicaPOO.vols.VolLowCost;
import practicaPOO.vols.VolRegular;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GestorIberia implements AccionsGestor {
    private List<Usuari> llistaUsuaris;
    private List<Vol> llistaVols;
    private List<Reserva> llistaReserves;

    public GestorIberia() {
        this.llistaUsuaris = new ArrayList<>();
        this.llistaVols = new ArrayList<>();
        this.llistaReserves = new ArrayList<>();
    }

    @Override
    public void afegirVol(Vol vol) {
        // Valida que sigui un vol vàlid o existent
        if (vol == null) {
            System.out.println("Error: No es pot afegir un vol inexistent.");
            return;
        }

        // Despres de comprovar afegeix el vol a la llista
        this.llistaVols.add(vol);
        System.out.println("Vol " + vol.getCodi() + " afegit correctament.\n");
    }

    public void crearVol() {
        Scanner sc = new Scanner(System.in);

        // 1. Recollida de dades comunes
        String origen;
        do {
            System.out.print("Origen del vol: ");
            origen = sc.nextLine();
        } while (origen.equals(""));

        String desti;
        do {
            System.out.print("Destí: ");
            desti = sc.nextLine();
        } while (desti.equals("")); // Controla que el destí no sigui igual a l'origen

        System.out.println("Data (dia, mes i any per separat):");
        int dia = sc.nextInt();
        int mes = sc.nextInt();
        int any = sc.nextInt();
        LocalDate data = LocalDate.of(any, mes, dia);

        System.out.print("Capacitat màxima del vol: ");
        int capacitat = sc.nextInt();

        System.out.print("Preu base: ");
        float preuBase = sc.nextFloat();

        // 2. Selecció del tipus de vol
        System.out.print("Tipus de vol (1. Regular / 2. Low Cost): ");
        int tipus = sc.nextInt();
        sc.nextLine(); // Neteja de buffer

        // 3. Preparació i creació del vol fora guardar-lo
        Vol nouVol = null;

        if (tipus == 1) {
            // El constructor de Vol ya se encarga de asignar el código correlativo
            nouVol = new VolRegular(origen, desti, data, capacitat, preuBase);
        } else if (tipus == 2) {
            nouVol = new VolLowCost(origen, desti, data, capacitat, preuBase);
        }

        // 4. Validació del vol
        if (nouVol == null) {
            System.out.println("Error: Tipus de vol no vàlid. Operació avortada.");
            Vol.restaurarContador(); // Decrementa el contador
            return;
        }

        System.out.println("\n--- RESUM DEL NOU VOL ---");
        System.out.println("Ruta: " + origen + " -> " + desti);
        System.out.println("Data: " + data);
        System.out.println("Tipus: " + (nouVol.getClass().getSimpleName().equals("VolRegular") ? "Regular" : "Low Cost"));

        System.out.print("\nVols confirmar i guardar aquest vol? (S/N): ");
        String confirmacio = sc.nextLine();

        if (confirmacio.equalsIgnoreCase("S")) {
            this.afegirVol(nouVol); // Aquí és on entra a la llista
            System.out.println("Sistema: Vol guardat correctament.");
        } else {
            System.out.println("Sistema: Operació cancel·lada. L'objecte ha estat descartat.\n");
            Vol.restaurarContador(); // Decrementa el contador
            // El vol es perd si no es fa el .add()
        }
    }

    private Vol buscarVolPerCodi(int codi) {
        for (Vol v : this.llistaVols) {
            if (v.getCodi() == codi) {
                return v; // Vol trobat
            }
        }
        return null; // Si no el troba, retorna null
    }

    @Override
    public void generadorDades() {
        this.omplirUsuaris(10);
        this.omplirVols(8);
        System.out.println(">>> Sistema omplit amb èxit.");
    }

    private void omplirUsuaris(int quantitat) {
        String[] noms = {"Marc", "Julia", "Pau", "Laia", "Antoni", "Marta", "Joan", "Carme"};
        String[] cognoms = {"Serra", "Cases", "Puig", "Vila", "Roca", "Font", "Soler", "Vidal"};
        String[] dnis = {"111A", "222A", "333A", "444A", "555A", "666A", "777A", "888A", "999A", "000A"};
        Random rand = new java.util.Random();

        for (int i = 0; i < quantitat; i++) {
            String dni = dnis[i];
            String nomComplet = noms[rand.nextInt(noms.length)] + " " + cognoms[rand.nextInt(cognoms.length)];
            LocalDate dataNaix = LocalDate.of(1980 + rand.nextInt(30), 1, 1);
            String domicili = "Carrer de l'Aviació, " + (i + 1);

            // Alterna normal i premium
            if (i % 2 == 0) {
                this.llistaUsuaris.add(new UsuariPremium(dni, nomComplet, dataNaix, domicili));
            } else {
                this.llistaUsuaris.add(new Usuari(dni, nomComplet, dataNaix, domicili));
            }
        }
    }

    private void omplirVols(int quantitat) {
        String[] ciutats = {"Palma", "Barcelona", "Madrid", "Valencia", "Eivissa", "Sevilla"};
        Random rand = new java.util.Random();

        for (int i = 0; i < quantitat; i++) {
            String origen = ciutats[rand.nextInt(ciutats.length)];
            String desti;
            do {
                desti = ciutats[rand.nextInt(ciutats.length)];
            } while (desti.equals(origen));

            LocalDate data = LocalDate.now().plusDays(rand.nextInt(15));
            float preuBase = 50 + rand.nextFloat() * 100;

            // Alterna regular y lowcost
            if (i % 2 == 0) {
                this.afegirVol(new VolRegular(origen, desti, data, 150, preuBase));
            } else {
                this.afegirVol(new VolLowCost(origen, desti, data, 120, preuBase));
            }
        }
    }

    @Override
    public void llistarCatalegVols() {
        LocalDate avui = LocalDate.now();
        LocalDate setmanaQueVe = avui.plusDays(7);

        System.out.print("\nFiltres:\n" +
                "1. Tots els vols\n" +
                "2. Els d'avui\n" +
                "3. Els d'aquesta setmana\n" +
                "Selecciona un: ");
        Scanner sc = new Scanner(System.in);
        int opcio = sc.nextInt();

        System.out.println("\n--- CATÀLEG DE VOLS ---");

        for (Vol v : this.llistaVols) {
            if (opcio == 1) { // Tots els vols
                System.out.println(v.toString());
            }
            else if (opcio == 2) { // Només els d'avui
                if (v.getData().equals(avui)) {
                    System.out.println(v.toString());
                }
            }
            else if (opcio == 3) { // Els de la setmana (avui + 7 dies)
                // Si la data no és abans d'avui I no és després de la setmana que ve
                if (!v.getData().isBefore(avui) && !v.getData().isAfter(setmanaQueVe)) {
                    System.out.println(v.toString());
                }
            }
        }
        System.out.print("-----------------------\n" +
                "Pitja Enter per tornar al menú.");
        sc.nextLine();
        sc.nextLine();
    }

    @Override
    public void realitzarReserva() {
        Scanner sc = new Scanner(System.in);

        // 1. Identificar l'Usuari (per DNI)
        System.out.print("Introdueix el DNI de l'usuari (ex: 111A): ");
        String dni = sc.nextLine();
        Usuari usuari = buscarUsuariPerDni(dni);

        if (usuari == null) {
            System.out.println("Error: No s'ha trobat cap usuari amb aquest DNI.");
            return;
        }

        System.out.println("--- LLista de vols ---");
        for (Vol v : this.llistaVols) {
            System.out.println(v.toString());
        }
        // 2. Identificar el Vol (per Codi)
        System.out.print("Introdueix l'ID del vol: ");
        int codi = sc.nextInt();
        Vol vol = buscarVolPerCodi(codi);

        if (vol == null) {
            System.out.println("Error: El codi de vol no existeix.");
            return;
        }

        int ocupades = comptarReservesActivesVol(vol.getCodi());
        if (ocupades >= vol.getCapacitatMaxima()) {
            System.out.println("Error: El vol està COMPLET. No es poden fer més reserves.");
            return; // Cortamos el proceso aquí
        }

        // Si arriba aqui, hi ha lloc
        System.out.println("Places disponibles: " + (vol.getCapacitatMaxima() - ocupades));

        // 3. Demanar maletes
        System.out.print("Quantes maletes vols portar? ");
        int maletes = sc.nextInt();
        sc.nextLine(); // Neteja de buffer

        // 4. Càlcul de preu (Polimorfisme de Vol + Lògica d'Usuari)
        // El mètode calcularPreuVol ja està programat a VolRegular i VolLowCost
        double preuFinal = vol.calcularPreuVol(maletes);

        // Si l'usuari és Premium, apliquem el 15% de descompte sobre el total
        if (usuari instanceof UsuariPremium) {
            System.out.println("Descompte de " + preuFinal * 0.85 + "€ per ser Usuari Premium.");
            preuFinal = preuFinal * 0.85;
        }

        // 5. Resum i Confirmació Final
        System.out.println("\n--- RESUM DE LA RESERVA ---");
        System.out.println("Client: " + usuari.getNom());
        System.out.println("Ruta: " + vol.getOrigen() + " -> " + vol.getDesti());
        System.out.println("Maletes: " + maletes);
        System.out.println("Estat inicial: " + EstatReserva.CONFIRMADA);
        System.out.println("Preu Total: " + preuFinal + "€");

        System.out.print("\nVols confirmar la reserva? (S/N): ");
        String confirmacio = sc.nextLine();

        if (confirmacio.equalsIgnoreCase("S")) {
            // Creem l'objecte reserva amb l'estat CONFIRMADA per defecte
            Reserva novaReserva = new Reserva(usuari, vol, maletes, preuFinal, EstatReserva.CONFIRMADA);

            // La guardem a la llista del Gestor
            this.llistaReserves.add(novaReserva);

            System.out.println(">>> Reserva realitzada amb èxit!");
        } else {
            System.out.println(">>> Operació cancel·lada.");
        }
    }

    private Usuari buscarUsuariPerDni(String dni) {
        // Recorrem la llista d'usuaris que ja tens creada
        for (Usuari u : this.llistaUsuaris) {
            // Comparem el DNI de l'objecte amb el que ens han passat
            // Fem servir equalsIgnoreCase per si l'usuari posa la lletra en minúscula
            if (u.getDni().equalsIgnoreCase(dni)) {
                return u; // Si el trobem, el retornem immediatament
            }
        }
        // Si acaba el bucle i no hem trobat res, retornem null
        return null;
    }

    private int comptarReservesActivesVol(int codiVol) {
        int contador = 0;
        for (Reserva r : this.llistaReserves) {
            // Compta si el vol coincideix i està confirmada
            if (r.getVol().getCodi() == codiVol && r.getEstat() == EstatReserva.CONFIRMADA) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public void mostrarHistorialUsuari() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introdueix el DNI de l'usuari: ");
        String dni = sc.nextLine();

        System.out.println("--- HISTORIAL DE RESERVES PER AL DNI: " + dni + " ---");
        boolean teReserves = false;

        for (Reserva r : this.llistaReserves) {
            if (r.getUsuari().getDni().equalsIgnoreCase(dni)) {
                System.out.println(r.toString());
                teReserves = true;
            }
        }

        if (!teReserves) {
            System.out.println("Aquest usuari encara no té cap reserva.");
        }
    }

    @Override
    public void cancelarReserva() {
        Scanner sc = new Scanner(System.in);
        System.out.print("DNI de l'usuari: ");
        String dni = sc.nextLine();
        System.out.print("Codi del vol a cancel·lar: ");
        int codi = sc.nextInt();

        boolean trobat = false;
        for (Reserva r : this.llistaReserves) {
            // Busquem la reserva activa d'aquell usuari en aquell vol
            if (r.getUsuari().getDni().equalsIgnoreCase(dni) &&
                    r.getVol().getCodi() == codi &&
                    r.getEstat() == EstatReserva.CONFIRMADA) {

                r.setEstat(EstatReserva.CANCELADA);
                System.out.println("Reserva cancel·lada amb èxit. La plaça ha quedat lliure.");
                trobat = true;
                break;
            }
        }

        if (!trobat) {
            System.out.println("No s'ha trobat cap reserva activa amb aquestes dades.");
        }
    }
}
