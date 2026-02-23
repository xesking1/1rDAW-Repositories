package classesObjectes.PairProgramming;

public class Mag {
    private int id;
    private String nom;
    private int vida;

    private int mana;

    private Arma armaEquipada;
    private Armadura armaduraEquipada;

    private static int comptadorPersonatges = 1;

    Mag (String nom, int mana) {
        this.id = comptadorPersonatges;
        comptadorPersonatges++;
        this.nom = nom;
        this.vida = 100;
        this.mana = mana;
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public void equiparArmadura(Armadura armadura) {
        this.armaduraEquipada = armadura;
    }
}
