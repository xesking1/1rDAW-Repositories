package classesObjectes.E2Herencia.Ex2;

public abstract class Treballador {
    protected String nom;

    public Treballador(String nom) {
        this.nom = nom;
    }

    public void mostrarNom() {
        System.out.println("Nom: " + nom);
    }

    public abstract double calcularSou();
}
