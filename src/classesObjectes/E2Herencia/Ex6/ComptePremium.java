package classesObjectes.E2Herencia.Ex6;

public class ComptePremium extends CompteBancari {
    public ComptePremium(double saldo) {
        super(saldo);
    }

    @Override
    public boolean retirarDiners(double quantitat) {
        boolean exit = super.retirarDiners(quantitat);

        if (exit) {
            return true;
        } else {
            if (saldo - quantitat > -500) {
                saldo -= quantitat;
                return true;
            } else {
                System.out.println("No tens suficient saldo.");
                return false;
            }
        }
    }
}
