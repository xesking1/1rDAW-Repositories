package classesObjectes.ExComplets.Ex4;

class TerminalVR extends Actiu implements Interactiu, Termoregulable {
    private String programari;

    public TerminalVR(String titol, int any, double valor, String programari) {
        super(titol, any, valor);
        this.programari = programari;
    }

    @Override
    public void mostrarDetalls() {
        System.out.println("Terminal VR: " + titol + " | SW: " + programari);
    }

    @Override
    public void iniciarSessioUsuari() {
        System.out.println("Iniciant experiència VR: " + programari);
    }

    @Override
    public void regularTermostat() {
        System.out.println("Ventilació activa al Terminal VR per evitar sobreescalfament.");
    }
}
