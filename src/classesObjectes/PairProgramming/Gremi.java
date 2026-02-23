package classesObjectes.PairProgramming;

public class Gremi {
    private Guerrer[] guerrers = new Guerrer[3];
    private Mag[] mags = new Mag[3];
    private Arquer[] arquers = new Arquer[3];

    private static int integrantsEquip = 0;

    public void afegirGuerrer(Guerrer g) {
        if (integrantsEquip < 3) {
            guerrers[integrantsEquip] = g;
            integrantsEquip++;
        }
    }

    public void afegirMag(Mag m) {
        if (integrantsEquip < 3) {
            mags[integrantsEquip] = m;
            integrantsEquip++;
        }
    }

    public void afegirArquer(Arquer a) {
        if (integrantsEquip < 3) {
            arquers[integrantsEquip] = a;
            integrantsEquip++;
        }
    }
}
