package classesObjectes.ExComplets.Ex6;

class DronVigilancia extends DispositiuTecnologic implements Volador, Recarregable {
    private double altitud;

    public DronVigilancia(String id, double x, double y, int tempsOp, String firmware) {
        super(id, x, y, tempsOp, firmware);
    }

    @Override
    public void emetreSenyal() {
        System.out.println("Pols electromagnètic: [PING]");
    }

    @Override
    public void ajustarAltitud(double altitud) {
        this.altitud = altitud;
    }

    @Override
    public double getAltitud() {
        return this.altitud;
    }

    @Override
    public void alimentar() {
        System.out.println("Dron connectat a la base de càrrega elèctrica.");
    }
}
