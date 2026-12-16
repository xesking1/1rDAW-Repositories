package classesObjectes.E3Classes;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Usuari {
    private String nomUsuari;
    private String correu;
    private String contrasenya;


    Usuari(String nomUsuari, String correu, String contrasenya) throws NoSuchAlgorithmException {
        this.nomUsuari = nomUsuari;
        this.correu = correu;
        this.contrasenya = encriptarContrasenya(contrasenya);
    }

    public String getNomUsuari() {
        return nomUsuari;
    }

    public void setNomUsuari(String nomUsuari) {
        this.nomUsuari = nomUsuari;
    }

    public String getContrasenya() {
        return contrasenya;
    }

    public void setContrasenya(String contrasenya) throws NoSuchAlgorithmException {
        this.contrasenya = encriptarContrasenya(contrasenya);
    }

    public String getCorreu() {
        return correu;
    }

    public void setCorreu(String correu) {
        this.correu = correu;
    }

    private String encriptarContrasenya(String pass) throws NoSuchAlgorithmException {
//        MessageDigest md = MessageDigest.getInstance("SHA-256");
//
//        byte[] hashBytes = md.digest();

        String hashBarat = "";
        for (int i = 0; i < pass.length(); i++) {
            hashBarat = pass.charAt(i) + hashBarat;
        }

        return hashBarat;
    }
}
