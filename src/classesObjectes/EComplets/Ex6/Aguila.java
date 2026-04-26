package classesObjectes.ExComplets.Ex6;

class Aguila extends Animal implements Volador {
    private double altitud;

    public Aguila(String id, double x, double y, int edat, double pes) {
        super(id, x, y, edat, pes, "Carnívor");
    }

    @Override
    public void emetreSenyal() {
        System.out.println("Xiscle: SKREEE");
    }

    @Override
    public void ajustarAltitud(double altitud) {
        this.altitud = altitud;
    }

    @Override
    public double getAltitud() {
        return this.altitud;
    }
}
