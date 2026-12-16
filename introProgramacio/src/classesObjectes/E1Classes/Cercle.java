package classesObjectes.E1Classes;

public class Cercle {
    double radi;

    Cercle(double radi) {
        this.radi = radi;
    }

    double calcularArea() {
        return Math.pow(this.radi*Math.PI, 2); // Torna àrea del cercle
    }

    boolean esgran(double area) {
        return area > 50;
    }
}
