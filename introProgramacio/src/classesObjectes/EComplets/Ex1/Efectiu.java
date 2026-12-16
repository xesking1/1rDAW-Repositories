package classesObjectes.ExComplets.Ex1;

public abstract class Efectiu {
    int codiEmpleat;
    String nom;
    String baseOperativa;

    public Efectiu(int codiEmpleat, String nom, String baseOperativa) {
        this.codiEmpleat = codiEmpleat;
        this.nom = nom;
        this.baseOperativa = baseOperativa;
    }

    public abstract void respondreAvis();
}
