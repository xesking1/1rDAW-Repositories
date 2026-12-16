package classesObjectes.E2Herencia.Ex5;

public class Cotxe extends VehicleMotor {
    public Cotxe(String matricula, Combustible motor) {
        super(matricula, motor);
    }

    @Override
    public double calcularImpost() {
        switch (motor) {
            case ELECTRIC -> {
                return 0;
            }
            case HIBRID -> {
                return 45.50;
            }
            default -> {
                return 120;
            }
        }
    }
}
