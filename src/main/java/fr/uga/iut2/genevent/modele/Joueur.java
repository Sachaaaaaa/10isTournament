package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;

import java.io.Serializable;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Représente un Joueur
 */
public class Joueur implements Serializable {

    private static final long serialVersionUID = 1L;
    private int idJoueur;
    private String nom;
    private String prenom;
    private int sexe;
    private String mail;
    private LocalDate dateInscription;
    private final Map<Integer, Match> matches;
    private final Map<Integer, Tournoi> tournois;

    /**
     * Créer un objet Joueur avec les valeurs données
     * @param idJoueur id joueur
     * @param nom nom
     * @param prenom prénom
     * @param sexe sexe
     * @param mail mail
     */
    public Joueur(int idJoueur, String nom, String prenom, int sexe, String mail) {
        setIdJoueur(idJoueur);
        setNom(nom);
        setPrenom(prenom);
        setSexe(sexe);
        setMail(mail);
        setDateInscription();

        matches = new HashMap<>();
        tournois = new HashMap<>();
    }

    //region Getters

    /**
     * Retourn le mail
     * @return mail
     */
    public String getMail() {
        return mail;
    }

    /**
     * Retourne le sexe
     * @return sexe
     */
    public int getSexe() {
        return sexe;
    }

    /**
     * Retourne le prénom
     * @return prénom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Retourne le nom
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne l'id
     * @return id
     */
    public int getIdJoueur() {
        return idJoueur;
    }

    /**
     * Retourne la date d'inscription
     * @return date
     */
    public LocalDate getDateInscription() {
        return dateInscription;
    }

    /**
     * Retourne les matches
     * @return matches
     */
    public ArrayList<Match> getMatches() {
        return new ArrayList<>(matches.values());
    }

    /**
     * Retourne les tournois
     * @return tournois
     */
    public ArrayList<Tournoi> getTournois() {
        return new ArrayList<>(tournois.values());
    }

    //endregion

    //region Setters

    /**
     * Met à jour le mail
     * @param mail mail
     */
    public void setMail(String mail) {
        this.mail = mail;
    }

    /**
     * Met à jour le sexe
     * @param sexe sexe
     */
    public void setSexe(int sexe) {
        this.sexe = sexe;
    }

    /**
     * Met à jour le prénom en respectant la condition "Majuscule"
     * @param prenom prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = Utils.toMajuscule(prenom);
    }


    /**
     * Met à jour le nom en respectant la condition "Majuscule"
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = Utils.toMajuscule(nom);
    }

    /**
     * Met à jour l'id
     * @param idJoueur id
     */
    public void setIdJoueur(int idJoueur) {
        this.idJoueur = idJoueur;
    }

    /**
     * Met à jour la date d'inscription
     */
    public void setDateInscription() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);
        String formattedDate = LocalDate.now().format(formatter);

        this.dateInscription = LocalDate.parse(formattedDate, formatter);
    }
    public void setDateInscription(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);

        this.dateInscription = LocalDate.parse(date, formatter);
    }
    //endregion

    /**
     * Ajoute un match.
     * @param match match
     */
    public void addMatch(Match match) {
        matches.put(match.getIdMatch(), match);
    }

    /**
     * Ajoute un tournoi.
     * @param tournoi tournoi
     */
    public void addTournoi(Tournoi tournoi) {
        tournois.put(tournoi.getIdTournoi(), tournoi);
    }

    /**
     * Supprime un tournoi
     * @param tournoi tournoi
     */
    public void removeTournoi(Tournoi tournoi) {
        tournois.remove(tournoi.getIdTournoi());
    }

    @Override
    public String toString() {
        return "Joueur{" +
                "idJoueur=" + idJoueur +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", sexe=" + sexe +
                ", mail='" + mail + '\'' +
                '}';
    }

    public boolean isDisponible(LocalDate date) {
        for (Match match : matches.values()) {
            if (match.getDate().equals(date)) {
                return false;
            }
        }
        return true;
    }
}
