package excepcions.Exercicis2;

public class ExcepcioSaldoInsuficient extends Exception {
    @Override
    public String toString() {
        return "Error:No tens prou diners al compte per fer aquesta operació!";
    }
}
