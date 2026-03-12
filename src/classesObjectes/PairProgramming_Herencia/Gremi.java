package classesObjectes.PairProgramming_Herencia;

import classesObjectes.PairProgramming_Herencia.Personatges.Arquer;
import classesObjectes.PairProgramming_Herencia.Personatges.Guerrer;
import classesObjectes.PairProgramming_Herencia.Personatges.Mag;

public class Gremi {
    Guerrer guerrer;
    Mag mag;
    Arquer arquer;

    public Gremi(Guerrer guerrer, Mag mag, Arquer arquer) {
        this.guerrer = guerrer;
        this.mag = mag;
        this.arquer = arquer;
    }

    public Guerrer getGuerrer() {
        return guerrer;
    }

    public void setGuerrer(Guerrer guerrer) {
        this.guerrer = guerrer;
    }

    public Mag getMag() {
        return mag;
    }

    public void setMag(Mag mag) {
        this.mag = mag;
    }

    public Arquer getArquer() {
        return arquer;
    }

    public void setArquer(Arquer arquer) {
        this.arquer = arquer;
    }
}
