package fr.uga.iut2.genevent.exceptions;

/**
 * Exception levée lorsque l'on tente d'entrer un nombre de joueurs qui n'est pas valide.
 */
public class NombreJoueursException extends Exception {
    /**
     * Constructeur par défaut.
     *
     * @param message le message d'erreur
     */
    public NombreJoueursException(String message) {
        super(message);
    }
}
