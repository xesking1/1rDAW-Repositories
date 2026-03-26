package classesObjectes.E3Herencia.Ex1_2;

public interface Dispositivo {
    int VOLTAJE_ESTANDAR = 220;

    void encender();
    void apagar();

    default void reiniciar() {
        System.out.println("Reiniciant el dispositiu... Si us plau, esperi");
    }
}
