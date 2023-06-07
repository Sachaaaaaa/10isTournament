package fr.uga.iut2.genevent.modele;

/**
 * Cette classe représente un objet Terrain qui contient des informations sur un terrain de jeu.
 */
public class Terrain {
    private int nbSpectateur; // nombre de spectateur pouvant être accueilli sur le terrain
    private String nom; // nom du terrain
    private int idTerrain; // identifiant du terrain
    private Match match; // Match qui se déroule dur le terrain

    /**
     * Constructeur de la classe Terrain.
     *
     * @param nbSpectateur Le nombre de spectateurs que le terrain peut accueillir.
     * @param nom          Le nom du terrain.
     * @param idTerrain    L'identifiant unique du terrain.
     */
    public Terrain(int nbSpectateur, String nom, int idTerrain){
        setNbSpectateur(nbSpectateur);
        setNom(nom);
        setIdTerrain(idTerrain);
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
     * Retourne le match associé au terrain.
     *
     * @return Le match associé au terrain.
     */
    public Match getMatch() {
        return match;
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
     * Définit le match associé au terrain.
     *
     * @param match Le match associé au terrain.
     */
    public void setMatch(Match match) {
        this.match = match;
    }
}
