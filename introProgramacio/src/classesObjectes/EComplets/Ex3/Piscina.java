package classesObjectes.ExComplets.Ex3;

class Piscina extends EspaiDescans implements SeguretatExtrema {
    public Piscina(String nom, String codi, double sup) {
        super(nom, codi, sup);
    }

    @Override
    public void generarInformeEstat() {
        System.out.println("Informe Piscina: Nivell de clor correcte i Ph equilibrat.");
    }

    @Override
    public void activarParadaEmergencia() {
        System.out.println("PISCINA: Activant protocol de buidatge ràpid i socorrista al lloc.");
    }
}