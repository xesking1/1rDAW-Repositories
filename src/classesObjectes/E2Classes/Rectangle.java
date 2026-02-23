package classesObjectes.E2Classes;

public class Rectangle {
    double base;
    double altura;

    Rectangle(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    double calcularArea() {
        return this.base * this.altura;
    }

    double calcularPerimetre() {
        return this.base*2 + this.altura*2;
    }
}
