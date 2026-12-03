package demo;

/**
 * Classe volontairement mal écrite pour tester ReviewBot.
 */
public class ToutCasse {

    /**
     * Javadoc : le paramètre "y" n'existe pas.
     * @param y un paramètre qui n'existe pas
     * @return la somme
     */
    public int somme(int x) {               // Checkstyle : paramètre non final
        int inutile = 42;                   // PMD : variable inutilisée / Checkstyle : magic number
        return x + 3;
    }

    public void sansJavadoc() {             // Javadoc : méthode publique sans commentaire
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) { // PMD : bloc catch vide
        }
    }

    public int nullPointer() {
        String texte = trouve();
        return texte.length();              // SpotBugs : déréférencement d'un null
    }

    private static String trouve() {
        return null;
    }

    public void exceptionPerdue() {
        new IllegalStateException("oubli"); // Error Prone : DeadException (si activé, étape 4)
    }
}
