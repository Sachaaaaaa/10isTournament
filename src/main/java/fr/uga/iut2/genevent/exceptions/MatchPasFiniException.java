package fr.uga.iut2.genevent.exceptions;

/**
 * Exception levée lorsque l'on tente de terminer un match qui n'est pas fini.
 */
public class MatchPasFiniException extends Exception {
    /**
     * Constructeur par défaut.
     *
     * @param message le message d'erreur
     */
    public MatchPasFiniException(String message) {
        super(message);
    }
}
