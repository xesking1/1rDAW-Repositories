package classesObjectes.PairProgramming_Herencia;

public class Arma {
    private String nom;
    private int danyBase;
    private TipusDany tipus;

    Arma (String nom, int danyBase, TipusDany tipus) {
        this.nom = nom;
        this.danyBase = danyBase;
        this.tipus = tipus;
    }

    public void setNomArma(String nom) {
        this.nom = nom;
    }

    public void setDanyBase(int danyBase) {
        this.danyBase = danyBase;
    }

    public void setTipus(TipusDany tipus) {
        this.tipus = tipus;
    }

    public String getNomArma() {
        return nom;
    }

    public int getDanyBase() {
        return danyBase;
    }

    public TipusDany getTipus() {
        return tipus;
    }


}
