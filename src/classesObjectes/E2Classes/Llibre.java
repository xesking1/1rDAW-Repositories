package classesObjectes.E2Classes;

public class Llibre {
    String titol;
    String autor;
    int numPagines;

    Llibre(String titol, String autor, int numPagines) {
        this.titol = titol;
        this.autor = autor;
        this.numPagines = numPagines;
    }

    Llibre(String titol, String autor) {
        this(titol, autor, 0);
    }

    Llibre(String titol) {
        this(titol, "Anònim");
    }

    void mostrarDetalls() {
        System.out.println("Títol: " + this.titol + " - Autor: " + this.autor + " - Nombre de pàgines: " + this.numPagines);
    }
}
