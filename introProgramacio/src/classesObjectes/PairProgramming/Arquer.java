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
        this.id = comptadorPersonatges++;
        this.nom = nom;
        this.vida = 100;
        this.fletxes = fletxes;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getVida() { return vida; }
    public int getFletxes() { return fletxes; }
    public Arma getArmaEquipada() { return armaEquipada; }
    public Armadura getArmaduraEquipada() { return armaduraEquipada; }

    public void setVida(int vida) { this.vida = Math.max(0, vida); }
    public void setFletxes(int fletxes) { this.fletxes = fletxes; }

    public void equiparArma(Arma arma) { this.armaEquipada = arma; }
    public void equiparArmadura(Armadura armadura) { this.armaduraEquipada = armadura; }
    public void equiparPersonatge(Arma arma, Armadura armadura) {
        this.armaEquipada = arma;
        this.armaduraEquipada = armadura;
    }

    public void atacar(Guerrer objectiu) {
        if (this.armaEquipada == null) return;
        int dany = (this.armaEquipada.getDanyBase() + (int)(Math.random() * 40 + 1)) -
                (objectiu.getArmaduraEquipada() != null ? objectiu.getArmaduraEquipada().getResistencia() : 0);
        dany = Math.max(0, dany);
        objectiu.setVida(objectiu.getVida() - dany);
        System.out.println("L'arquer " + this.nom + " ataca al guerrer " + objectiu.getNom() + " amb " + this.armaEquipada.getNomArma() + ". " + objectiu.getNom() + " rep " + dany + " de dany i li queden " + objectiu.getVida() + " HP!");
    }

    public void atacar(Mag objectiu) {
        if (this.armaEquipada == null) return;
        int dany = (this.armaEquipada.getDanyBase() + (int)(Math.random() * 40 + 1)) -
                (objectiu.getArmaduraEquipada() != null ? objectiu.getArmaduraEquipada().getResistencia() : 0);
        dany = Math.max(0, dany);
        objectiu.setVida(objectiu.getVida() - dany);
        System.out.println("L'arquer " + this.nom + " ataca al mag " + objectiu.getNom() + " amb " + this.armaEquipada.getNomArma() + ". " + objectiu.getNom() + " rep " + dany + " de dany i li queden " + objectiu.getVida() + " HP!");
    }

    public void atacar(Arquer objectiu) {
        if (this.armaEquipada == null) return;
        int dany = (this.armaEquipada.getDanyBase() + (int)(Math.random() * 40 + 1)) -
                (objectiu.getArmaduraEquipada() != null ? objectiu.getArmaduraEquipada().getResistencia() : 0);
        dany = Math.max(0, dany);
        objectiu.setVida(objectiu.getVida() - dany);
        System.out.println("L'arquer " + this.nom + " ataca al arquer " + objectiu.getNom() + " amb " + this.armaEquipada.getNomArma() + ". " + objectiu.getNom() + " rep " + dany + " de dany i li queden " + objectiu.getVida() + " HP!");
    }
}