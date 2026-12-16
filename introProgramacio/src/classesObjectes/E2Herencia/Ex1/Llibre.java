package classesObjectes.E2Herencia.Ex1;

public class Llibre {
    private String isbn;
    private String titol;
    private String autor;

    public Llibre(String isbn, String titol, String autor) {
        this.isbn = isbn;
        this.titol = titol;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Llibre: " + titol + " - Autor: " + autor +  " (ISBN: " + isbn + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null) return false;

        Llibre altreLlibre = (Llibre) obj;
        return this.isbn.equals(altreLlibre.isbn);
    }
}
