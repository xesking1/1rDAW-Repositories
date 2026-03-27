package classesObjectes.E3Herencia.Exercicis;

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
