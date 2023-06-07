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

        StringBuilder builder = new StringBuilder(texte.toLowerCase());
        // Met la première lettre en MAJUSCULE
        builder.setCharAt(0, Character.toUpperCase(texte.charAt(0)));


        for (int i = 1; i < texte.length() - 1; i++) {
            // S'il y a un tiret, met la lettre après en majuscule
            if (builder.charAt(i - 1) == '-') {
                builder.setCharAt(i, Character.toUpperCase(builder.charAt(i)));
            }
        }


        return builder.toString();
    }
}
