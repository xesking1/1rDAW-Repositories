package classesObjectes.ExComplets.Ex6;

abstract class Animal extends EnsMonitoritzat implements EspecieProtegida {
    protected double pes;
    protected String dieta;

    public Animal(String id, double x, double y, int edat, double pes, String dieta) {
        super(id, x, y, edat);
        this.pes = pes;
        this.dieta = dieta;
    }

    @Override
    public void enviarAlertaConservador() {
        System.out.println("ALERTA: L'animal protegit " + idXip + " s'apropa al límit.");
    }
}
