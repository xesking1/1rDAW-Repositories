package classesObjectes.E2Herencia.Ex5;

public class Moto extends VehicleMotor {
    public Moto(String matricula, Combustible motor) {
        super(matricula, motor);
    }

    @Override
    public double calcularImpost() {
        switch (motor) {
            case ELECTRIC -> {
                return 0;
            }
            default -> {
                return 35.20;
            }
        }
    }
}
