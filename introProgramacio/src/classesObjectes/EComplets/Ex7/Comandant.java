package classesObjectes.ExComplets.Ex7;

class Comandant extends Astronauta implements Reparador {
    private String rangMilitar;

    public Comandant(String codi, double massa, String rang) {
        super(codi, massa);
        this.rangMilitar = rang;
    }

    @Override
    public void repararAvaria() {
        System.out.println("Comandant (" + rangMilitar + ") " + codiSerie + ": Reparant avaria seguint el manual.");
    }
}
