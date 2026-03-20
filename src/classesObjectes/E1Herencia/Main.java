package classesObjectes.E1Herencia;

import classesObjectes.E1Herencia.Ex1_2_3.Dispositiu;
import classesObjectes.E1Herencia.Ex1_2_3.Portatil;
import classesObjectes.E1Herencia.Ex1_2_3.Telefon;
import classesObjectes.E1Herencia.Ex4.CotxeEsportiu;
import classesObjectes.E1Herencia.Ex4.Vehicle;
import classesObjectes.E1Herencia.Ex5.DesenvolupadorFullStack;

public class Main {
    public static void main(String[] args) {
        // Ex3 - Selecció dinàmica de mètodes / Polimorfisme
        Dispositiu d1 = new Dispositiu("Ninja", 2);
        Dispositiu d2 = new Telefon("Apple", 23000, "iOS");
        Dispositiu d3 = new Portatil("HP", 990, 16);

        System.out.println("#3");
        d1.mostrarDetalls();
        d2.mostrarDetalls();
        d3.mostrarDetalls();
        System.out.println();

        /*
        Aquesta execució només és possible degut a que Dispositiu té el mateix mètode
        que els fills. Si no, encara que s'hagi assignat un objecte de les subclasses
        a un Dispositiu, no deixaria executar la funció encara que sí existeixi a les
        subclasses. Una vegada entès això, cal saber que Java també fa un procés extra,
        i és que si la subclasse té la seva versió del mètode, encara que sigui un
        Dispositiu, a la memòria l'objecte real és un Telefon o Portatil i, per tant,
        usa la versió dels mètodes d'aquestes classes.
        */


        // Ex4 - La trampa de l'Ocultació d'Atributs vs. Sobreescriptura
        System.out.println("#4");
        Vehicle elMeuCotxe = new CotxeEsportiu();
        System.out.println(elMeuCotxe.velocitatMaxima);
        elMeuCotxe.imprimirVelocitat();
        System.out.println();


        // Ex5 - Jerarquia de múltiples nivells i acumulació amb super
        DesenvolupadorFullStack dfs1 = new DesenvolupadorFullStack("Joan", 20000, "Java", "No se");
        System.out.println("#5");
        dfs1.mostrarDades();
        System.out.println();
        /*
        S'executen totes les línies de les 3 classes:
        - Les 2 de TreballadorIT
        - El llenguatge de Programador
        - El framework de DesenvolupadorFullstack
        */


        // Ex6 - Entenent el modificador protected entre paquets

    }
}
