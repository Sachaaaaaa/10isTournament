package fr.uga.iut2.genevent.exceptions;

/**
 * Exception levée lorsque l'on tente d'entrer une date qui n'est pas valide.
 */
public class MauvaiseDateException extends Exception {
    /**
     * Constructeur par défaut.
     *
     * @param message le message d'erreur
     */
    public MauvaiseDateException(String message) {
        super(message);
    }
}
