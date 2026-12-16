package practicaPOO.comptabilitat;

import practicaPOO.enums.EstatReserva;
import practicaPOO.interficies.Cobrament;
import practicaPOO.usuaris.Usuari;
import practicaPOO.vols.Vol;

public class Reserva implements Cobrament {
    private Usuari usuari;
    private Vol vol;
    private int maletes;
    private double preuFinal;
    private EstatReserva estat; // Saber si està confirmada o cancelada
    private int numSeient; // Guardem el seient (0 si és LowCost)

    public Reserva(Usuari usuari, Vol vol, int maletes, double preuFinal, EstatReserva estat, int numSeient) {
        this.usuari = usuari;
        this.vol = vol;
        this.maletes = maletes;
        this.preuFinal = preuFinal;
        this.estat = estat;
        this.numSeient = numSeient;
    }

    public int getNumSeient() { return numSeient; }

    @Override
    public String toString() {
        // Determinem què mostrar per al seient
        String infoSeient = (this.numSeient > 0) ? String.valueOf(this.numSeient) : "No assignat (Low Cost)";

        return "RESERVA [" + this.estat + "]\n" +
                "  Passatger: " + this.usuari.getNom() + " (" + this.usuari.getDni() + ")\n" +
                "  Vol: " + this.vol.getOrigen() + " -> " + this.vol.getDesti() + " | Data: " + this.vol.getData() + "\n" +
                "  Detalls: " + this.maletes + " maletes | Seient: " + infoSeient + "\n" +
                "  Import total: " + this.preuFinal + "€\n" +
                "----------------------------------------------";
    }

    @Override
    public double calcularPreuFinal() {
        return this.preuFinal;
    }

    public EstatReserva getEstat() {
        return estat;
    }

    public void setEstat(EstatReserva estat) {
        this.estat = estat;
    }

    public Vol getVol() {
        return vol;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    public double getPreuFinal() {
        return preuFinal;
    }
}