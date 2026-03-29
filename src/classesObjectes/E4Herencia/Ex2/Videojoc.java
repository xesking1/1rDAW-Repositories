package classesObjectes.E4Herencia.Ex2;

public class Videojoc implements Comparable {
    private int id;
    private String titol;
    private double preu;

    public Videojoc(int id, String titol, double preu) {
        this.id = id;
        this.titol = titol;
        this.preu = preu;
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
               "Títol: " + titol + "\n" +
               "Preu: " + preu + "€";
    }

    @Override
    public int compareTo(Object o) {
        return this.titol.compareToIgnoreCase(((Videojoc) o).titol);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitol() {
        return titol;
    }

    public void setTitol(String titol) {
        this.titol = titol;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }
}
