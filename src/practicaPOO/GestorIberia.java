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
    private Usuari[] llistaUsuaris;
    private Vol[] llistaVols;
    private Reserva[] llistaReserves;

    public GestorIberia() {
        this.llistaUsuaris = new Usuari[0];
        this.llistaVols = new Vol[0];
        this.llistaReserves = new Reserva[0];
    }

    @Override
    public void afegirVol(Vol vol) {
        if (vol == null) return;

        // 1. Crea un array nou amb una posició més
        Vol[] temporal = new Vol[this.llistaVols.length + 1];

        // 2. Copia l'array antic al nou
        for (int i = 0; i < this.llistaVols.length; i++) {
            temporal[i] = this.llistaVols[i];
        }

        // 3. Afegir el nou vol a l'última posició i actualitza l'array definitiu
        temporal[temporal.length - 1] = vol;
        this.llistaVols = temporal;

        System.out.println("Vol " + vol.getCodi() + " afegit correctament.\n");
    }

    public void crearVol() {
        Scanner sc = new Scanner(System.in);

        // 1. Recollida de dades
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
        // He decidit usar un LocalDate enlloc d'un int per major comoditat per formatar-ho
        // i per a comparar dates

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

        // 5. Confirmació
        System.out.print("\nVols confirmar i guardar aquest vol? (S/N): ");
        String confirmacio = sc.nextLine();

        // 6. Guarda el vol
        if (confirmacio.equalsIgnoreCase("S")) {
            this.afegirVol(nouVol); // Aquí és on entra a la llista
            System.out.println("Sistema: Vol guardat correctament.");
        } else {
            System.out.println("Sistema: Operació cancel·lada. El vol ha estat descartat.\n");
            Vol.restaurarContador(); // Decrementa el contador
            // El vol no es guarda a cap lloc i es perd
        }
    }

    @Override
    public void generadorDades() {
        this.omplirUsuaris(10);
        System.out.println("\nUsuaris afegits correctament.\n");
        this.omplirVols(8);
        System.out.println(">>> Sistema omplit amb èxit.");
    }

    private void afegirUsuari(Usuari usuari) {
        if (usuari != null) {
            Usuari[] nouArray = new Usuari[this.llistaUsuaris.length + 1];
            System.arraycopy(this.llistaUsuaris, 0, nouArray, 0, this.llistaUsuaris.length);
            nouArray[nouArray.length - 1] = usuari;
            this.llistaUsuaris = nouArray;
        }
    }

    private void afegirReserva(Reserva reserva) {
        if (reserva != null) {
            Reserva[] nouArray = new Reserva[this.llistaReserves.length + 1];
            System.arraycopy(this.llistaReserves, 0, nouArray, 0, this.llistaReserves.length);
            nouArray[nouArray.length - 1] = reserva;
            this.llistaReserves = nouArray;
        }
    }

    private void omplirUsuaris(int quantitat) {
        String[] noms = {"Marc", "Julia", "Pau", "Laia", "Antoni", "Marta", "Joan", "Carme"};
        String[] cognoms = {"Serra", "Cases", "Puig", "Vila", "Roca", "Font", "Soler", "Vidal"};
        String[] dnis = {"111A", "222A", "333A", "444A", "555A", "666A", "777A", "888A", "999A", "000A"};

        Random rand = new Random();

        // Es marca un límit per a la quantitat d'usuaris que es crearan al bucle
        int limit = Math.min(quantitat, dnis.length);

        for (int i = 0; i < limit; i++) {
            String dni = dnis[i];
            String nomComplet = noms[rand.nextInt(noms.length)] + " " + cognoms[rand.nextInt(cognoms.length)]; // Es concatenen un nom i llinatges aleatoris de dins els arrays
            LocalDate dataNaix = LocalDate.of(1980 + rand.nextInt(30), 1, 1); // Es genera una data aleatòria des del 1980
            String domicili = "Carrer de l'Aviació, " + (i + 1); // I un carrer predeterminat

            Usuari nou;
            // Es tria si es Normal o Premium
            if (i % 2 == 0) {
                nou = new UsuariPremium(dni, nomComplet, dataNaix, domicili);
            } else {
                nou = new Usuari(dni, nomComplet, dataNaix, domicili);
            }

            // I s'afegeix l'usuari a l'array del gestor
            this.afegirUsuari(nou);
        }
    }

    private void omplirVols(int quantitat) {
        String[] ciutats = {"Palma", "Barcelona", "Madrid", "Valencia", "Eivissa", "Sevilla"};
        Random rand = new java.util.Random();

        for (int i = 0; i < quantitat; i++) {
            String origen = ciutats[rand.nextInt(ciutats.length)]; // Mateix procediment que amb els usuaris
            String desti;
            do {
                desti = ciutats[rand.nextInt(ciutats.length)];
            } while (desti.equals(origen));

            LocalDate data = LocalDate.now().plusDays(rand.nextInt(15)); // Es genera una data a partir d'avui en una quantitat aleatòria de fins a 15 dies
            float preuBase = 50 + rand.nextFloat() * 100;

            // I alterna Vol Regular i Low Cost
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
        LocalDate setmanaQueVe = avui.plusDays(7); // Guarda variables del dia que és avui i d'aqui una setmana per poder filtrar vols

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
            } else if (opcio == 2) { // Només els d'avui
                if (v.getData().equals(avui)) {
                    System.out.println(v);
                }
            } else if (opcio == 3) { // Els de la setmana (avui + 7 dies)
                if (!v.getData().isBefore(avui) && !v.getData().isAfter(setmanaQueVe)) {
                    System.out.println(v);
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

        // 1. Identificar l'Usuari
        System.out.print("Introdueix el DNI de l'usuari (ex: 111A): ");
        String dni = sc.nextLine();
        Usuari usuari = buscarUsuariPerDni(dni);

        if (usuari == null) {
            System.out.println("Error: No s'ha trobat cap usuari amb aquest DNI.");
            return;
        }

        // 2. Identificar el Vol
        System.out.println("--- LLista de vols ---");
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

        // 3. Comprovar capacitat
        int ocupades = comptarReservesActivesVol(vol.getCodi());
        if (ocupades >= vol.getCapacitatMaxima()) {
            System.out.println("Error: El vol està COMPLET.");
            return;
        }

        System.out.println("Places disponibles: " + (vol.getCapacitatMaxima() - ocupades));

        // 4. Demanar maletes
        System.out.print("Quantes maletes vols portar? ");
        int maletes = sc.nextInt();
        sc.nextLine(); // Buffer

        // 5. Gestió de Seients (si és vol regular)
        int seientTriat = 0;
        if (vol instanceof VolRegular) {
            VolRegular volReg = (VolRegular) vol; // Casting a vol regular
            boolean ocupat = true;

            while (ocupat) {
                System.out.print("Tria un seient (1 - " + volReg.getCapacitatMaxima() + "): ");
                seientTriat = sc.nextInt();
                sc.nextLine();

                if (seientTriat > 0 && seientTriat <= volReg.getCapacitatMaxima()) {
                    if (volReg.seientLliure(seientTriat)) {
                        volReg.ocuparSeient(seientTriat); // Reserva temporalment
                        ocupat = false;
                        System.out.println("Seient " + seientTriat + " seleccionat.");
                    } else {
                        System.out.println("Error: El seient ja està ocupat.");
                    }
                } else {
                    System.out.println("Error: Número de seient no vàlid.");
                }
            }
        }

        // 6. Càlcul de preu
        double preuFinal = vol.calcularPreuVol(maletes);
        if (usuari instanceof UsuariPremium) {
            System.out.println("Descompte de " + (preuFinal * 0.15) + "€ (Premium).");
            preuFinal = preuFinal * 0.85;
        }

        // 7. Resum i confirmació
        System.out.println("\n--- RESUM DE LA RESERVA ---");
        System.out.println("Client: " + usuari.getNom());
        System.out.println("Ruta: " + vol.getOrigen() + " -> " + vol.getDesti());
        System.out.println("Seient: " + (seientTriat > 0 ? seientTriat : "Aleatori (Low Cost)"));

        preuFinal = Math.round(preuFinal * 100.0) / 100.0;
        System.out.println("Preu Total: " + preuFinal + "€");

        System.out.print("\nVols confirmar la reserva? (S/N): ");
        String confirmacio = sc.nextLine();

        if (confirmacio.equalsIgnoreCase("S")) {
            Reserva novaReserva = new Reserva(usuari, vol, maletes, preuFinal, EstatReserva.CONFIRMADA, seientTriat);
            this.afegirReserva(novaReserva);
            System.out.println(">>> Reserva realitzada amb èxit!");
        } else {
            // Si es cancela, s'allibera el seient
            if (vol instanceof VolRegular && seientTriat > 0) {
                ((VolRegular) vol).alliberarSeient(seientTriat);
            }
            System.out.println(">>> Operació cancel·lada.");
        }
    }

    // Mètode auxiliar per comprovar si existeix un vol
    private Vol buscarVolPerCodi(int codi) {
        for (Vol v : this.llistaVols) {
            if (v.getCodi() == codi) {
                return v; // Vol trobat
            }
        }
        return null; // Si no el troba, retorna null
    }

    private Usuari buscarUsuariPerDni(String dni) {
        for (Usuari u : this.llistaUsuaris) {
            // Compara el paràmetre amb cada DNI
            if (u.getDni().equalsIgnoreCase(dni)) {
                return u; // Si el troba, el retorna
            }
        }
        // Si acaba el bucle i no ha trobat res, retorna null
        return null;
    }

    // Mètode auxiliar per tenir en compte el límit de reserves per a un vol
    private int comptarReservesActivesVol(int codiVol) {
        int contador = 0;
        for (Reserva r : this.llistaReserves) {
            // Compta si el vol coincideix i la reserva està confirmada
            if (r.getVol().getCodi() == codiVol && r.getEstat() == EstatReserva.CONFIRMADA) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public void mostrarHistorialUsuari() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdueix el DNI de l'usuari: ");
        String dni = sc.nextLine();

        System.out.println("--- HISTORIAL DE RESERVES PER AL DNI: " + dni + " ---");
        boolean teReserves = false;

        for (Reserva r : this.llistaReserves) {
            if (r.getUsuari().getDni().equalsIgnoreCase(dni)) {
                System.out.println(r);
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
        System.out.print("DNI de l'usuari (ex: 111A): ");
        String dni = sc.nextLine();
        System.out.println("\n--- Les teves reserves actives ---");
        boolean teReservesActives = false;
        for (Reserva r : this.llistaReserves) {
            if (r.getUsuari().getDni().equalsIgnoreCase(dni) && r.getEstat() == EstatReserva.CONFIRMADA) {
                // Mostrem el codi i la ruta per facilitar la tria
                System.out.println("ID: " + r.getVol().getCodi() + " | " + r.getVol().getOrigen() + " -> " + r.getVol().getDesti());
                teReservesActives = true;
            }
        }

        if (!teReservesActives) {
            System.out.println("No tens cap reserva activa per cancel·lar.");
            return; // Surt si no hi ha res a fer
        }
        System.out.print("ID del vol a cancel·lar: ");
        int codi = sc.nextInt();

        boolean trobat = false;
        for (Reserva r : this.llistaReserves) {
            // Busquem la reserva activa d'aquell usuari en aquell vol
            if (r.getUsuari().getDni().equalsIgnoreCase(dni) &&
                    r.getVol().getCodi() == codi &&
                    r.getEstat() == EstatReserva.CONFIRMADA) {

                r.setEstat(EstatReserva.CANCELADA);
                if (r.getVol() instanceof VolRegular) { // Si és regular, allibera el seient
                    VolRegular vr = (VolRegular) r.getVol();
                    vr.alliberarSeient(r.getNumSeient());
                }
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