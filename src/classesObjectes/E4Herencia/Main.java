package classesObjectes.E4Herencia;

import classesObjectes.E4Herencia.Ex1.RegistreTemperatures;
import classesObjectes.E4Herencia.Ex2.Videojoc;
import classesObjectes.E4Herencia.Ex3.ComparaPreus;
import classesObjectes.E4Herencia.Ex4.Empleat;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Ex1
        RegistreTemperatures t = new RegistreTemperatures();

        System.out.println("#1");
        t.imprimirResum();

        // Ex2
        List<Videojoc> videojocs = new ArrayList<>();

        videojocs.add(new Videojoc(1,"Zelda",60));
        videojocs.add(new Videojoc(2,"Ark",40));
        videojocs.add(new Videojoc(3,"Minecraft",25));
        videojocs.add(new Videojoc(4,"Valorant",0));
        videojocs.add(new Videojoc(5,"God of War",70));

        System.out.println();
        System.out.println("#2");
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }
        Collections.sort(videojocs);
        for (Videojoc v : videojocs) {
            System.out.println(v);
            System.out.println("-----------------");
        }

        // Ex3
        System.out.println();
        System.out.println("#3");
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }

        Collections.sort(videojocs, new ComparaPreus());
        for (Videojoc v : videojocs) {
            System.out.println(v);
            System.out.println("-----------");
        }

        Collections.sort(videojocs, new ComparaPreus().reversed());
        System.out.println("-----------");
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }

        // Ex4
        Empleat[] empleats = new Empleat[5];
        empleats[0] = new Empleat("12345678A", "Ana García", 2500);
        empleats[1] = new Empleat("87654321B", "Joan Mesquida", 1800);
        empleats[2] = new Empleat("11223344C", "Marta Rovira", 3200);
        empleats[3] = new Empleat("55667788D", "Pere Soler", 2100);
        empleats[4] = new Empleat("99001122E", "Lucía Torres", 2950);

        Arrays.sort(empleats, new Comparator<Empleat>() {
            @Override
            public int compare(Empleat e1, Empleat e2) {
                return e1.getSalari() - e2.getSalari();
            }
        });
        System.out.println();
        System.out.println("#4");
        for (Empleat e : empleats) {
            System.out.println(e.toString());
            System.out.println("-----------");
        }

        /*
        int index = Arrays.binarySearch(empleats, empleatCercat, comparador);
        */
        int index = Arrays.binarySearch(empleats, new Empleat("", "", 2500), new Comparator<Empleat>() {
            @Override
            public int compare(Empleat e1, Empleat e2) {
                return e1.getSalari() - e2.getSalari();
            }
        });

        System.out.println("L'empleat amb un salari de 2500€ està a l'índex: " + index);
    }
}
