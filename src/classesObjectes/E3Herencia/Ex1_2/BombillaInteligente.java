package classesObjectes.E3Herencia.Ex1_2;

public class BombillaInteligente implements Dispositivo {
    @Override
    public void encender() {
        System.out.println("La bombeta fa llum blanca");
    }

    @Override
    public void apagar() {
        System.out.println("Bombeta apagada");
    }
}
