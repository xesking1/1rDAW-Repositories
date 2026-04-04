package classesObjectes.ExInstitut;

import java.time.LocalTime;

public class Institut {
    private int codiCentre;
    private String nom;
    private String direccio;
    private int telefon;
    private String email;
    private String web;
    private String[] xarxesSocials;
    private String[] ofertaEducativa;
    private LocalTime horari;

    public Institut(int codiCentre, String nom, String direccio, int telefon, String email, String web, String[] xarxesSocials, String[] ofertaEducativa, LocalTime horari) {
        this.codiCentre = codiCentre;
        this.nom = nom;
        this.direccio = direccio;
        this.telefon = telefon;
        this.email = email;
        this.web = web;
        this.xarxesSocials = xarxesSocials;
        this.ofertaEducativa = ofertaEducativa;
        this.horari = horari;
    }

    public int getCodiCentre() {
        return codiCentre;
    }

    public void setCodiCentre(int codiCentre) {
        this.codiCentre = codiCentre;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDireccio() {
        return direccio;
    }

    public void setDireccio(String direccio) {
        this.direccio = direccio;
    }

    public int getTelefon() {
        return telefon;
    }

    public void setTelefon(int telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String[] getXarxesSocials() {
        return xarxesSocials;
    }

    public void setXarxesSocials(String[] xarxesSocials) {
        this.xarxesSocials = xarxesSocials;
    }

    public String[] getOfertaEducativa() {
        return ofertaEducativa;
    }

    public void setOfertaEducativa(String[] ofertaEducativa) {
        this.ofertaEducativa = ofertaEducativa;
    }

    public LocalTime getHorari() {
        return horari;
    }

    public void setHorari(LocalTime horari) {
        this.horari = horari;
    }
}
