package classesObjectes.E1Herencia.Ex4;

public class CotxeEsportiu extends Vehicle {
    int velocitatMaxima = 250;

    @Override
    public void imprimirVelocitat() {
        System.out.println(
                "La velocitat del cotxe esportiu és: " + velocitatMaxima
        );
    }
}
