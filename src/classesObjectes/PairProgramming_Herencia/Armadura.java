package classesObjectes.PairProgramming_Herencia;

public class Armadura {
    private String nom;
    private int resistencia;

    Armadura (String nom, int resistencia) {
        this.nom = nom;
        this.resistencia = resistencia;
    }

    public void setNomArmadura(String nom) {
        this.nom = nom;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public String getNomArmadura() {
        return nom;
    }

    public int getResistencia() {
        return resistencia;
    }
}
