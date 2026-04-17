package practicaPOO.vols;

import java.time.LocalDate;

public class VolLowCost extends Vol{
    private static double PREU_MALETA = 20;

    public VolLowCost(String origen, String desti, LocalDate data, int capacitatMaxima, float preuBase) {
        super(origen, desti, data, capacitatMaxima, preuBase);
    }

    // Seient aleatori

    // Cobra recàrrec fix per cada maleta

    @Override
    public String toString() {
        return super.toString() + " | [Low Cost: Maleta +" + PREU_MALETA +"€]";
    }

    @Override
    public double calcularPreuVol(int maletes) {
        return getPreuBase() + PREU_MALETA * maletes;
    }

    // Para mostrar el precio añadido de maletas en el ticket o mensaje de reserva
    public double calcularExtraMaletes(int maletes) {
        return PREU_MALETA * maletes;
    }
}
