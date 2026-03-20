package classesObjectes.E1Herencia.Ex1_2_3;

public class Portatil extends Dispositiu {
    double polzadesPantalla;

    public Portatil(String marca, double preuBase, double polzadesPantalla) {
        super(marca, preuBase);
        this.polzadesPantalla = polzadesPantalla;
    }

    @Override
    public void mostrarDetalls() {
        System.out.println();
        super.mostrarDetalls();
        System.out.println(
                "Polzades pantalla: " + this.polzadesPantalla
        );
    }
}
