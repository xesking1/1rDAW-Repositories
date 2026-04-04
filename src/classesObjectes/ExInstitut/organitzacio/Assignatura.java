package classesObjectes.ExInstitut.organitzacio;

import classesObjectes.ExInstitut.alumnat.estructura.Curs;

public class Assignatura {
    Curs curs;
    String nom;

    public Assignatura(Curs curs, String nom) {
        this.curs = curs;
        this.nom = nom;
    }

    public Curs getCurs() {
        return curs;
    }

    public void setCurs(Curs curs) {
        this.curs = curs;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
