package classesObjectes.ExInstitut.organitzacio;

import classesObjectes.ExInstitut.FamiliaProfessional;

public class Departament {
    FamiliaProfessional nom;
    CapDepartament cap;

    public Departament(FamiliaProfessional nom, CapDepartament cap) {
        this.nom = nom;
        this.cap = cap;
    }

    public FamiliaProfessional getNom() {
        return nom;
    }

    public void setNom(FamiliaProfessional nom) {
        this.nom = nom;
    }

    public CapDepartament getCap() {
        return cap;
    }

    public void setCap(CapDepartament cap) {
        this.cap = cap;
    }
}
