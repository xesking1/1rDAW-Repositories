package practicaPOO.interficies;

public interface AccionsGestor {
    // Metodes afegir, reservar, cancelar, etc
    default void afegirVol() {
        // registrar nous vols
    }

    default void generadorDades() {
        // llistat vols i usuaris tipus diferents random
    }

    default void catalegVols() {
        // consultar vols disponibles filtrant per dia/setmana

        // caracteristiques especificques de cada tipus de vol de forma transparent
    }

    default void reserva() {
        // usuari reserva vol

        // calcula preu final depenent de tipus vol i usuari
    }

    default void historial() {
        // consultar reserves actives d'un usuari
    }

    default void cancelacio() {
        // cancelar reserva i alliberar plaça del vol
    }
}