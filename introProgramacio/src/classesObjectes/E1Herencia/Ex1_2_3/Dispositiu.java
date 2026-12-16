package classesObjectes.E1Herencia.Ex1_2_3;

public class Dispositiu {
    protected String marca;
    private double preuBase;

    public Dispositiu(String marca, double preuBase) {
        this.marca = marca;
        this.preuBase = preuBase;
    }

    public void mostrarDetalls() {
        System.out.println(
                "Marca: " + marca +
                "\nPreu base: " + preuBase
        );
    }
}
