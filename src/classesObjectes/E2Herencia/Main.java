package classesObjectes.E2Herencia;

import classesObjectes.E1Herencia.Ex5.TreballadorIT;
import classesObjectes.E2Herencia.Ex1.Llibre;
import classesObjectes.E2Herencia.Ex2.EmpleatFix;
import classesObjectes.E2Herencia.Ex2.EmpleatPerHores;
import classesObjectes.E2Herencia.Ex2.Treballador;
import classesObjectes.E2Herencia.Ex3.DataAmbHora;
import classesObjectes.E2Herencia.Ex4.Administrador;
import classesObjectes.E2Herencia.Ex4.Usuari;
import classesObjectes.E2Herencia.Ex5.Combustible;
import classesObjectes.E2Herencia.Ex5.Cotxe;
import classesObjectes.E2Herencia.Ex5.Moto;
import classesObjectes.E2Herencia.Ex5.VehicleMotor;
import classesObjectes.E2Herencia.Ex6.ComptePremium;

public class Main {
    public static void main(String[] args) {
        // Ex1 - Sobreescriptura de toString() i equals()
        Llibre llibre1 = new Llibre("12313", "Pep", "El Autor");
        Llibre llibre2 = new Llibre("12313", "Antoni", "Ell Mateix");
        Llibre llibre3 = new Llibre("12515", "Llibre", "Autor...");

        System.out.println("#1");
        System.out.println(
                llibre1 + "\n" +
                llibre2 + "\n" +
                llibre3
        );

        System.out.println(llibre1 == llibre2);
        System.out.println(llibre1.equals(llibre2));
        /*
        El primer dona false ja que compara les direccions dels objectes, i com
        es tracta d'objectes diferents, s'obté aquest resultat.
        En el cas del segon, utilitza el mètode sobreescrit a la classe Llibre,
        que simplement compara els isbn de cada un dels objectes, i com són iguals,
        indica que són "iguals" o el mateix llibre baix els criteris del mètode actualitzat.
        */

        // Ex2 - Classes Abstractes i Polimorfisme
        // Treballador t1 = new Treballador();
        // 'Treballador' is abstract; cannot be instantiated

        EmpleatFix eFix = new EmpleatFix("Pep", 1600);
        EmpleatPerHores eHores = new EmpleatPerHores("Joan", 15, 100);
        Treballador[] arrayTreballadors = {eFix, eHores};

        System.out.println("\n#2");
        for (Treballador t : arrayTreballadors) {
            t.mostrarNom();
            System.out.println(t.calcularSou() + " €");
        }

        // Ex3 - Aprofitament de codi pare
        DataAmbHora dah = new DataAmbHora(30, 12, 23);
        dah.avancarHora();
        System.out.println("\n#3");
        System.out.println(dah.toString());

        // Ex4 - Comparacions estrictes amb equals() i getClass()
        Usuari usuari = new Usuari("usuari", "admin@escola.cat");
        Administrador administrador = new Administrador("administrador", "admin@escola.cat", 7);

        System.out.println("\n#4");
        System.out.println(usuari.equals(administrador));
        /*
        En aquest cas no hagués canviat el resultat, ja que equals comprova comparant
        l'username i només coincideixen en el correu. Encara que tenguessin el mateix nom,
        tampoc suposaria cap canvi en el resultat a no ser que comparessim un d'aquests
        objectes un altre que no provingués de la classe Usuari, que tampoc és el cas.
        */

        // Ex5 - Classes Abstractes, Polimorfisme i Enumerats
        VehicleMotor[] vehicles = new VehicleMotor[4];

        vehicles[0] = new Cotxe("31491EFA", Combustible.DIESEL);
        vehicles[1] = new Cotxe("31231NEJ", Combustible.HIBRID);
        vehicles[2] = new Moto("131341EFE", Combustible.ELECTRIC);
        vehicles[3] = new Moto("13783LOL", Combustible.GASOLINA);

        System.out.println("\n#5");
        for (VehicleMotor v : vehicles) {
            System.out.println(v.getMatricula());
            System.out.println(v.calcularImpost() + " €");
        }

        // Ex6 - Atributs protected i suport de la superclasse
        ComptePremium comptePremium = new ComptePremium(100);

        System.out.println("\n#6");
        comptePremium.retirarDiners(50);
        comptePremium.retirarDiners(300);
        comptePremium.retirarDiners(1000);

        System.out.println(comptePremium.getSaldo());
    }
}
