package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public class Joueur {
    private String mail;
    private String nom;
    private String prenom;
    private int idJoueur;
    private int sexe;

    private final Map<Integer, Match> matches;
    private final Map<Integer, Tournoi> tournois;

    /**
     * Créer un objet Joueur avec les valeurs données
     * @param mail mail
     * @param sexe sexe
     * @param prenom prénom
     * @param nom nom
     * @param idJoueur id joueur
     */
    public Joueur(String mail, int sexe, String prenom, String nom, int idJoueur) {
        setMail(mail);
        setNom(nom);
        setPrenom(prenom);
        setIdJoueur(idJoueur);
        setSexe(sexe);

        matches = new HashMap<>();
        tournois = new HashMap<>();
    }

    //region Getters
    public String getMail() {
        return mail;
    }
    public int getSexe() {
        return sexe;
    }
    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }
    public int getIdJoueur() {
        return idJoueur;
    }

    public ArrayList<Match> getMatches() {
        return new ArrayList<>(matches.values());
    }

    public ArrayList<Tournoi> getTournois() {
        return new ArrayList<>(tournois.values());
    }

    //endregion

    //region Setters
    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setSexe(int sexe) {
        this.sexe = sexe;
    }

    public void setPrenom(String prenom) {
        this.prenom = Utils.toMajuscule(prenom);
    }


    public void setNom(String nom) {
        this.nom = Utils.toMajuscule(nom);
    }

    public void setIdJoueur(int idJoueur) {
        this.idJoueur = idJoueur;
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


}
