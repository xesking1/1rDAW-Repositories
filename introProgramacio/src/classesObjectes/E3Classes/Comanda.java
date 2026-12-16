package classesObjectes.E3Classes;

public class Comanda {
    int idComanda;
    double importTotal;
    Client clientAssociat;

    public Comanda(double importTotal, int idComanda, Client clientAssociat) {
        this.importTotal = importTotal;
        this.idComanda = idComanda;
        this.clientAssociat = clientAssociat;
    }

    public void imprimirRebut() {
        System.out.println(
                "ID de la comanda: " + idComanda + "\n" +
                "Import: " + importTotal + "\n" +
                "Nom client: " + this.clientAssociat.nom + "\n" +
                "Email client: " + this.clientAssociat.email + "\n"
        );
    }
}
