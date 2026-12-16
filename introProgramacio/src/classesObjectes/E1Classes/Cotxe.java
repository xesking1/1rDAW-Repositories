package classesObjectes.E1Classes;

public class Cotxe {
    final String matricula = "5284 MKZ";
    String marca;
    String model;
    int km;

    void conduir(int km) {
        this.km += km;
    }

    void mostrarInfo() {
        System.out.println("Matrícula: " + this.matricula +
                "\nMarca:" + this.marca +
                "\nModel:" + this.model +
                "\nQuilometratge: " + this.km);
    }
}
