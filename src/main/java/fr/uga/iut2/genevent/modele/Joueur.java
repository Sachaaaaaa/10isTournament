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
     * Créer un Joueur avec les valeurs données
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
     * Permet d'obtenir le mail
     * @return mail du joueur
     */
    public String getMail() {
        return mail;
    }

    /**
     * Permet d'obtenir le sexe
     * @return sexe du joueur
     */
    public int getSexe() {
        return sexe;
    }

    /**
     * Permet d'obtenir le prénom
     * @return prénom du joueur
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Permet d'obtenir le nom
     * @return nom du joueur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet d'obtenir l'id
     * @return id du joueur
     */
    public int getIdJoueur() {
        return idJoueur;
    }

    /**
     * Permet d'obtenir la date d'inscription
     * @return date d'inscription du joueur
     */
    public LocalDate getDateInscription() {
        return dateInscription;
    }

    /**
     * Permet d'obtenir les matchs auxquels le joueur participe/a participé
     * @return matches du joueur
     */
    public ArrayList<Match> getMatches() {
        return new ArrayList<>(matches.values());
    }

    /**
     * Permet d'obtenir les tournois auxquels le joueur participe/a participé
     * @return tournois du joueur
     */
    public ArrayList<Tournoi> getTournois() {
        return new ArrayList<>(tournois.values());
    }

    //endregion

    //region Setters

    /**
     * Permet de modifier le mail du joueur
     * @param mail mail
     */
    public void setMail(String mail) {
        this.mail = mail;
    }

    /**
     * Permet de modifier le sexe du joueur
     * @param sexe sexe
     */
    public void setSexe(int sexe) {
        this.sexe = sexe;
    }

    /**
     * Permet de modifier le prénom du joueur en respectant la condition "Majuscule"
     * @param prenom prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = Utils.toMajuscule(prenom);
    }


    /**
     * Permet de modifier le nom du joueur en respectant la condition "Majuscule"
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = Utils.toMajuscule(nom);
    }

    /**
     * Permet de modifier l'id du joueur
     * @param idJoueur id
     */
    public void setIdJoueur(int idJoueur) {
        this.idJoueur = idJoueur;
    }

    /**
     * Met à jour la date d'inscription du joueur à la date du jour
     */
    public void setDateInscription() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);
        String formattedDate = LocalDate.now().format(formatter);

        this.dateInscription = LocalDate.parse(formattedDate, formatter);
    }

    /**
     * Met à jour la date d'inscription du joueur à la date donnée
     * @param date date
     */
    public void setDateInscription(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);

        this.dateInscription = LocalDate.parse(date, formatter);
    }
    //endregion

    /**
     * Ajoute un match auquel le joueur participe
     * @param match match
     */
    public void addMatch(Match match) {
        matches.put(match.getIdMatch(), match);
    }

    /**
     * Ajoute un tournoi auquel le joueur participe
     * @param tournoi tournoi
     */
    public void addTournoi(Tournoi tournoi) {
        tournois.put(tournoi.getIdTournoi(), tournoi);
    }

    /**
     * Supprime un tournoi auquel le joueur participe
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

    /**
     * Permet de savoir si le joueur est disponible à la date donnée
     * @param date date
     * @return true si le joueur est disponible, false sinon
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
