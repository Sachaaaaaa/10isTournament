package fr.uga.iut2.genevent.util;

public class Utils {
    /**
     * Met une majuscule au début de la String donnée et met le reste en minuscule.
     * @param texte texte
     * @return Texte donné en format "Majuscule"
     */
    public static String toMajuscule(String texte) {
        if (texte == null || texte.isBlank() || texte.isEmpty()) {
            return "";
        }

        StringBuilder builder = new StringBuilder(texte);
        builder.setCharAt(0, Character.toUpperCase(texte.charAt(0)));
        return builder.toString();
    }
}
