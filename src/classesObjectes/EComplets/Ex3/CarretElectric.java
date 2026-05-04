package classesObjectes.ExComplets.Ex3;

class CarretElectric extends InstalacioTransport implements EcoFriendly {
    public CarretElectric(String nom, String codi, double sup) {
        super(nom, codi, sup);
    }

    @Override
    public void generarInformeEstat() {
        System.out.println("Informe Carret: Estat de la bateria i pressió de rodes.");
    }

    @Override
    public void optimitzarConsum() {
        System.out.println("Mode ECO: Velocitat limitada a 10km/h per estalviar bateria.");
    }
}
