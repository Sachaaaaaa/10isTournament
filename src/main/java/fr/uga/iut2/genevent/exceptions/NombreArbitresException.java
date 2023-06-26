package fr.uga.iut2.genevent.exceptions;

/**
 * Exception levée lorsque l'on tente d'entrer un nombre d'arbitres qui n'est pas valide.
 */
public class NombreArbitresException extends Exception {
    /**
     * Constructeur par défaut.
     *
     * @param message le message d'erreur
     */
    public NombreArbitresException(String message) {
        super(message);
    }
}
