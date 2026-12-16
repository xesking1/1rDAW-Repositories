package classesObjectes.ExComplets.Ex8;

class AvioComercial extends Aeronau implements CarregaPesada {
    private int numPassatgers;

    public AvioComercial(String id, int prio, String ubi, int passatgers) {
        super(id, prio, ubi);
        this.numPassatgers = passatgers;
    }

    @Override
    public void actualitzarEstat() {
        System.out.println("Avió Comercial " + idRadio + ": En pista amb " + numPassatgers + " passatgers.");
    }

    @Override
    public void sollicitarRepostatgeUrgent() {
        System.out.println("Avió Comercial " + idRadio + ": Demanant camió de querosè.");
    }

    @Override
    public int getPercentatgeCombustible() {
        return 15;
    } // Exemple

    @Override
    public void calcularEsforçMotor() {
        System.out.println("Calculant empenta per enlairar " + numPassatgers + " persones.");
    }
}
