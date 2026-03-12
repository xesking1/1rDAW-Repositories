package classesObjectes.PairProgramming_Herencia.Personatges;

import classesObjectes.PairProgramming_Herencia.Arma;
import classesObjectes.PairProgramming_Herencia.Armadura;

public class Mag extends Personatge{
    private int mana;

    public Mag(String nom, int mana) {
        super(nom);
        this.mana = mana;
    }
}