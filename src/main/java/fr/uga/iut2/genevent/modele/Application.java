package fr.uga.iut2.genevent.modele;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Locale;

public class Application {
    private HashMap<Integer, Arbitre> arbitres;
    private HashMap<Integer, Joueur> joueurs;
    private HashMap<Integer, Tournoi> tournois;
    private HashMap<Integer, Terrain> terrains;

    /**
     * Permet de recuperer la liste des arbitres de l'application
     * @return list des arbitres (HashMap)
     */
    public HashMap<Integer, Arbitre> getArbitres() {
        return arbitres;
    }

    /**
     * Permet d'ajouter un arbitre à la liste des abitres
     * @param arbitre
     */
    public void addArbitres(Arbitre arbitre) {
        this.arbitres.put(arbitre.getIdArbitre(), arbitre);
    }

    /**
     * Permet de supprimer un arbitre de la liste des arbitres
     * @param idArbitre
     */
    public void supprimerArbitre(int idArbitre){
        this.arbitres.remove(idArbitre);
    }

    /**
     * Permet de recuperer la liste des joueurs de l'application
     * @return list des joueurs (HashMap)
     */
    public HashMap<Integer, Joueur> getJoueurs() {
        return joueurs;
    }

    /**
     * Permet d'ajouter un joueur à la liste des joueurs
     * @param joueur
     */
    public void addJoueurs(Joueur joueur) {
        this.joueurs.put(joueur.getIdJoueur(), joueur);
    }

    /**
     * Permet de supprimer un joueur de la liste des joueurs
     * @param idJoueur
     */
    public void supprimerJoueur(int idJoueur){
        this.joueurs.remove(idJoueur);
    }

    /**
     * Permet de recuperer la liste des tournois de l'application
     * @return list des tournois (HashMap)
     */
    public HashMap<Integer, Tournoi> getTournois() {
        return tournois;
    }

    /**
     * Permet d'ajouter un tournois à la liste des tournois
     * @param tournois
     */
    public void addTournois(Tournoi tournois) {
        this.tournois.put(tournois.getIdTournoi(), tournois);
    }

    /**
     * Permet de supprimer un tournois de la liste des tournois
     * @param idTournois
     */
    public void supprimerTournois(int idTournois){
        this.tournois.remove(idTournois);
    }

    /**
     * Permet de recuperer la liste des terrains de l'application
     * @return list des terrains (HashMap)
     */
    public HashMap<Integer, Terrain> getTerrains() {
        return terrains;
    }

    /**
     * Permet d'ajouter un terrain à la liste des terrains
     * @param terrain
     */
    public void addTerrains(Terrain terrain) {
        this.terrains.put(terrain.getIdTerrain(), terrain);
    }

    /**
     * Permet de supprimer un terrain de la liste des terrains
     * @param idTerrain
     */
    public void supprimerTerrain(int idTerrain){
        this.terrains.remove(idTerrain);
    }
}
