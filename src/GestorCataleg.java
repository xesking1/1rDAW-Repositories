import java.io.*; // Importem totes les classes per treballar amb fitxers

/**
 * Classe que gestiona tot el catàleg de pel·lícules i sèries
 * S'encarrega de llegir i escriure als fitxers
 */
public class GestorCataleg {
    // Noms dels fitxers on guardarem les dades
    private static final String FITXER_PELICULES = "pelicules.txt";
    private static final String FITXER_SERIES = "series.txt";

    /**
     * Afegeix una pel·lícula al fitxer
     * @param pelicula Pel·lícula a afegir
     */
    public void afegirPelicula(Pelicula pelicula) {
        // FileWriter amb 'true' al segon paràmetre = mode append (afegir al final)
        try (FileWriter fw = new FileWriter(FITXER_PELICULES, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(pelicula.aLiniaFitxer());
            bw.newLine(); // Afegim una nova línia
            System.out.println("✅ Pel·lícula afegida correctament!");

        } catch (IOException e) {
            System.out.println("❌ Error al guardar la pel·lícula: " + e.getMessage());
        }
    }

    /**
     * Afegeix una sèrie al fitxer
     * @param serie Sèrie a afegir
     */
    public void afegirSerie(Serie serie) {
        try (FileWriter fw = new FileWriter(FITXER_SERIES, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(serie.aLiniaFitxer());
            bw.newLine();
            System.out.println("✅ Sèrie afegida correctament!");

        } catch (IOException e) {
            System.out.println("❌ Error al guardar la sèrie: " + e.getMessage());
        }
    }

    /**
     * Llegeix totes les pel·lícules del fitxer
     * @return Array amb totes les pel·lícules
     */
    public Pelicula[] obtenirTotesLesPelicules() {
        Pelicula[] pelicules = new Pelicula[0]; // Comencem amb array buit

        try (BufferedReader br = new BufferedReader(new FileReader(FITXER_PELICULES))) {
            String linia;
            // Llegim línia per línia
            while ((linia = br.readLine()) != null) {
                if (!linia.trim().isEmpty()) { // Ignorem línies buides
                    // Afegim la pel·lícula a l'array (haurem d'expandir l'array)
                    pelicules = afegirAArrayPelicules(pelicules, Pelicula.desDeLiniaFitxer(linia));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("📝 El fitxer de pel·lícules no existeix. Es crearà quan s'afegeixi la primera.");
        } catch (IOException e) {
            System.out.println("❌ Error al llegir el fitxer de pel·lícules: " + e.getMessage());
        }

        return pelicules;
    }

    /**
     * Llegeix totes les sèries del fitxer
     * @return Array amb totes les sèries
     */
    public Serie[] obtenirTotesLesSeries() {
        Serie[] series = new Serie[0]; // Comencem amb array buit

        try (BufferedReader br = new BufferedReader(new FileReader(FITXER_SERIES))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                if (!linia.trim().isEmpty()) {
                    series = afegirAArraySeries(series, Serie.desDeLiniaFitxer(linia));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("📝 El fitxer de sèries no existeix. Es crearà quan s'afegeixi la primera.");
        } catch (IOException e) {
            System.out.println("❌ Error al llegir el fitxer de sèries: " + e.getMessage());
        }

        return series;
    }

    /**
     * Cerca una pel·lícula per títol
     * @param titol Títol a cercar
     * @return Pel·lícula trobada o null si no existeix
     */
    public Pelicula cercarPelicula(String titol) {
        Pelicula[] pelicules = obtenirTotesLesPelicules();
        // Busquem comparant títols (ignorem majúscules/minúscules)
        for (int i = 0; i < pelicules.length; i++) {
            if (pelicules[i].getTitol().equalsIgnoreCase(titol)) {
                return pelicules[i];
            }
        }
        return null; // No trobada
    }

    /**
     * Cerca una sèrie per títol
     * @param titol Títol a cercar
     * @return Sèrie trobada o null si no existeix
     */
    public Serie cercarSerie(String titol) {
        Serie[] series = obtenirTotesLesSeries();
        for (int i = 0; i < series.length; i++) {
            if (series[i].getTitol().equalsIgnoreCase(titol)) {
                return series[i];
            }
        }
        return null; // No trobada
    }

    /**
     * Elimina una pel·lícula del fitxer pel seu títol
     * @param titol Títol de la pel·lícula a eliminar
     * @return true si s'ha eliminat, false si no s'ha trobat
     */
    public boolean eliminarPelicula(String titol) {
        Pelicula[] pelicules = obtenirTotesLesPelicules();
        boolean trobada = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FITXER_PELICULES))) {
            // Reescribim tot el fitxer sense la pel·lícula a eliminar
            for (int i = 0; i < pelicules.length; i++) {
                if (!pelicules[i].getTitol().equalsIgnoreCase(titol)) {
                    bw.write(pelicules[i].aLiniaFitxer());
                    bw.newLine();
                } else {
                    trobada = true;
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Error al modificar el fitxer: " + e.getMessage());
            return false;
        }

        return trobada;
    }

    /**
     * Elimina una sèrie del fitxer pel seu títol
     * @param titol Títol de la sèrie a eliminar
     * @return true si s'ha eliminat, false si no s'ha trobat
     */
    public boolean eliminarSerie(String titol) {
        Serie[] series = obtenirTotesLesSeries();
        boolean trobada = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FITXER_SERIES))) {
            for (int i = 0; i < series.length; i++) {
                if (!series[i].getTitol().equalsIgnoreCase(titol)) {
                    bw.write(series[i].aLiniaFitxer());
                    bw.newLine();
                } else {
                    trobada = true;
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Error al modificar el fitxer: " + e.getMessage());
            return false;
        }

        return trobada;
    }

    /**
     * Obté les pel·lícules millor valorades (8 o més)
     * @return Array ordenat de pitjor a millor valoració
     */
    public Pelicula[] obtenirMillorsPelicules() {
        Pelicula[] totes = obtenirTotesLesPelicules();
        Pelicula[] millors = new Pelicula[0];

        // Primer filtrem les que tenen valoració >= 8
        for (int i = 0; i < totes.length; i++) {
            if (totes[i].getValoracio() >= 8.0) {
                millors = afegirAArrayPelicules(millors, totes[i]);
            }
        }

        // Ordenem de pitjor a millor (bubble sort)
        for (int i = 0; i < millors.length - 1; i++) {
            for (int j = 0; j < millors.length - 1 - i; j++) {
                if (millors[j].getValoracio() > millors[j + 1].getValoracio()) {
                    // Intercanviem
                    Pelicula temp = millors[j];
                    millors[j] = millors[j + 1];
                    millors[j + 1] = temp;
                }
            }
        }

        return millors;
    }

    /**
     * Obté les sèries millor valorades (8 o més)
     * @return Array ordenat de pitjor a millor valoració
     */
    public Serie[] obtenirMillorsSeries() {
        Serie[] totes = obtenirTotesLesSeries();
        Serie[] millors = new Serie[0];

        // Filtrem les que tenen valoració >= 8
        for (int i = 0; i < totes.length; i++) {
            if (totes[i].getValoracio() >= 8.0) {
                millors = afegirAArraySeries(millors, totes[i]);
            }
        }

        // Ordenem de pitjor a millor
        for (int i = 0; i < millors.length - 1; i++) {
            for (int j = 0; j < millors.length - 1 - i; j++) {
                if (millors[j].getValoracio() > millors[j + 1].getValoracio()) {
                    Serie temp = millors[j];
                    millors[j] = millors[j + 1];
                    millors[j + 1] = temp;
                }
            }
        }

        return millors;
    }

    /**
     * Mètode auxiliar per afegir una pel·lícula a un array
     * Com que no podem usar ArrayList, creem un array més gran i copiem
     */
    private Pelicula[] afegirAArrayPelicules(Pelicula[] array, Pelicula nova) {
        Pelicula[] nouArray = new Pelicula[array.length + 1];
        // Copiem els elements existents
        for (int i = 0; i < array.length; i++) {
            nouArray[i] = array[i];
        }
        // Afegim el nou element al final
        nouArray[array.length] = nova;
        return nouArray;
    }

    /**
     * Mètode auxiliar per afegir una sèrie a un array
     */
    private Serie[] afegirAArraySeries(Serie[] array, Serie nova) {
        Serie[] nouArray = new Serie[array.length + 1];
        for (int i = 0; i < array.length; i++) {
            nouArray[i] = array[i];
        }
        nouArray[array.length] = nova;
        return nouArray;
    }
}