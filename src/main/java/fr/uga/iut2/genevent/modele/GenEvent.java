package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.vue.IHM;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;


public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<Integer, Tournoi> tournois = new HashMap<>();  // association qualifiée par le nom
    private final Map<Integer, Terrain> terrains;
    private final Map<Integer, Joueur> joueurs;
    private final Map<Integer, Arbitre> arbitres;

    private int idJoueur = 0;
    private int idArbitre = 0;
    private int idTerrain = 0;
    private int idTournoi = 0;

    public GenEvent() {
        this.terrains = new HashMap<>();
        this.joueurs = new HashMap<>();
        this.arbitres = new HashMap<>();

        // Ajoute un tournoi.
        creerTournoi("Tournoi de tennis", "Grenoble", LocalDate.of(2021, 1, 1));

        creerTournoi("RG", "Grenoble", LocalDate.of(2021, 1, 1));
    }

    public boolean ajouteUtilisateur(String email, String nom, String prenom) {
        throw new UnsupportedOperationException("Pas implementé!");
    }

    //region Getters
    public ArrayList<Terrain> getTerrains() {
        return new ArrayList<>(terrains.values());
    }
    public Terrain getTerrain(int idTerrain) {
        return terrains.get(idTerrain);
    }

    public ArrayList<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }
    public Joueur getJoueur(int idJoueur) {
        return joueurs.get(idJoueur);
    }

    public ArrayList<Arbitre> getArbitres() {
        return new ArrayList<>(arbitres.values());
    }

    public ArrayList<Tournoi> getTournois() {
        return new ArrayList<>(tournois.values());
    }


    //endregion

    //region Getters avec filtres

    /**
     * Retourne une liste de joueurs dont le nom contient nomContient et le prénom contient prenomContient
     * @param nomContient nom contient
     * @param prenomContient prenom contient
     * @return liste de joueurs
     */
    public ArrayList<Joueur> getJoueurs(String nomContient, String prenomContient) {
        ArrayList<Joueur> joueurs = new ArrayList<>();
        for (Joueur joueur : getJoueurs()) {
            if (Utils.containsIgnoreCase(joueur.getNom(), nomContient) && Utils.containsIgnoreCase(joueur.getPrenom(), prenomContient)) {
                joueurs.add(joueur);
            }
        }
        return joueurs;
    }

    /**
     * Retourne une liste d'arbitres dont le nom contient nomContient et le prénom contient prenomContient
     * @param nomContient nom contient
     * @param prenomContient prenom contient
     * @return liste d'arbitres
     */
    public ArrayList<Arbitre> getArbitres(String nomContient, String prenomContient) {
        ArrayList<Arbitre> arbitres = new ArrayList<>();
        for (Arbitre arbitre : getArbitres()) {
            if (Utils.containsIgnoreCase(arbitre.getNom(), nomContient) && Utils.containsIgnoreCase(arbitre.getPrenom(), prenomContient)) {
                arbitres.add(arbitre);
            }
        }
        return arbitres;
    }
    public Arbitre getArbitre(int idArbitre) {
        return arbitres.get(idArbitre);
    }



    /**
     * Retourne une liste de terrains dont le nom contient nomContient
     * @param nomContient nom contient
     * @return liste de terrains
     */
    public ArrayList<Terrain> getTerrains(String nomContient, String lieuContient) {
        ArrayList<Terrain> terrains = new ArrayList<>();
        for (Terrain terrain : getTerrains()) {
            if (Utils.containsIgnoreCase(terrain.getNom(), nomContient)&& Utils.containsIgnoreCase(terrain.getAdresse(), lieuContient)){
                terrains.add(terrain);
            }
        }
        return terrains;
    }

    //endregion

    //region Add
    public Tournoi creerTournoi(String nom, String lieu, LocalDate date) {
        int id = idTournoi++;
        Tournoi tournoi = new Tournoi(this, nom, lieu, id, date);
        tournois.put(id, tournoi);
        return tournoi;
    }

    public Tournoi creerTournoi(IHM.InfosTournoi info) {
        int id = idTournoi++;
        Tournoi tournoi = new Tournoi(this, info);
        tournois.put(id, tournoi);
        return tournoi;
    }

    public Match creerMatch(Tournoi tournoi, Joueur joueurA, Joueur joueurB, int etape, LocalDate date, Arbitre arbitre, Terrain terrain) {
        int id = tournoi.getIdTournoi() * 10000 + tournoi.getMatchs().size();
        Match match = new Match(joueurA, joueurB, etape, date, arbitre, terrain, tournoi, id);

        joueurA.addMatch(match);
        joueurB.addMatch(match);
        terrain.addMatch(match);
        arbitre.addMatch(match);
        // tournoi ajoute le match lui même.

        return match;
    }

    /**
     * Permet de creer un joueur et de l'ajouter à la liste de joueurs
     * @param nom
     * @param prenom
     * @param sexe
     * @param mail
     * @return le joueur en question
     */
    public Joueur creerJoueur(String nom, String prenom, int sexe, String mail) {
        Joueur joueur = new Joueur(idJoueur, nom, prenom, sexe, mail);
        joueurs.put(idJoueur, joueur);
        idJoueur++;
        return joueur;
    }

    public Terrain creerTerrain(String nom, String adresse, int nbSpectateurs) {
        Terrain terrain = new Terrain(idTerrain, nom, adresse ,nbSpectateurs);
        terrains.put(terrain.getIdTerrain(), terrain);
        idTerrain++;
        return terrain;
    }

    /**
     * Création d'un arbitre et ajout de celui-ci à la liste des arbitres
     * @param nom
     * @param prenom
     * @param mail
     * @return l'arbitre en question
     */
    public Arbitre creerArbitre(String nom, String prenom, String mail) {
        Arbitre arbitre = new Arbitre(idArbitre, nom, prenom, mail);
        arbitres.put(idArbitre, arbitre);
        idArbitre++;
        return arbitre;
    }

    //endregion

    //region Supp
    /**
     * Supprime un arbitre de la liste des arbitres
     * @param idArbitre id
     */
    public void supprimerArbitre(int idArbitre){
        this.arbitres.remove(idArbitre);
    }


    /**
     * Supprime un joueur de la liste des joueurs
     * @param idJoueur id
     */
    public void supprimerJoueur(int idJoueur){
        this.joueurs.remove(idJoueur);
    }
    public void supprimetTerrain(int idTerrain){
        this.terrains.remove(idTerrain);
    }

    /**
     * Supprime un tournoi de la liste des tournois
     * @param idTournoi id
     */
    public void supprimerTournoi(Integer idTournoi){
        tournois.remove(idTournoi);
    }

    //endregion
}
