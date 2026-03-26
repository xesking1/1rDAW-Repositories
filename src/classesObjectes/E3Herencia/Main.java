package classesObjectes.E3Herencia;

import classesObjectes.E3Herencia.Ex1_2.BombillaInteligente;
import classesObjectes.E3Herencia.Ex1_2.Televisor;

public class Main {
    public static void main(String[] args) {
        // Ex1
        BombillaInteligente bombilla = new BombillaInteligente();
        Televisor televisor = new Televisor();

        System.out.println("#1");
        bombilla.encender();
        bombilla.apagar();

        televisor.encender();
        televisor.apagar();

        // Ex2
        System.out.println("#2");
        televisor.reiniciar();
        System.out.println(televisor.VOLTAJE_ESTANDAR);

        // Ex3

    }


}
