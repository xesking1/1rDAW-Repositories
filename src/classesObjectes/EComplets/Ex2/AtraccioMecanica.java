package classesObjectes.ExComplets.Ex2;

class AtraccioMecanica extends Atraccio {
    private int numMotors;

    public AtraccioMecanica(String nom, String gps, double cost, int motors) {
        super(nom, gps, cost);
        this.numMotors = motors;
    }

    @Override
    public void realitzarManteniment() {
        System.out.println("Revisant frens i els " + numMotors + " motors de " + nom);
    }
}
