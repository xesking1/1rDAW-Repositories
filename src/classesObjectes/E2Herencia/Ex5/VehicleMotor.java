package classesObjectes.E2Herencia.Ex5;

public abstract class VehicleMotor {
    protected String matricula;
    protected Combustible motor;

    public VehicleMotor(String matricula, Combustible motor) {
        this.matricula = matricula;
        this.motor = motor;
    }

    public abstract double calcularImpost();

    public String getMatricula() {
        return matricula;
    }

    public Combustible getMotor() {
        return motor;
    }
}
