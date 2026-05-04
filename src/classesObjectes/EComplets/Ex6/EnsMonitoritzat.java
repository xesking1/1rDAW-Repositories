package classesObjectes.ExComplets.Ex6;

abstract class EnsMonitoritzat {
    protected String idXip;
    protected double coordX;
    protected double coordY;
    protected int temps;

    public EnsMonitoritzat(String id, double x, double y, int temps) {
        this.idXip = id;
        this.coordX = x;
        this.coordY = y;
        this.temps = temps;
    }

    public abstract void emetreSenyal();
}
