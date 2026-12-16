package classesObjectes.E2Herencia.Ex6;

public class CompteBancari {
    protected double saldo;

    public CompteBancari(double saldo) {
        this.saldo = saldo;
    }

    public boolean retirarDiners(double quantitat) {
        if (quantitat <= saldo) {
            saldo -= quantitat;
            return true;
        } else {
            System.out.println("No tens suficient saldo.");
            return false;
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
