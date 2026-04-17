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
import java.util.Random;
import java.util.Scanner;

public class GestorIberia implements AccionsGestor {
    // Canviem List per Arrays
    private Usuari[] llistaUsuaris;
    private Vol[] llistaVols;
    private Reserva[] llistaReserves;

    public GestorIberia() {
        // Inicialitzem els arrays buits (mida 0)
        this.llistaUsuaris = new Usuari[0];
        this.llistaVols = new Vol[0];
        this.llistaReserves = new Reserva[0];
    }

    @Override
    public void afegirVol(Vol vol) {
        if (vol == null) return;

        // Redimensionament manual de l'array de Vols
        Vol[] temp = new Vol[this.llistaVols.length + 1];
        for (int i = 0; i < this.llistaVols.length; i++) {
            temp[i] = this.llistaVols[i];
        }
        temp[temp.length - 1] = vol;
        this.llistaVols = temp;

        System.out.println("Vol " + vol.getCodi() + " afegit correctament.\n");
    }

    private void afegirUsuari(Usuari usuari) {
        if (usuari == null) return;

        Usuari[] temp = new Usuari[this.llistaUsuaris.length + 1];
        for (int i = 0; i < this.llistaUsuaris.length; i++) {
            temp[i] = this.llistaUsuaris[i];
        }
        temp[temp.length - 1] = usuari;
        this.llistaUsuaris = temp;
    }

    private void afegirReserva(Reserva reserva) {
        if (reserva == null) return;

        Reserva[] temp = new Reserva[this.llistaReserves.length + 1];
        for (int i = 0; i < this.llistaReserves.length; i++) {
            temp[i] = this.llistaReserves[i];
        }
        temp[temp.length - 1] = reserva;
        this.llistaReserves = temp;
    }

    public void crearVol() {
        Scanner sc = new Scanner(System.in);

        String origen;
        do {
            System.out.print("Origen del vol: ");
            origen = sc.nextLine();
        } while (origen.equals(""));

        String desti;
        do {
            System.out.print("Destí: ");
            desti = sc.nextLine();
        } while (desti.equals("") || desti.equalsIgnoreCase(origen));

        System.out.println("Data (dia, mes i any per separat):");
        int dia = sc.nextInt();
        int mes = sc.nextInt();
        int any = sc.nextInt();
        LocalDate data = LocalDate.of(any, mes, dia);

        System.out.print("Capacitat màxima del vol: ");
        int capacitat = sc.nextInt();

        System.out.print("Preu base: ");
        float preuBase = sc.nextFloat();

        System.out.print("Tipus de vol (1. Regular / 2. Low Cost): ");
        int tipus = sc.nextInt();
        sc.nextLine();

        Vol nouVol = null;
        if (tipus == 1) {
            nouVol = new VolRegular(origen, desti, data, capacitat, preuBase);
        } else if (tipus == 2) {
            nouVol = new VolLowCost(origen, desti, data, capacitat, preuBase);
        }

        if (nouVol == null) {
            System.out.println("Error: Tipus de vol no vàlid.");
            Vol.restaurarContador();
            return;
        }

        System.out.println("\n--- RESUM DEL NOU VOL ---");
        System.out.println("Ruta: " + origen + " -> " + desti);
        System.out.println("Data: " + data);
        System.out.println("Tipus: " + (nouVol instanceof VolRegular ? "Regular" : "Low Cost"));

        System.out.print("\nVols confirmar i guardar aquest vol? (S/N): ");
        String confirmacio = sc.nextLine();

        if (confirmacio.equalsIgnoreCase("S")) {
            this.afegirVol(nouVol);
        } else {
            System.out.println("Sistema: Operació cancel·lada.");
            Vol.restaurarContador();
        }
    }

    @Override
    public void realitzarReserva() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introdueix el DNI de l'usuari (ex: 111A): ");
        String dni = sc.nextLine();
        Usuari usuari = buscarUsuariPerDni(dni);

        if (usuari == null) {
            System.out.println("Error: No s'ha trobat cap usuari amb aquest DNI.");
            return;
        }

        System.out.println("--- Llista de vols disponibles ---");
        for (Vol v : this.llistaVols) {
            System.out.println(v.toString());
        }

        System.out.print("Introdueix l'ID del vol: ");
        int codi = sc.nextInt();
        Vol vol = buscarVolPerCodi(codi);

        if (vol == null) {
            System.out.println("Error: El codi de vol no existeix.");
            return;
        }

        int ocupades = comptarReservesActivesVol(vol.getCodi());
        if (ocupades >= vol.getCapacitatMaxima()) {
            System.out.println("Error: El vol està COMPLET.");
            return;
        }

