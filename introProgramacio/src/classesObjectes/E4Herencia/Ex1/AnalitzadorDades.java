package classesObjectes.E4Herencia.Ex1;

public interface AnalitzadorDades {
    double minim();
    double maxim();
    double mitjana();

    default void imprimirResum() {
        System.out.println(
                "Mínim: " + minim() + " ºC\n" +
                "Màxim: " + maxim() + " ºC\n" +
                "Mitjana: " + mitjana() + " ºC"
        );
    }
}
