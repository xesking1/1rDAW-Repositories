/**
 * Classe principal amb el menú interactiu
 */
// Scanner per llegir entrada de l'usuari (el creem un sol cop per tot el programa)
private static Scanner sc = new Scanner(System.in);
private static GestorCataleg gestor = new GestorCataleg();

void main() {
    System.out.println("🎬📺 Benvingut a StreamCat! 📺🎬");

    int opcio;
    do {
        mostrarMenu();
        opcio = llegirOpcio();
        processarOpcio(opcio);
    } while (opcio != 8);

    System.out.println("👋 Gràcies per utilitzar StreamCat! Fins aviat!");
    sc.close();
}

/**
 * Mostra el menú principal
 */
private static void mostrarMenu() {
    System.out.println("\n========== MENÚ PRINCIPAL ==========");
    System.out.println("1. Afegir pel·lícula");
    System.out.println("2. Afegir sèrie");
    System.out.println("3. Mostrar catàleg de pel·lícules");
    System.out.println("4. Mostrar catàleg de sèries");
    System.out.println("5. Cercar per títol");
    System.out.println("6. Mostrar millor valorades");
    System.out.println("7. Eliminar contingut per títol");
    System.out.println("8. Sortir");
    System.out.println("=====================================");
    System.out.print("Selecciona una opció (1-8): ");
}

/**
 * Llegeix l'opció del menú amb control d'errors
 */
private static int llegirOpcio() {
    int opcio = 0;
    boolean entradaValida = false;

    while (!entradaValida) {
        try {
            opcio = sc.nextInt();
            if (opcio >= 1 && opcio <= 8) {
                entradaValida = true;
            } else {
                System.out.print("❌ Opció no vàlida. Introdueix un número de l'1 al 8: ");
            }
        } catch (InputMismatchException e) {
            System.out.print("❌ Has d'introduir un número. Torna a intentar-ho: ");
        }
    }

    return opcio;
}

/**
 * Processa l'opció seleccionada
 */
private static void processarOpcio(int opcio) {
    switch (opcio) {
        case 1:
            afegirPelicula();
            break;
        case 2:
            afegirSerie();
            break;
        case 3:
            mostrarPelicules();
            break;
        case 4:
            mostrarSeries();
            break;
        case 5:
            cercarPerTitol();
            break;
        case 6:
            mostrarMillorValorades();
            break;
        case 7:
            eliminarPerTitol();
            break;
    }
}

/**
 * Demana dades i afegeix una pel·lícula
 */
private static void afegirPelicula() {
    System.out.println("\n📝 AFEGIR PEL·LÍCULA");

    System.out.print("Títol: ");
    String titol = sc.nextLine();

    System.out.print("Any d'estrena: ");
    int any = llegirEnter(1900, 2026);

    System.out.print("Gènere: ");
    String genere = sc.nextLine();

    System.out.print("Durada (minuts): ");
    int durada = llegirEnter(1, 600);

    System.out.print("Valoració (0-10): ");
    double valoracio = llegirDouble(0, 10);

    Pelicula pelicula = new Pelicula(titol, any, genere, durada, valoracio);
    gestor.afegirPelicula(pelicula);
}

/**
 * Demana dades i afegeix una sèrie
 */
private static void afegirSerie() {
    System.out.println("\n📝 AFEGIR SÈRIE");

    System.out.print("Títol: ");
    String titol = sc.nextLine();

    System.out.print("Any d'estrena: ");
    int any = llegirEnter(1900, 2026);

    System.out.print("Gènere: ");
    String genere = sc.nextLine();

    System.out.print("Nombre de temporades: ");
    int temporades = llegirEnter(1, 50);

    System.out.print("Episodis per temporada: ");
    int episodis = llegirEnter(1, 100);

    System.out.print("Valoració (0-10): ");
    double valoracio = llegirDouble(0, 10);

    Serie serie = new Serie(titol, any, genere, temporades, episodis, valoracio);
    gestor.afegirSerie(serie);
}

/**
 * Mostra totes les pel·lícules
 */
private static void mostrarPelicules() {
    System.out.println("\n🎬 CATÀLEG DE PEL·LÍCULES");
    Pelicula[] pelicules = gestor.obtenirTotesLesPelicules();

    if (pelicules.length == 0) {
        System.out.println("📝 No hi ha pel·lícules al catàleg.");
    } else {
        for (int i = 0; i < pelicules.length; i++) {
            pelicules[i].mostrarInfo();
        }
    }
}

