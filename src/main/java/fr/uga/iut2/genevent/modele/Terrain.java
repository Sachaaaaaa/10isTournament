package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.TreeSet;

/**
 * Cette classe représente un objet Terrain qui contient des informations sur un terrain de jeu.
 */
public class Terrain implements Serializable {
    private static final long serialVersionUID = 1L;
    private int nbSpectateur; // nombre de spectateur pouvant être accueilli sur le terrain
    private String nom; // nom du terrain
    private String adresse; // adresse du terrain
    private int idTerrain; // identifiant du terrain
    private HashMap<Integer, Match> matchs; // Liste des Matchs qui se déroulent sur le terrain

    /**
     * Constructeur de la classe Terrain.
     *
     * @param idTerrain    L'identifiant unique du terrain.
     * @param nom          Le nom du terrain.
     * @param nbSpectateur Le nombre de spectateurs que le terrain peut accueillir.
     */
    public Terrain(int idTerrain, String nom, String adresse, int nbSpectateur) {
        setIdTerrain(idTerrain);
        setNom(nom);
        setNbSpectateur(nbSpectateur);
        setAdresse(adresse);
        matchs = new HashMap<>();
    }

    /**
     * Retourne le nombre de spectateurs que le terrain peut accueillir.
     *
     * @return Le nombre de spectateurs que le terrain peut accueillir.
     */
    public int getNbSpectateur() {
        return nbSpectateur;
    }

    /**
     * Retourne l'identifiant unique du terrain.
     *
     * @return L'identifiant unique du terrain.
     */
    public int getIdTerrain() {
        return idTerrain;
    }

    /**
     * Retourne le nom du terrain.
     *
     * @return Le nom du terrain.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne l'adresse du terrain.
     * @return L'adresse du terrain.
     */
    public String getAdresse() {
        return adresse;
    }

    /**
     * Retourne la liste des matchs qui se déroulent sur le terrain.
     *
     * @return La liste des matchs sur le terrain.
     */
    public HashMap<Integer, Match> getListeMatchs() {
        return matchs;
    }

    public TreeSet<Match> getMatchsOrdonnes() {
        return new TreeSet<>(matchs.values());
    }

    /**
     * Retourne le match correspondant à l'identifiant spécifié.
     *
     * @param idMatch L'identifiant du match.
     * @return Le match correspondant à l'identifiant spécifié, ou null si aucun match n'est trouvé.
     */
    public Match getMatch(int idMatch) {
        return matchs.get(idMatch);
    }


    /**
     * Définit le nombre de spectateurs que le terrain peut accueillir.
     *
     * @param nbSpectateur Le nombre de spectateurs que le terrain peut accueillir.
     */
    public void setNbSpectateur(int nbSpectateur) {
        this.nbSpectateur = nbSpectateur;
    }

    /**
     * Définit le nom du terrain.
     *
     * @param nom Le nom du terrain.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit l'identifiant unique du terrain.
     *
     * @param idTerrain L'identifiant unique du terrain.
     */
    public void setIdTerrain(int idTerrain) {
        this.idTerrain = idTerrain;
    }

    /**
     * Définit l'adresse du terrain.
     * @param adresse L'adresse du terrain.
     */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /**
     * Ajoute un match à la liste des matchs sur le terrain.
     *
     * @param match Le match à ajouter.
     */
    public void addMatch(Match match) {
        matchs.put(match.getIdMatch(), match);
    }

    public boolean isDisponible(LocalDate date) {
        for (Match match : matchs.values()) {
            if (match.getDate().equals(date)) {
                return false;
            }
        }
        return true;
    }
}
