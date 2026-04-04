package classesObjectes.ExInstitut.infraestructura;

import classesObjectes.ExInstitut.Institut;

public class Edifici {
    Institut institut;
    String nom;
    double perimetre;

    public Edifici(Institut institut, String nom, double perimetre) {
        this.institut = institut;
        this.nom = nom;
        this.perimetre = perimetre;
    }

    public Institut getInstitut() {
        return institut;
    }

    public void setInstitut(Institut institut) {
        this.institut = institut;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPerimetre() {
        return perimetre;
    }

    public void setPerimetre(double perimetre) {
        this.perimetre = perimetre;
    }
}
