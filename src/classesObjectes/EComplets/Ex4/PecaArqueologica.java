package classesObjectes.ExComplets.Ex4;

class PecaArqueologica extends Actiu implements Termoregulable, Vigilable {
    private String procedencia;

    public PecaArqueologica(String titol, int any, double valor, String procedencia) {
        super(titol, any, valor);
        this.procedencia = procedencia;
    }

    @Override
    public void mostrarDetalls() {
        System.out.println("Peça Arqueològica: " + titol + " | Procedència: " + procedencia);
    }

    @Override
    public void regularTermostat() {
        System.out.println("Regulant temperatura de la vitrina per a la peça: " + titol);
    }

    @Override
    public void llancarAlarmaSorda() {
        System.out.println("ALERTA SILENCIOSA: Moviment detectat a la vitrina de " + titol);
    }
}
