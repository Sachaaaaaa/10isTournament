package fr.uga.iut2.genevent.exceptions;

/**
 * Exception levée lorsque l'on tente d'entrer un nombre de terrains qui n'est pas valide.
 */
public class NombreTerrainsException extends Exception {
    /**
     * Constructeur par défaut.
     *
     * @param message le message d'erreur
     */
    public NombreTerrainsException(String message) {
        super(message);
    }
}
