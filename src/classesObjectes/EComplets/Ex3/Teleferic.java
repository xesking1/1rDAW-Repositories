package classesObjectes.ExComplets.Ex3;

class Teleferic extends InstalacioTransport implements SeguretatExtrema {
    public Teleferic(String nom, String codi, double sup) {
        super(nom, codi, sup);
    }

    @Override
    public void generarInformeEstat() {
        System.out.println("Informe Telefèric: Tensió de cables i politges verificada.");
    }

    @Override
    public void activarParadaEmergencia() {
        System.out.println("TELEFÈRIC: Aturada de motors immediata i frens de seguretat actius.");
    }
}
