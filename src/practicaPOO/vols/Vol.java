package practicaPOO.vols;

import practicaPOO.interficies.Cobrament;

import java.time.LocalDate;

public abstract class Vol {
    int codi;
    String origen;
    String desti;
    LocalDate data;
    int capacitatMaxima;
    float preuBase;

    public Vol(int codi, String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        this.codi = codi;
        this.origen = origen;
        this.desti = desti;
        this.data = data;
        this.capacitatMaxima = capacitatMaxima;
        this.preuBase = preuBase;
    }

    @Override
    public String toString() {
        return "";
    }
}