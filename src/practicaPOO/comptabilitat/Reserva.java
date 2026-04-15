package practicaPOO.comptabilitat;

import practicaPOO.interficies.Cobrament;
import practicaPOO.usuaris.Usuari;
import practicaPOO.vols.Vol;
import practicaPOO.vols.VolLowCost;
import practicaPOO.vols.VolRegular;

public class Reserva implements Cobrament {
    final double PREU_VOL = 50;
    final double TARIFA_REGULAR = 50;
    final double PREU_MALETA = 30;

    private Vol vol;
    private Usuari usuari;
    private int maletes;



    @Override
    public double calcularPreuFinal() {
        if (vol instanceof VolRegular) {
            return PREU_VOL + TARIFA_REGULAR;
        } else if (vol instanceof VolLowCost) {
            return PREU_VOL + PREU_MALETA * maletes;
        } else {
            return 0;
        }
    }
}