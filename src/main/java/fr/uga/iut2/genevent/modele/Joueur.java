package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;

public class Joueur {
    private String mail;
    private int sexe;
    private String prenom;
    private String nom;
    private int idJoueur;

    public Joueur(String mail, int sexe, String prenom, String nom, int idJoueur) {
        setMail(mail);
        setSexe(sexe);
        setPrenom(prenom);
        setNom(nom);
        setIdJoueur(idJoueur);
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


}
