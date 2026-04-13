package practicaPOO.vols;

import java.time.LocalDate;

public class VolRegular extends Vol {
    public VolRegular(int codi, String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        super(codi, origen, desti, data, capacitatMaxima, preuBase);
    }

    // Maleta facturada
    // Triar seient gratuit

    public void triarSeient() { }
}