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

    // Modifiquem el constructor per rebre el preu i l'estat
    public Reserva(Usuari usuari, Vol vol, int maletes, double preuFinal, EstatReserva estat) {
        this.usuari = usuari;
        this.vol = vol;
        this.maletes = maletes;
        this.preuFinal = preuFinal;
        this.estat = estat;
    }

    @Override
    public String toString() {
        return "RESERVA [" + this.estat + "]\n" +
                "  Pasatger: " + this.usuari.getNom() + " (" + this.usuari.getDni() + ")\n" +
                "  Vol: " + this.vol.getOrigen() + " -> " + this.vol.getDesti() + " | Data: " + this.vol.getData() + "\n" +
                "  Detalls: " + this.maletes + " maletes | Import total: " + this.preuFinal + "€\n" +
                "----------------------------------------------";
    }

    @Override
    public double calcularPreuFinal() {
        // Ara simplement retornem el preu que ja hem calculat al Gestor
        return this.preuFinal;
    }

    // GETTERS I SETTERS (Molt importants pel Gestor)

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