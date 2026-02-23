package classesObjectes.PairProgramming;

public class Guerrer {
    private int id;
    private String nom;
    private int vida;

    private int energia;

    private Arma armaEquipada;
    private Armadura armaduraEquipada;

    private static int comptadorPersonatges = 1;

    Guerrer (String nom, int energia) {
        this.id = comptadorPersonatges;
        comptadorPersonatges++;
        this.nom = nom;
        this.vida = 100;
        this.energia = energia;
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public void equiparArmadura(Armadura armadura) {
        this.armaduraEquipada = armadura;
    }
}
