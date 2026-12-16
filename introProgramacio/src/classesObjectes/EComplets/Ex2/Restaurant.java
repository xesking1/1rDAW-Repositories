package classesObjectes.EComplets.Ex2;

import classesObjectes.ExComplets.Ex2.Instalacio;

public class Restaurant extends Instalacio implements Termostat {
    public Restaurant(String nom, String gps, double cost) {
        super(nom, gps, cost);
    }

    @Override
    public void realitzarManteniment() {

    }

    @Override
    public void comprovarTermometre() {

    }
}
