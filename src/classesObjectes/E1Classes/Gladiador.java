package classesObjectes.E1Classes;

public class Gladiador {
    String nom;
    int vida;

    Gladiador(String nom, int vida) {
        this.nom = nom;
        this.vida = vida;
    }

    void rebreAtac(int dany) {
        this.vida -= dany;
    }

    boolean estaViu() {
        return this.vida > 0;
    }
}
