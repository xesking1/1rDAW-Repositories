package classesObjectes.E3Herencia.Exercicis;

public class AltavozInteligente implements DispositivoAvanzado {
    @Override
    public void actualizarFirmware() {
        System.out.println("El Firmware s'ha actualitzat");
    }

    @Override
    public void encender() {
        System.out.println("Altaveu encès");
    }

    @Override
    public void apagar() {
        System.out.println("Altaveu apagat");
    }
}
