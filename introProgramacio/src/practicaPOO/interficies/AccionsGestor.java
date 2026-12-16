package practicaPOO.interficies;

import practicaPOO.vols.Vol;

public interface AccionsGestor {
    void crearVol(); // crear un vol per afegir-lo

    void afegirVol(Vol vol); // afegir el vol un pic creat

    void generadorDades(); // generar vols i usuaris aleatoris

    void llistarCatalegVols(); // consultar vols disponibles filtrant per dia/setmana. caracteristiques especificques de cada tipus de vol de forma transparent

    void realitzarReserva(); // usuari reserva vol. calcula preu final depenent de tipus vol i usuari

    void mostrarHistorialUsuari(); // consultar reserves actives d'un usuari

    void cancelarReserva(); // cancelar reserva i alliberar plaça del vol
}