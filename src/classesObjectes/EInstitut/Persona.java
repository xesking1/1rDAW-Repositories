package classesObjectes.EInstitut;

import java.time.LocalDate;

public abstract class Persona {
    String nom;
    String dni;
    LocalDate dataNaixement;

    public Persona(String nom, String dni, LocalDate dataNaixement) {
        this.nom = nom;
        this.dni = dni;
        this.dataNaixement = dataNaixement;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public LocalDate getDataNaixement() {
        return dataNaixement;
    }

    public void setDataNaixement(LocalDate dataNaixement) {
        this.dataNaixement = dataNaixement;
    }
}
