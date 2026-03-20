package classesObjectes.E1Herencia.Ex5;

public class Programador extends  TreballadorIT {
    String llenguatgePrincipal;

    public Programador(String nom, double salari, String llenguatgePrincipal) {
        super(nom, salari);
        this.llenguatgePrincipal = llenguatgePrincipal;
    }

    @Override
    public void mostrarDades() {
        super.mostrarDades();
        System.out.println(
                "Llenguatge principal: " + this.llenguatgePrincipal
        );
    }
}
