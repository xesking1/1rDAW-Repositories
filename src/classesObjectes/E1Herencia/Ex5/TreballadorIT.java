package classesObjectes.E1Herencia.Ex5;

public class TreballadorIT {
    String nom;
    double salari;

    public TreballadorIT(String nom, double salari) {
        this.nom = nom;
        this.salari = salari;
    }

    public void mostrarDades() {
        System.out.println(
                "Nom: " + this.nom +
                "\nSalari: " + this.salari
        );
    }
}
