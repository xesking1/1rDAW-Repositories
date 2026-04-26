package classesObjectes.ExComplets.Ex2;

class AtraccioAigua extends Atraccio implements classesObjectes.EComplets.Ex2.Termostat {
    private double cabalAigua;

    public AtraccioAigua(String nom, String gps, double cost, double cabal) {
        super(nom, gps, cost);
        this.cabalAigua = cabal;
    }

    @Override
    public void realitzarManteniment() {
        System.out.println("Revisant frens i nivells d'aigua (" + cabalAigua + " m3/s) a " + nom);
    }

    @Override
    public void comprovarTermometre() {
        System.out.println("Comprovant temperatura de l'aigua a " + nom);
    }
}