package classesObjectes.ExComplets.Ex6;

abstract class DispositiuTecnologic extends EnsMonitoritzat {
    protected String firmware;

    public DispositiuTecnologic(String id, double x, double y, int tempsOp, String firmware) {
        super(id, x, y, tempsOp);
        this.firmware = firmware;
    }
}
