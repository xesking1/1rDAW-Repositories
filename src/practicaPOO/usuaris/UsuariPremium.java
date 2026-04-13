package practicaPOO.usuaris;

import java.time.LocalDate;

public class UsuariPremium extends Usuari{
    public UsuariPremium(String dni, String nom, LocalDate dataNaixement, String domocili) {
        super(dni, nom, dataNaixement, domocili);
    }

    // Descompte 15% a preu final de qualsevol reserva
}
