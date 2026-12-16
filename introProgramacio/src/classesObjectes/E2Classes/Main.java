package classesObjectes.E2Classes;

import classesObjectes.E2Classes.dades.Estudiant;

import java.beans.PropertyEditorSupport;

public class Main {
    void main() {
        System.out.println("#1");
        Rectangle r1 = new Rectangle(5, 10);
        Rectangle r2 = new Rectangle(10.5, 25.7);
        System.out.println("R1. Àrea: " + r1.calcularArea() + " - Perímetre: " + r1.calcularPerimetre());
        System.out.println("R2. Àrea: " + r2.calcularArea() + " - Perímetre: " + r2.calcularPerimetre());

        System.out.println("#2");
        Llibre l1 = new Llibre("Ningen Shikkaku", "Osamu Dazai", 124);
        Llibre l2 = new Llibre("Lazarillo de Tormes", "Diego Hurtado de Mendoza");
        Llibre l3 = new Llibre("Kokoro");
        l1.mostrarDetalls();
        l2.mostrarDetalls();
        l3.mostrarDetalls();

        System.out.println("#3");
        Ticket.mostrarTotalVendes();
        Ticket pepa = new Ticket("Pepa");
        Ticket jordi = new Ticket("Jordi");
        Ticket marta = new Ticket("Marta");
        Ticket.mostrarTotalVendes();

        System.out.println("#4");
        Estudiant val = new Estudiant("pep", 6.5);
        System.out.println((val.aprova()) ? "Ha aprovat" : "No ha aprovat");

    }
}
