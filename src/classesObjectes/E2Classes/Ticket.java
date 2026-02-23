package classesObjectes.E2Classes;

public class Ticket {
    String nomComprador;
    int numeroSeient;
    static int entradesVenudes = 0;
    final static double PREU_MAXIM = 100.0;

    Ticket(String nomComprador) {
        this.nomComprador = nomComprador;
        entradesVenudes++;
        this.numeroSeient = entradesVenudes;
    }

    static void mostrarTotalVendes() {
        System.out.println("Total entrades venudes fins ara: " + entradesVenudes);
    }
}
