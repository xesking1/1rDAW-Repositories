package classesObjectes.E4Herencia;

import classesObjectes.E4Herencia.Ex1.RegistreTemperatures;
import classesObjectes.E4Herencia.Ex2.Videojoc;
import classesObjectes.E4Herencia.Ex3.ComparaPreus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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

        System.out.println("#2");
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }
        System.out.println("-----------------");
        Collections.sort(videojocs);
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }

        // Ex3
        System.out.println("#3");
        Collections.sort(videojocs);
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }

        Comparator<Videojoc> cv = new Comparator<Videojoc>() {
            @Override
            public int compare(Videojoc o1, Videojoc o2) {
                return (int)o2.getPreu() - (int)o1.getPreu();
            }
        };
        System.out.println("-----------");
        Collections.sort(videojocs, cv.reversed());
        for (Videojoc v : videojocs) {
            System.out.println(v);
        }
    }
}
