package classesObjectes.PairProgramming_Herencia.Personatges;

import classesObjectes.PairProgramming_Herencia.Arma;
import classesObjectes.PairProgramming_Herencia.Armadura;

public abstract class Personatge {
    protected int id;
    protected String nom;
    protected int vida;
    protected Arma armaEquipada;
    protected Armadura armaduraEquipada;
    protected static int comptadorPersonatges = 1;

    public Personatge(String nom) {
        this.id = comptadorPersonatges++;
        this.nom = nom;
        this.vida = 100;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getVida() { return vida; }
    public Arma getArmaEquipada() { return armaEquipada; }
    public Armadura getArmaduraEquipada() { return armaduraEquipada; }

    public void setVida(int vida) { this.vida = Math.max(0, vida); }

    public void equiparArma(Arma arma) { this.armaEquipada = arma; }
    public void equiparArmadura(Armadura armadura) { this.armaduraEquipada = armadura; }
    public void equiparPersonatge(Arma arma, Armadura armadura) {
        this.armaEquipada = arma;
        this.armaduraEquipada = armadura;
    }

    public void atacar(Personatge objectiu) {
        if (this.armaEquipada == null) return;
        int dany = (this.armaEquipada.getDanyBase() + (int)(Math.random() * 40 + 1)) -
                (objectiu.getArmaduraEquipada() != null ? objectiu.getArmaduraEquipada().getResistencia() : 0);
        dany = Math.max(0, dany);
        objectiu.setVida(objectiu.getVida() - dany);
        System.out.println("L'arquer " + this.nom + " ataca al guerrer " + objectiu.getNom() + " amb " + this.armaEquipada.getNomArma() + ". " + objectiu.getNom() + " rep " + dany + " de dany i li queden " + objectiu.getVida() + " HP!");
    }
}
