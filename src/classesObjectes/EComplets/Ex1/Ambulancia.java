package classesObjectes.ExComplets.Ex1;

public class Ambulancia extends Efectiu {

    public Ambulancia(int codiEmpleat, String nom, String baseOperativa) {
        super(codiEmpleat, nom, baseOperativa);
    }

    @Override
    public void respondreAvis() {
        System.out.println("");
    }
}