        System.out.print("Quantes maletes vols portar? ");
        int maletes = sc.nextInt();
        sc.nextLine();

        double preuFinal = vol.calcularPreuVol(maletes);
        if (usuari instanceof UsuariPremium) {
            preuFinal = Math.round((preuFinal * 0.85) * 100.0) / 100.0;
            System.out.println("Descompte del 15% aplicat per Usuari Premium.");
        }

        System.out.println("\n--- RESUM DE LA RESERVA ---");
        System.out.println("Client: " + usuari.getNom());
        System.out.println("Preu Total: " + preuFinal + "€");

        System.out.print("\nVols confirmar la reserva? (S/N): ");
        if (sc.nextLine().equalsIgnoreCase("S")) {
            Reserva novaReserva = new Reserva(usuari, vol, maletes, preuFinal, EstatReserva.CONFIRMADA);
            this.afegirReserva(novaReserva);
            System.out.println(">>> Reserva realitzada amb èxit!");
        } else {
            System.out.println(">>> Operació cancel·lada.");
        }
    }

    private Usuari buscarUsuariPerDni(String dni) {
        for (Usuari u : this.llistaUsuaris) {
            if (u.getDni().equalsIgnoreCase(dni)) return u;
        }
        return null;
    }

    private Vol buscarVolPerCodi(int codi) {
        for (Vol v : this.llistaVols) {
            if (v.getCodi() == codi) return v;
        }
        return null;
    }

    private int comptarReservesActivesVol(int codiVol) {
        int contador = 0;
        for (Reserva r : this.llistaReserves) {
            if (r.getVol().getCodi() == codiVol && r.getEstat() == EstatReserva.CONFIRMADA) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public void llistarCatalegVols() {
        Scanner sc = new Scanner(System.in);
        LocalDate avui = LocalDate.now();

        System.out.println("\nFiltres: 1. Tots | 2. Avui | 3. Setmana");
        int opcio = sc.nextInt();

        System.out.println("\n--- CATÀLEG DE VOLS ---");
        for (Vol v : this.llistaVols) {
            if (opcio == 1) System.out.println(v.toString());
            else if (opcio == 2 && v.getData().equals(avui)) System.out.println(v.toString());
            else if (opcio == 3 && !v.getData().isBefore(avui) && !v.getData().isAfter(avui.plusDays(7))) {
                System.out.println(v.toString());
            }
        }
        System.out.println("-----------------------");
    }

    @Override
    public void cancelarReserva() {
        Scanner sc = new Scanner(System.in);
        System.out.print("DNI: "); String dni = sc.nextLine();
        System.out.print("ID Vol: "); int codi = sc.nextInt();

        for (Reserva r : this.llistaReserves) {
            if (r.getUsuari().getDni().equalsIgnoreCase(dni) &&
                    r.getVol().getCodi() == codi &&
                    r.getEstat() == EstatReserva.CONFIRMADA) {

                r.setEstat(EstatReserva.CANCELADA);
                System.out.println("Reserva cancel·lada.");
                return;
            }
        }
        System.out.println("No s'ha trobat la reserva.");
    }

    @Override
    public void mostrarHistorialUsuari() {
        Scanner sc = new Scanner(System.in);
        System.out.print("DNI: ");
        String dni = sc.nextLine();

        System.out.println("--- HISTORIAL DE " + dni + " ---");
        for (Reserva r : this.llistaReserves) {
            if (r.getUsuari().getDni().equalsIgnoreCase(dni)) {
                System.out.println(r.toString());
            }
        }
    }

    @Override
    public void generadorDades() {
        omplirUsuaris(5);
        omplirVols(5);
        System.out.println(">>> Sistema inicialitzat.");
    }

    private void omplirUsuaris(int quantitat) {
        String[] dnis = {"111A", "222A", "333A", "444A", "555A"};
        for (int i = 0; i < Math.min(quantitat, dnis.length); i++) {
            Usuari u = (i % 2 == 0) ?
                    new UsuariPremium(dnis[i], "Usuari " + i, LocalDate.now(), "Domicili") :
                    new Usuari(dnis[i], "Usuari " + i, LocalDate.now(), "Domicili");
            this.afegirUsuari(u);
        }
    }

    private void omplirVols(int quantitat) {
        for (int i = 0; i < quantitat; i++) {
            Vol v = (i % 2 == 0) ?
                    new VolRegular("Palma", "BCN", LocalDate.now(), 150, 50) :
                    new VolLowCost("Palma", "MAD", LocalDate.now(), 120, 30);
            this.afegirVol(v);
        }
    }
}