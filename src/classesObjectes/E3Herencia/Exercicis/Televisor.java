package classesObjectes.E3Herencia.Exercicis;

public class Televisor implements Dispositivo, Conectable {
    @Override
    public void encender() {
        System.out.println("Sintonitzant el canal 1...");
    }

    @Override
    public void apagar() {
        System.out.println("Pantalla en negre");
    }

    @Override
    public void conectarWifi() { }
}
