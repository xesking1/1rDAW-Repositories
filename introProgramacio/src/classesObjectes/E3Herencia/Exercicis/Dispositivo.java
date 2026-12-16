package classesObjectes.E3Herencia.Exercicis;

public interface Dispositivo {
    int VOLTAJE_ESTANDAR = 220;

    void encender();
    void apagar();

    default void reiniciar() {
        System.out.println("Reiniciant el dispositiu... Si us plau, esperi");
    }

    static void mostrarNormativa() {
        System.out.println("Tots els dispositius han de complir la normativa CE");
    }
}
