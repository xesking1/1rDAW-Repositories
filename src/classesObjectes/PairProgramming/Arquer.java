package classesObjectes.PairProgramming;

public class Arquer {
    private int id;
    private String nom;
    private int vida;

    private int fletxes;

    private Arma armaEquipada;
    private Armadura armaduraEquipada;

    private static int comptadorPersonatges = 1;

    Arquer(String nom, int fletxes) {
        this.id = comptadorPersonatges;
        comptadorPersonatges++;
        this.nom = nom;
        this.vida = 100;
        this.fletxes = fletxes;
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public void equiparArmadura(Armadura armadura) {
        this.armaduraEquipada = armadura;
    }
}
