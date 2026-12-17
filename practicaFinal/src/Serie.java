/**
 * Classe que representa una sèrie a la plataforma StreamCat
 * Conté tots els atributs necessaris i mètodes per treballar amb sèries
 */
public class Serie {
    // Atributs de la sèrie
    private String titol;
    private int any;
    private String genere;
    private int numTemporades;
    private int episodisPerTemporada;
    private double valoracio; // de 0 a 10

    /**
     * Constructor per crear una nova sèrie
     * @param titol Títol de la sèrie
     * @param any Any d'estrena
     * @param genere Gènere televisiu
     * @param numTemporades Nombre de temporades
     * @param episodisPerTemporada Episodis per temporada
     * @param valoracio Valoració de 0 a 10
     */
    public Serie(String titol, int any, String genere, int numTemporades, int episodisPerTemporada, double valoracio) {
        this.titol = titol;
        this.any = any;
        this.genere = genere;
        this.numTemporades = numTemporades;
        this.episodisPerTemporada = episodisPerTemporada;
        this.valoracio = valoracio;
    }

    // Mètodes getters
    public String getTitol() {
        return titol;
    }

    public int getAny() {
        return any;
    }

    public String getGenere() {
        return genere;
    }

    public int getNumTemporades() {
        return numTemporades;
    }

    public int getEpisodisPerTemporada() {
        return episodisPerTemporada;
    }

    public double getValoracio() {
        return valoracio;
    }

    /**
     * Converteix una sèrie a format String per guardar al fitxer
     * Format: titol;any;genere;numTemporades;episodisPerTemporada;valoracio
     * @return String amb tota la informació de la sèrie separada per ;
     */
    public String aLiniaFitxer() {
        return titol + ";" + any + ";" + genere + ";" + numTemporades + ";" + episodisPerTemporada + ";" + valoracio;
    }

    /**
     * Crea una sèrie a partir d'una línia del fitxer
     * @param linia Línia del fitxer amb el format adequat
     * @return Nova instància de Serie
     */
    public static Serie desDeLiniaFitxer(String linia) {
        String[] parts = linia.split(";");
        String titol = parts[0];
        int any = Integer.parseInt(parts[1]);
        String genere = parts[2];
        int numTemporades = Integer.parseInt(parts[3]);
        int episodisPerTemporada = Integer.parseInt(parts[4]);
        double valoracio = Double.parseDouble(parts[5]);
        return new Serie(titol, any, genere, numTemporades, episodisPerTemporada, valoracio);
    }

    /**
     * Mostra la informació de la sèrie de forma llegible
     */
    public void mostrarInfo() {
        System.out.println("📺 Sèrie: " + titol);
        System.out.println("   Any: " + any);
        System.out.println("   Gènere: " + genere);
        System.out.println("   Temporades: " + numTemporades);
        System.out.println("   Episodis per temporada: " + episodisPerTemporada);
        System.out.println("   Valoració: " + valoracio + "/10");
        System.out.println("----------------------------------------");
    }
}