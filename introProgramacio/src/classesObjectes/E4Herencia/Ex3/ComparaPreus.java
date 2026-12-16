package classesObjectes.E4Herencia.Ex3;

import classesObjectes.E4Herencia.Ex2.Videojoc;

import java.util.Comparator;

public class ComparaPreus implements Comparator {
    @Override
    public int compare(Object o1, Object o2) {
        Videojoc v1 = (Videojoc) o1;
        Videojoc v2 = (Videojoc) o2;
        return (int)v2.getPreu() - (int)v1.getPreu();
    }
}