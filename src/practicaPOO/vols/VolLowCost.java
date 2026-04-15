package practicaPOO.vols;

import java.time.LocalDate;

public class VolLowCost extends Vol{
    double preuMaleta = 50;

    public VolLowCost(int codi, String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        super(codi, origen, desti, data, capacitatMaxima, preuBase);
    }

    // Seient aleatori

    // Cobra recàrrec fix per cada maleta
}
