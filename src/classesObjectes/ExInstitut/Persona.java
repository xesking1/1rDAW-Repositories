package classesObjectes.ExInstitut;

import java.time.LocalDate;

public abstract class Persona {
    protected String nom;
    protected String dni;
    protected LocalDate dataNaixement;
    protected Institut institut;

    public Persona(String nom, String dni, LocalDate dataNaixement, Institut institut) {
        this.nom = nom;
        this.dni = dni;
        this.dataNaixement = dataNaixement;
        this.institut = institut;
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
