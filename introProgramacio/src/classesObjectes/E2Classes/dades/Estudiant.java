package classesObjectes.E2Classes.dades;

public class Estudiant {
    String nom;
    double notaMitjana;

    public Estudiant(String nom, double notaMitjana) {
        this.nom = nom;
        this.notaMitjana = notaMitjana;
    }

    public boolean aprova() {
        if (this.notaMitjana >= 5) {
            return true;
        } else {
            return false;
        }
    }
}
