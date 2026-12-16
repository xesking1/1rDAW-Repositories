package classesObjectes.E2Herencia.Ex4;

public class Usuari {
    private String username;
    private String email;

    public Usuari(String userame, String email) {
        this.username = userame;
        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || this.getClass() == obj.getClass()) return false;

        Usuari altreUsuari = (Usuari) obj;
        return username.equals(altreUsuari.username);
    }
}
