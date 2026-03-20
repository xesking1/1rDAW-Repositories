package classesObjectes.E2Herencia.Ex2;

public class EmpleatPerHores extends Treballador {
    protected double preuHora;
    protected double horesTreballades;

    public EmpleatPerHores(String nom, double preuHora, double horesTreballades) {
        super(nom);
        this.preuHora = preuHora;
        this.horesTreballades = horesTreballades;
    }

    public double calcularSou() {
        return preuHora * horesTreballades;
    }
}
