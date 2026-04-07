package classesObjectes.E4Herencia.Ex4;

public class Empleat {
    String dni;
    String nom;
    int salari;

    public Empleat(String dni, String nom, int salari) {
        this.dni = dni;
        this.nom = nom;
        this.salari = salari;
    }

    @Override
    public String toString() {
        return "DNI:" + dni + " | " + "Nom: " + nom + " | " + "Salari: " + salari + "€";
    }

    public String getDni() {
        return dni;
    }

    public String getNom() {
        return nom;
    }

    public int getSalari() {
        return salari;
    }
}
