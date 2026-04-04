package classesObjectes.ExInstitut.alumnat.estructura;

import classesObjectes.ExInstitut.FamiliaProfessional;
import classesObjectes.ExInstitut.infraestructura.Aula;
import classesObjectes.ExInstitut.professorat.Tutor;

public class Grup extends Curs {
    int codi;
    Tutor tutor;
    Aula aulaAssignada;

    public Grup(FamiliaProfessional familiaProfessional, String prefixCodi, int any, int codi, Tutor tutor, Aula aulaAssignada) {
        super(familiaProfessional, prefixCodi, any);
        this.codi = codi;
        this.tutor = tutor;
        this.aulaAssignada = aulaAssignada;
    }

    public int getCodi() {
        return codi;
    }

    public void setCodi(int codi) {
        this.codi = codi;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public Aula getAulaAssignada() {
        return aulaAssignada;
    }

    public void setAulaAssignada(Aula aulaAssignada) {
        this.aulaAssignada = aulaAssignada;
    }
}
