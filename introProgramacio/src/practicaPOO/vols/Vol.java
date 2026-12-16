package practicaPOO.vols;

import practicaPOO.interficies.Cobrament;

import java.time.LocalDate;

public abstract class Vol {
    protected static int contadorCodis = 1;
    protected int codi;
    protected String origen;
    protected String desti;
    protected LocalDate data;
    protected int capacitatMaxima;
    protected float preuBase;

    public Vol(String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        this.codi = contadorCodis; // Assigna numero actual
        contadorCodis++;           // Incrementa pel següent vol
        this.origen = origen;
        this.desti = desti;
        this.data = data;
        this.capacitatMaxima = capacitatMaxima;
        this.preuBase = preuBase;
    }

    @Override
    public String toString() {
        return "ID: " + this.codi +
                " | " + this.origen + " -> " + this.desti +
                " | Data: " + this.data +
                " | Places: " + this.capacitatMaxima +
                " | Preu: " + this.preuBase + "€";
    }

    public static void restaurarContador() {
        contadorCodis--;
    }

    public abstract double calcularPreuVol(int maletes);

    public int getCodi() {
        return codi;
    }

    public void setCodi(int codi) {
        this.codi = codi;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDesti() {
        return desti;
    }

    public void setDesti(String desti) {
        this.desti = desti;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getCapacitatMaxima() {
        return capacitatMaxima;
    }

    public void setCapacitatMaxima(int capacitatMaxima) {
        this.capacitatMaxima = capacitatMaxima;
    }

    public float getPreuBase() {
        return preuBase;
    }

    public void setPreuBase(float preuBase) {
        this.preuBase = preuBase;
    }
}