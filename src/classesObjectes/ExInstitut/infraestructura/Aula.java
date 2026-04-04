package classesObjectes.ExInstitut.infraestructura;

import classesObjectes.ExInstitut.alumnat.estructura.Grup;

public class Aula {
    Edifici edifici;
    Grup grupAssignat;

    public Aula(Edifici edifici, Grup grupAssignat) {
        this.edifici = edifici;
        this.grupAssignat = grupAssignat;
    }

    public Edifici getEdifici() {
        return edifici;
    }

    public void setEdifici(Edifici edifici) {
        this.edifici = edifici;
    }

    public Grup getGrupAssignat() {
        return grupAssignat;
    }

    public void setGrupAssignat(Grup grupAssignat) {
        this.grupAssignat = grupAssignat;
    }
}
