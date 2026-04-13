package practicaPOO.usuaris;

import java.time.LocalDate;

public class Usuari {
    String dni;
    String nom;
    LocalDate dataNaixement;
    String domocili;

    public Usuari(String dni, String nom, LocalDate dataNaixement, String domocili) {
        this.dni = dni;
        this.nom = nom;
        this.dataNaixement = dataNaixement;
        this.domocili = domocili;
    }


}
