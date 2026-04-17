package classesObjectes.ExComplets.Ex2;

public abstract class Instalacio {
    protected String nom;
    protected String gps;
    protected double costManteniment;

    public Instalacio(String nom, String gps, double cost) {
        this.nom = nom;
        this.gps = gps;
        this.costManteniment = cost;
    }

    public abstract void realitzarManteniment();
}
