package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;

/**
 * Cette classe représente un objet Arbitre qui possede un nom, prenom, mail.
 */
public class Arbitre implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nom;
    private String prenom;
    private String mail;
    private int idArbitre;
    private final HashMap<Integer, Tournoi> tournois;
    private final HashMap<Integer, Match> matches;

    /**
     * Constructeur de la class Arbitre
     *
     * @param idArbitre de l'arbitre
     * @param nom de l'arbitre
     * @param prenom de l'arbitre
     * @param mail de l'arbitre
     */
    public Arbitre(int idArbitre, String nom, String prenom, String mail){
        setIdArbitre(idArbitre);
        setNom(nom);
        setPrenom(prenom);
        setMail(mail);
        tournois = new HashMap<>();
        matches = new HashMap<>();
    }

    /**
     * Permet d'obtenir le nom de l'arbitre
     * @return nom de l'arbitre
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet de modifier le nom de l'arbitre
     * @param nom de l'arbitre
     */
    public void setNom(String nom) {
        this.nom = Utils.toMajuscule(nom);
    }

    /**
     * Permet d'obtenir le prenom de l'arbitre
     * @return prenom de l'arbitre
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Permet de modifier le prenom de l'arbitre
     * @param prenom de l'arbitre
     */
    public void setPrenom(String prenom) {
        this.prenom = Utils.toMajuscule(prenom);
    }

    /**
     * Permet d'obtenir le mail de l'arbitre
     * @return mail de l'arbitre
     */
    public String getMail() {
        return mail;
    }

    /**
     * Permet de modifier le mail de l'arbitre
     * @param mail de l'arbitre
     */
    public void setMail(String mail) {
        this.mail = mail;
    }

    /**
     * Permet d'obtenir l'id de l'arbitre
     * @return id de l'arbitre
     */
    public int getIdArbitre() {
        return idArbitre;
    }

    /**
     * Permet de modifier l'id de l'arbitre
     * @param idArbitre id
     */
    public void setIdArbitre(int idArbitre) {
        this.idArbitre=idArbitre;
    }

    /**
     * Permet d'ajouter un tournoi auquel l'arbitre participe
     * @param tournoi tournoi
     */

    public void ajouterTournoi(Tournoi tournoi) {
        tournois.put(tournoi.getIdTournoi(), tournoi);
    }

    /**
     * Permet de supprimer un tournoi auquel l'arbitre participe
     * @param tournoi tournoi
     */

    public void removeTournoi(Tournoi tournoi) {
        tournois.remove(tournoi.getIdTournoi());
    }

    /**
     * Permet d'ajouter un match auquel l'arbitre participe
     * @param match match
     */

    public void addMatch(Match match) {
        matches.put(match.getIdMatch(), match);
    }

    /**
     * Permet de supprimer un match auquel l'arbitre participe
     * @param match match
     */
    public void removeMatch(Match match) {
        matches.remove(match.getIdMatch());
    }

    /**
     * Permet de savoir si l'arbitre est disponible à une date donnée
     * @param date date
     * @return true si l'arbitre est disponible, false sinon
     */
    public boolean isDisponible(LocalDate date) {
        for (Match match : matches.values()) {
            if (match.getDate().equals(date)) {
                return false;
            }
        }
        return true;
    }
}
