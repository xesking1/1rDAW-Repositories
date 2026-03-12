package classesObjectes.E3Classes;

public class Main {
    static void main(String[] args) {
        // Ex2 - ProducteWeb
        ProducteWeb teclat = new ProducteWeb("KB", "Teclat", 79.99, 23);
        ProducteWeb cascos = new ProducteWeb("HS", "Cascos", 124.49, 30);

        System.out.println("#2");
        teclat.mostrarFitxa();
        teclat.vendre(100);
        teclat.vendre(2);
        teclat.mostrarFitxa();
        teclat.rebreComanda(10);
        teclat.mostrarFitxa();

        cascos.mostrarFitxa();
        cascos.vendre(100);
        cascos.vendre(2);
        cascos.mostrarFitxa();
        cascos.rebreComanda(10);
        cascos.mostrarFitxa();

        // Ex3 - Post
        Post diddy = new Post("Diddy torna", "Diddy apareix al Palau de Congressos de Barcelona.", "Adam Doblas");
        Post professors = new Post("Ferragut comenta", "El catedràtic Ferragut comenta l'increment de persones interessades per l'ofici docent.", "Monkey D Caprio");
        Post objecte = new Post("Objecte objecte", "Objecte, objecte objecte. Objecte? Objecte, objecte.", "Qui creus?");

        System.out.println("\n#3");
        Post.mostrarEstadistiques();

        // Ex4 -Client
    }
}
