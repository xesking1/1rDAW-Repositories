package classesObjectes.E1Herencia.Ex5;

public class DesenvolupadorFullStack extends Programador {
    String frameworkFrontend;

    public DesenvolupadorFullStack(String nom, double salari, String llenguatgePrincipal, String frameworkFrontend) {
        super(nom, salari, llenguatgePrincipal);
        this.frameworkFrontend = frameworkFrontend;
    }

    @Override
    public void mostrarDades() {
        super.mostrarDades();
        System.out.println(
                "Framework FrontEnd: " + this.frameworkFrontend + "\n"
        );
    }
}
