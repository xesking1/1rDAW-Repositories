package classesObjectes.E2Classes;

public class Main {
    void main(){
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


        System.out.println("#4");


    }
}
