package tn.esprit.autoloc.autolocapi;

public class Utils {

    private Utils() {
        // Constructeur prive intentionnellement vide : empeche l'instanciation de la classe utilitaire
    }

    /**
     * Retourne true si la chaîne est non nulle et non vide (après trim).
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
