package classesObjectes.E3Herencia;

import classesObjectes.E3Herencia.Exercicis.*;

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
        System.out.println("#3");
        Dispositivo.mostrarNormativa();

        // Ex4
        Dispositivo[] miCasa = new Dispositivo[3];

        miCasa[0] = new BombillaInteligente();
        miCasa[1] = new Televisor();
        miCasa[2] = new AltavozInteligente();

        System.out.println("#4");
        for (Dispositivo d : miCasa) {
            d.encender();
        }
        /*
        Deixa executar el mètode ja que aquest prové de l'interfície Dispositivo,
        la qual és el tipus assignat a l'array. El compilador s'encarrega de prioritzar
        el mètode que tenguin implementat les classes a les quals realment pertany cada
        objecte. Resumidament: que l'array sigui de tipus Dispositivo habilita l'ús del
        mètode encender(), i per una altra part s'utilitza l'implementació de cada subclasse,
        */

        // miCasa[1].conectarWifi();
        /*
        En aquest cas, com el mètode conectarWifi() prové de Conectable i no de
        Dispositivo, el compilador no el detecta, i per tant no es pot executar
        */

        // Ex5
        Dispositivo giny = new Dispositivo() {
            @Override
            public void encender() {
                System.out.println("Bip boop! Fent sorolls estranys");
            }

            @Override
            public void apagar() {
                System.out.println("Fffff... apagat");
            }
        };

        System.out.println("#5");
        giny.encender();
        giny.apagar();
    }
}
