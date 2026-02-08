package classesObjectes;

public class CompteBancari {
    String dni;
    String nom;
    double saldo;

    CompteBancari(String dni, String nom) {
        this.dni = dni;
        this.nom = nom;
        this.saldo = 0;
    }

    CompteBancari(String dni, String nom, double saldo) {
        this.dni = dni;
        this.nom = nom;
        this.saldo = saldo;
    }

    boolean suficientSaldo(double diners) {
        if (diners <= this.saldo) {
            return true;
        } else {
            return false;
        }
    }

    void treureDiners(boolean suficientSaldo, double diners) {
        if (suficientSaldo) {
            this.saldo += diners;
        }
    }

    void ingressarDiners(double diners) {
        this.saldo += diners;
    }

//    String mostrarInfo() {
//        return "DNI: " + this.dni
//                + "Nom:" + this.nom
//                + "Saldo: " + this.saldo + "€";
//    }

    @Override
    public String toString() {
        return "DNI: " + this.dni
                + "\nNom: " + this.nom
                + "\nSaldo: " + this.saldo + "€";
    }
}
