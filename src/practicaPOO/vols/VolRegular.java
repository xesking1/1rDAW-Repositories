package practicaPOO.vols;

import java.time.LocalDate;

public class VolRegular extends Vol {
    public VolRegular(String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        super(origen, desti, data, capacitatMaxima, preuBase);
    }
    // Maleta facturada
    // Triar seient gratuit

    @Override
    public String toString() {
        return super.toString() + " | [Regular: Maleta inclosa]";
    }

    @Override
    public double calcularPreuVol(int maletes) {
        return getPreuBase();
    }
}