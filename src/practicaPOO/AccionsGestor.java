package practicaPOO;

import practicaPOO.vols.Vol;

import java.util.ArrayList;
import java.util.List;

public interface AccionsGestor {
    default void afegirVol(Vol vol, List<Vol> llistaVols) {
        llistaVols.add(vol);
    }

    default void generarLlistat() {

    }


}
