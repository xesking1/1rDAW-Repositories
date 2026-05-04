package classesObjectes.ExComplets.Ex7;

class MostraBiologica extends ComponentEstacio implements DependentOxigen {
    public MostraBiologica(String codi, double massa) {
        super(codi, massa, 2.0);
    }

    @Override
    public void verificarIntegritat() {
        System.out.println("Mostra " + codiSerie + ": Verificant temperatura del criogenitzador.");
    }

    @Override
    public void notificarConsumCritic() {
        System.out.println("Mostra " + codiSerie + ": Crític! El cultiu s'està morint per falta de O2.");
    }
}
