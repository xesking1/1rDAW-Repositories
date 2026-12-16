package classesObjectes.E3Classes;

public class ProducteWeb {
    String referencia;
    String nom;
    double preu;
    int estoc;

    public ProducteWeb(String referencia, String nom, double preu, int estoc) {
        this.referencia = referencia;
        this.nom = nom;
        this.preu = preu;
        this.estoc = estoc;
    }

    public void vendre(int quantitat) {
        if (this.estoc >= quantitat) {
            this.estoc -= quantitat;
        } else {
            System.out.println("No hi ha estoc suficient.");
        }
    }

    public void rebreComanda(int quantitat) {
        this.estoc += quantitat;
    }

    public void mostrarFitxa() {
        System.out.println(
                "Referència producte: " + this.referencia + "\n" +
                "Nom: " + this.nom + "\n" +
                "Preu: " + this.preu + "€\n" +
                "Estoc: " +  this.estoc + "\n"
        );
    }
}