/**
 * Mostra totes les sèries
 */
private static void mostrarSeries() {
    System.out.println("\n📺 CATÀLEG DE SÈRIES");
    Serie[] series = gestor.obtenirTotesLesSeries();

    if (series.length == 0) {
        System.out.println("📝 No hi ha sèries al catàleg.");
    } else {
        for (int i = 0; i < series.length; i++) {
            series[i].mostrarInfo();
        }
    }
}

/**
 * Cerca contingut per títol
 */
private static void cercarPerTitol() {
    System.out.println("\n🔍 CERCAR PER TÍTOL");
    System.out.print("Introdueix el títol a cercar: ");
    String titol = sc.nextLine();

    // Primer busquem en pel·lícules
    Pelicula pelicula = gestor.cercarPelicula(titol);
    if (pelicula != null) {
        System.out.println("✅ Trobada com a pel·lícula:");
        pelicula.mostrarInfo();
        return;
    }

    // Després busquem en sèries
    Serie serie = gestor.cercarSerie(titol);
    if (serie != null) {
        System.out.println("✅ Trobada com a sèrie:");
        serie.mostrarInfo();
        return;
    }

    System.out.println("❌ No s'ha trobat cap contingut amb aquest títol.");
}

/**
 * Mostra les pel·lícules i sèries millor valorades
 */
private static void mostrarMillorValorades() {
    System.out.println("\n⭐ MILLOR VALORADES (8 o més)");

    System.out.println("\n🎬 PEL·LÍCULES MILLOR VALORADES:");
    Pelicula[] millorsPelis = gestor.obtenirMillorsPelicules();
    if (millorsPelis.length == 0) {
        System.out.println("📝 No hi ha pel·lícules amb valoració ≥ 8");
    } else {
        for (int i = 0; i < millorsPelis.length; i++) {
            System.out.println((i + 1) + ". " + millorsPelis[i].getTitol() + " - Valoració: " + millorsPelis[i].getValoracio() + "/10");
        }
    }

    System.out.println("\n📺 SÈRIES MILLOR VALORADES:");
    Serie[] millorsSeries = gestor.obtenirMillorsSeries();
    if (millorsSeries.length == 0) {
        System.out.println("📝 No hi ha sèries amb valoració ≥ 8");
    } else {
        for (int i = 0; i < millorsSeries.length; i++) {
            System.out.println((i + 1) + ". " + millorsSeries[i].getTitol() + " - Valoració: " + millorsSeries[i].getValoracio() + "/10");
        }
    }
}

/**
 * Elimina contingut per títol
 */
private static void eliminarPerTitol() {
    System.out.println("\n🗑️ ELIMINAR CONTINGUT");
    System.out.print("Introdueix el títol a eliminar: ");
    String titol = sc.nextLine();

    System.out.print("És una pel·lícula (P) o una sèrie (S)? ");
    String tipus = sc.nextLine().toUpperCase();

    boolean eliminat = false;
    if (tipus.equals("P")) {
        eliminat = gestor.eliminarPelicula(titol);
    } else if (tipus.equals("S")) {
        eliminat = gestor.eliminarSerie(titol);
    } else {
        System.out.println("❌ Tipus no vàlid. Ha de ser P o S.");
        return;
    }

    if (eliminat) {
        System.out.println("✅ Contingut eliminat correctament!");
    } else {
        System.out.println("❌ No s'ha trobat el contingut especificat.");
    }
}

/**
 * Llegeix un número enter amb validació
 * @param min Valor mínim
 * @param max Valor màxim
 * @return Número enter vàlid
 */
private static int llegirEnter(int min, int max) {
    int numero = 0;
    boolean valid = false;

    while (!valid) {
        try {
            numero = sc.nextInt();
            if (numero >= min && numero <= max) {
                valid = true;
            } else {
                System.out.println("❌ El valor ha d'estar entre " + min + " i " + max);
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Has d'introduir un nombre enter: ");
        }
    }

    return numero;
}

/**
 * Llegeix un número decimal amb validació
 * @param min Valor mínim
 * @param max Valor màxim
 * @return Número decimal vàlid
 */
private static double llegirDouble(double min, double max) {
    double numero = 0;
    boolean valid = false;

    while (!valid) {
        try {
            numero = sc.nextDouble();
            if (numero >= min && numero <= max) {
                valid = true;
            } else {
                System.out.println("❌ El valor ha d'estar entre " + min + " i " + max);
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Has d'introduir un número (pot ser decimal).");
        }
    }

    return numero;
}