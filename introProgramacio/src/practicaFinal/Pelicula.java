package practicaFinal;

/**
 * Classe que representa una pel·lícula a la plataforma StreamCat
 * Conté tots els atributs necessaris i mètodes per treballar amb pel·lícules
 */
public class Pelicula {
    // Atributs de la pel·lícula
    private String titol;
    private int any;
    private String genere;
    private int durada; // en minuts
    private double valoracio; // de 0 a 10

    /**
     * Constructor per crear una nova pel·lícula
     * @param titol Títol de la pel·lícula
     * @param any Any d'estrena
     * @param genere Gènere cinematogràfic
     * @param durada Durada en minuts
     * @param valoracio Valoració de 0 a 10
     */
    public Pelicula(String titol, int any, String genere, int durada, double valoracio) {
        this.titol = titol;
        this.any = any;
        this.genere = genere;
        this.durada = durada;
        this.valoracio = valoracio;
    }

    // Mètodes getters (per obtenir els valors dels atributs)
    public String getTitol() {
        return titol;
    }

    public int getAny() {
        return any;
    }

    public String getGenere() {
        return genere;
    }

    public int getDurada() {
        return durada;
    }

    public double getValoracio() {
        return valoracio;
    }

    /**
     * Converteix una pel·lícula a format String per guardar al fitxer
     * Format: titol;any;genere;durada;valoracio
     * @return String amb tota la informació de la pel·lícula separada per ;
     */
    public String aLiniaFitxer() {
        return titol + ";" + any + ";" + genere + ";" + durada + ";" + valoracio;
    }

    /**
     * Crea una pel·lícula a partir d'una línia del fitxer
     * @param linia Línia del fitxer amb format titol;any;genere;durada;valoracio
     * @return Nova instància de Pelicula
     */
    public static Pelicula desDeLiniaFitxer(String linia) {
        // split divideix la cadena pel caràcter ";"
        String[] parts = linia.split(";");
        // Parsejem cada part al tipus corresponent
        String titol = parts[0];
        int any = Integer.parseInt(parts[1]); // Converteix String a int
        String genere = parts[2];
        int durada = Integer.parseInt(parts[3]);
        double valoracio = Double.parseDouble(parts[4]); // Converteix String a double
        return new Pelicula(titol, any, genere, durada, valoracio);
    }

    /**
     * Mostra la informació de la pel·lícula de forma llegible
     */
    public void mostrarInfo() {
        System.out.println("🎬 Pel·lícula: " + titol);
        System.out.println("   Any: " + any);
        System.out.println("   Gènere: " + genere);
        System.out.println("   Durada: " + durada + " minuts");
        System.out.println("   Valoració: " + valoracio + "/10");
        System.out.println("----------------------------------------");
    }
}