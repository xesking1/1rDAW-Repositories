package practicaPOO.vols;

import java.time.LocalDate;

public abstract class Vol {
    int codi;
    String origen;
    String desti;
    LocalDate data;
    int capacitatMaxima;
    float preuBase;

    @Override
    public String toString() {
        return "";
    }
}
