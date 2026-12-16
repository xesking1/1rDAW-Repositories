package practicaPOO.vols;

import java.time.LocalDate;

public class VolRegular extends Vol {
    private boolean[] seients; // Array de places

    public VolRegular(String origen, String desti, LocalDate data, int capacitat, float preuBase) {
        super(origen, desti, data, capacitat, preuBase);
        this.seients = new boolean[capacitat]; // Tots neixen a false (lliures)
    }

    public boolean seientLliure(int num) {
        return !seients[num - 1];
    }

    public void ocuparSeient(int num) {
        this.seients[num - 1] = true;
    }

    public void alliberarSeient(int num) {
        this.seients[num - 1] = false;
    }

    @Override
    public String toString() {
        return super.toString() + " | [Regular: Maleta inclosa]";
    }

    @Override
    public double calcularPreuVol(int maletes) {
        return getPreuBase();
    }
}