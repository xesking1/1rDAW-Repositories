package classesObjectes.Intro;

public class Main {
    void main(String[] args) {
        CompteBancari compte = new CompteBancari("29383392L", "Jeffrey E.");

        System.out.println("#1.1");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.treureDiners(compte.suficientSaldo(100), 100);
        System.out.println("Saldo anterior: " + compte.saldo);

        System.out.println("#1.2");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.ingressarDiners(100);
        System.out.println("Saldo actual: " + compte.saldo);


        System.out.println("#1.3");
        System.out.println("Saldo anterior: " + compte.saldo);
        compte.treureDiners(compte.suficientSaldo(50), 50);
        System.out.println("Saldo actual: " + compte.saldo);

        System.out.println("#1.4");
        System.out.println(compte.toString());

        System.out.println("#2.1");
        CompteBancari dniNom = new CompteBancari("29282389J", "Pere Peixet");
        CompteBancari dniSaldo = new CompteBancari("382389223H", "Joan Petit");
        CompteBancari dniNomSaldo = new CompteBancari("483923742T", "Trump", 999999999);

        System.out.println(dniNom.toString());
        System.out.println(dniSaldo.toString());
        System.out.println(dniNomSaldo.toString());

    }
}
