package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * Cette classe représente un objet Arbitre qui possede un nom, prenom, mail.
 */
public class Arbitre {
    private String nom;
    private String prenom;
    private String mail;
    private int idArbitre;
    private HashMap<Integer, Tournoi> tournois;
    private ArrayList<Match> matches;

    /**
     * Constructeur de la class Arbitre
     *
     * @param nom de l'arbitre
     * @param prenom de l'arbitre
     * @param mail de l'arbitre
     */
    Arbitre(String nom, String prenom, String mail){
        setNom(nom);
        setPrenom(prenom);
        setMail(mail);
        tournois = new HashMap<>();
        matches=new ArrayList<>();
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
     * @param arbitres qui est la list (HashMap) des arbitres de l'application
     */
    public void setIdArbitre(HashMap<Integer, Arbitre> arbitres) {
        this.idArbitre=arbitres.size()+1;
    }
}
