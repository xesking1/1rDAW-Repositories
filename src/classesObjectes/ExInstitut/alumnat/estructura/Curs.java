package classesObjectes.ExInstitut.alumnat.estructura;

import classesObjectes.ExInstitut.FamiliaProfessional;

public class Curs {
    FamiliaProfessional familiaProfessional;
    String prefixCodi;
    int any;

    public Curs(FamiliaProfessional familiaProfessional, String prefixCodi, int any) {
        this.familiaProfessional = familiaProfessional;
        this.prefixCodi = prefixCodi;
        this.any = any;
    }

    public FamiliaProfessional getFamiliaProfessional() {
        return familiaProfessional;
    }

    public void setFamiliaProfessional(FamiliaProfessional familiaProfessional) {
        this.familiaProfessional = familiaProfessional;
    }

    public String getPrefixCodi() {
        return prefixCodi;
    }

    public void setPrefixCodi(String prefixCodi) {
        this.prefixCodi = prefixCodi;
    }

    public int getAny() {
        return any;
    }

    public void setAny(int any) {
        this.any = any;
    }
}
