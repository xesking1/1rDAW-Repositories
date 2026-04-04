package classesObjectes.ExInstitut;

import java.time.LocalDate;

public abstract class Treballador extends Persona {
    protected float salari;
    protected int salariPerHora;
    protected int horesSetmanals;

    public Treballador(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals) {
        super(nom, dni, dataNaixement, institut);
        this.salari = calcularSalari();
        this.salariPerHora = salariPerHora;
        this.horesSetmanals = horesSetmanals;
    }

    public float calcularSalari() {
        return salariPerHora * (horesSetmanals * 4);
    }

    public float getSalari() {
        return salari;
    }

    public void setSalari(float salari) {
        this.salari = calcularSalari();
    }

    public int getSalariPerHora() {
        return salariPerHora;
    }

    public void setSalariPerHora(int salariPerHora) {
        this.salariPerHora = salariPerHora;
    }

    public int getHoresSetmanals() {
        return horesSetmanals;
    }

    public void setHoresSetmanals(int horesSetmanals) {
        this.horesSetmanals = horesSetmanals;
    }
}
