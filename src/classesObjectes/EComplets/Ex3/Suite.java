package classesObjectes.ExComplets.Ex3;

class Suite extends EspaiDescans implements Desinfectable, EcoFriendly {
    public Suite(String nom, String codi, double sup) {
        super(nom, codi, sup);
    }

    @Override
    public void generarInformeEstat() {
        System.out.println("Informe Suite " + nomEspai + ": Estat del minibar i domòtica verificat.");
    }

    @Override
    public void protocolDesinfeccio() {
        System.out.println("Aplicant protocol de desinfecció d'alta gamma a la Suite.");
    }

    @Override
    public void optimitzarConsum() {
        System.out.println("Mode ECO: Apagant llums i ajustant climatització a la Suite.");
    }
}
