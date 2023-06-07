package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;


public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<Integer, Tournoi> tournois;  // association qualifiée par le nom
    private final Map<Integer, Terrain> terrains;
    private final Map<Integer, Joueur> joueurs;
    private final Map<Integer, Arbitre> arbitres;

    public GenEvent() {
        this.terrains = new HashMap<>();
        this.joueurs = new HashMap<>();
        this.arbitres = new HashMap<>();
        this.tournois = new HashMap<>();
    }

    public boolean ajouteUtilisateur(String email, String nom, String prenom) {
        throw new UnsupportedOperationException("Pas implementé!");
    }


    //region Getters
    public ArrayList<Terrain> getTerrains() {
        return new ArrayList<>(terrains.values());
    }

    public ArrayList<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }

    public ArrayList<Arbitre> getArbitres() {
        return new ArrayList<>(arbitres.values());
    }




    public Tournoi creerTournoi(String nom, String lieu, LocalDate date) {
        int id = tournois.size(); // Pas super mais fonctionne pour l'instant.

        Tournoi tournoi = new Tournoi(this, nom, lieu, id, date);

        return tournoi;
    }

    //region Add
    public void addTerrain(Terrain terrain) {
        terrains.put(terrain.getIdTerrain(), terrain);
    }

    /**
     * Permet d'ajouter un arbitre à la liste des abitres
     * @param arbitre
     */
    public void addArbitres(Arbitre arbitre) {
        this.arbitres.put(arbitre.getIdArbitre(), arbitre);
    }

    //endregion

    //region Supp
    /**
     * Permet de supprimer un arbitre de la liste des arbitres
     * @param idArbitre
     */
    public void supprimerArbitre(int idArbitre){
        this.arbitres.remove(idArbitre);
    }


    /**
     * Permet de supprimer un joueur de la liste des joueurs
     * @param idJoueur
     */
    public void supprimerJoueur(int idJoueur){
        this.joueurs.remove(idJoueur);
    }

    public void supprimerTournoi(Integer idTournoi){
        tournois.remove(idTournoi);
    }

    //endregion
}
