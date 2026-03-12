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
}
