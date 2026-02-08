package classesObjectes;

public class Main {
    void main(String[] args) {
        CompteBancari compte = new CompteBancari("29383392L", "Jeffrey E.");

        System.out.println("#1");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.treureDiners(compte.suficientSaldo(100), 100);
        System.out.println("Saldo anterior: " + compte.saldo);

        System.out.println("#2");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.ingressarDiners(100);
        System.out.println("Saldo actual: " + compte.saldo);


        System.out.println("#3");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.treureDiners(compte.suficientSaldo(50), 50);
        System.out.println("Saldo actual: " + compte.saldo);

        System.out.println("#4");
        System.out.println(compte.toString());
    }
}
