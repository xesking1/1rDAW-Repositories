package classesObjectes.ExComplets.Ex8;

class JetPrivat extends Aeronau {
    private String serveiCatering;

    public JetPrivat(String id, int prio, String ubi, String catering) {
        super(id, prio, ubi);
        this.serveiCatering = catering;
    }

    @Override
    public void actualitzarEstat() {
        System.out.println("Jet Privat " + idRadio + ": Preparant servei de " + serveiCatering);
    }

    @Override
    public void sollicitarRepostatgeUrgent() {
        System.out.println("Jet Privat " + idRadio + ": Repostatge VIP en curs.");
    }

    @Override
    public int getPercentatgeCombustible() {
        return 40;
    }
}
