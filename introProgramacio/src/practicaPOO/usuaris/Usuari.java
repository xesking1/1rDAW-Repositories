package practicaPOO.usuaris;

import java.time.LocalDate;

public class Usuari {
    String dni;
    String nom;
    LocalDate dataNaixement;
    String domicili;

    public Usuari(String dni, String nom, LocalDate dataNaixement, String domocili) {
        this.dni = dni;
        this.nom = nom;
        this.dataNaixement = dataNaixement;
        this.domicili = domocili;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDataNaixement() {
        return dataNaixement;
    }

    public void setDataNaixement(LocalDate dataNaixement) {
        this.dataNaixement = dataNaixement;
    }

    public String getDomicili() {
        return domicili;
    }

    public void setDomicili(String domicili) {
        this.domicili = domicili;
    }
}
