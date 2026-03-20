package classesObjectes.E2Herencia.Ex2;

public class EmpleatFix extends Treballador{
    protected double souBase;

    public EmpleatFix(String nom, double souBase) {
        super(nom);
        this.souBase = souBase;
    }

    public double calcularSou() {
        return souBase;
    }
}
