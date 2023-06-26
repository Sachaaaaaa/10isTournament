package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.util.Log;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.vue.IHM;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Cette classe contient les données de l'application.
 */
public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<Integer, Tournoi> tournois; // association qualifiée par le nom
    private final Map<Integer, Terrain> terrains;
    private final Map<Integer, Joueur> joueurs;
    private final Map<Integer, Arbitre> arbitres;

    private int idJoueur = 0;
    private int idArbitre = 0;
    private int idTerrain = 0;
    private int counterIdTournoi = 0;


    public GenEvent() {
        this.terrains = new HashMap<>();
        this.joueurs = new HashMap<>();
        this.arbitres = new HashMap<>();
        this.tournois = new HashMap<>();
    }


    //region Getters

    /**
     * Permet d'avoir les terrains enregistrés dans l'application
     *
     * @return liste de terrains
     */
    public ArrayList<Terrain> getTerrains() {
        return new ArrayList<>(terrains.values());
    }

    /**
     * Permet d'avoir un terrain enregistré dans l'application à partir de son id
     *
     * @param idTerrain id du terrain
     * @return terrain
     */
    public Terrain getTerrain(int idTerrain) {
        return terrains.get(idTerrain);
    }

    /**
     * Permet d'avoir les joueurs enregistrés dans l'application
     *
     * @return liste de joueurs
     */
    public ArrayList<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }

    /**
     * Permet d'avoir un joueur enregistré dans l'application à partir de son id
     *
     * @param idJoueur id du joueur
     * @return joueur
     */
    public Joueur getJoueur(int idJoueur) {
        return joueurs.get(idJoueur);
    }

    /**
     * Permet d'avoir les arbitres enregistrés dans l'application
     *
     * @return liste d'arbitres
     */
    public ArrayList<Arbitre> getArbitres() {
        return new ArrayList<>(arbitres.values());
    }

    /**
     * Permet d'avoir un arbitre enregistré dans l'application à partir de son id
     *
     * @param idArbitre id de l'arbitre
     * @return arbitre
     */
    public Arbitre getArbitre(int idArbitre) {
        return arbitres.get(idArbitre);
    }

    /**
     * Permet d'avoir les tournois enregistrés dans l'application
     *
     * @return liste de tournois
     */
    public ArrayList<Tournoi> getTournois() {
        return new ArrayList<>(tournois.values());
    }

    /**
     * Permet d'avoir un tournoi enregistré dans l'application à partir de son id
     *
     * @param idTournoi id du tournoi
     * @return tournoi
     */
    public Tournoi getTournoi(int idTournoi) {
        return tournois.get(idTournoi);
    }

    //endregion

    //region Getters avec filtres

    /**
     * Retourne une liste de joueurs dont le nom contient nomContient et le prénom contient prenomContient
     *
     * @param nomContient    nom contient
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
     *
     * @param nomContient    nom contient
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

    /**
     * Retourne une liste de terrains dont le nom contient nomContient
     *
     * @param nomContient nom contient
     * @return liste de terrains
     */
    public ArrayList<Terrain> getTerrains(String nomContient, String lieuContient) {
        ArrayList<Terrain> terrains = new ArrayList<>();
        for (Terrain terrain : getTerrains()) {
            if (Utils.containsIgnoreCase(terrain.getNom(), nomContient) && Utils.containsIgnoreCase(terrain.getAdresse(), lieuContient)) {
                terrains.add(terrain);
            }
        }
        return terrains;
    }

    //endregion

    //region Add

    /**
     * Crée un tournoi et l'ajoute à la liste des tournois
     *
     * @param nom  nom du tournoi
     * @param lieu lieu du tournoi
     * @param date date du tournoi
     * @return tournoi créé
     */
    public Tournoi creerTournoi(String nom, String lieu, LocalDate date) {
        int id = counterIdTournoi++;
        Tournoi tournoi = new Tournoi(this, nom, lieu, id, date);
        tournois.put(id, tournoi);
        Log.log(Level.INFO, "Tournoi créé : " + nom + " à " + lieu + " le " + date.toString());
        return tournoi;
    }

    /**
     * Crée un tournoi et l'ajoute à la liste des tournois
     *
     * @param info infos du tournoi
     * @return tournoi créé
     */
    public Tournoi creerTournoi(IHM.InfosTournoi info) {
        int id = counterIdTournoi++;
        Tournoi tournoi = new Tournoi(this, info);
        tournois.put(id, tournoi);
        return tournoi;
    }

    /**
     * Crée un match et l'ajoute à la liste des matchs
     *
     * @param tournoi tournoi du match
     * @param joueurA joueur A du match
     * @param joueurB joueur B du match
     * @param etape   étape du match
     * @param date    date du match
     * @param arbitre arbitre du match
     * @param terrain terrain du match
     * @return match créé
     */
    public Match creerMatch(Tournoi tournoi, Joueur joueurA, Joueur joueurB, int etape, LocalDate date, Arbitre arbitre, Terrain terrain) {
        int id = tournoi.getIdTournoi() * 10000 + tournoi.getMatchs().size();
        Match match = new Match(joueurA, joueurB, etape, date, arbitre, terrain, tournoi, id);

        joueurA.addMatch(match);
        joueurB.addMatch(match);
        terrain.addMatch(match);
        arbitre.addMatch(match);
        // tournoi ajoute le match lui même.
        Log.log(Level.INFO, "Match créé : " + joueurA.getNom() + " vs " + joueurB.getNom() + " à " + terrain.getNom() + " le " + date.toString());
        return match;
    }

    public void removeAllMatchs() {

    }

    /**
     * Crée un joueur et l'ajoute à la liste de joueurs
     *
     * @param nom    nom du joueur
     * @param prenom prenom du joueur
     * @param sexe   sexe du joueur
     * @param mail   mail du joueur
     * @return joueur créé
     */
    public Joueur creerJoueur(String nom, String prenom, int sexe, String mail) {
        Joueur joueur = new Joueur(idJoueur, nom, prenom, sexe, mail);
        joueurs.put(idJoueur, joueur);
        idJoueur++;
        Log.log(Level.INFO, "Joueur créé : " + nom + " " + prenom + " " + sexe + " " + mail);
        return joueur;
    }

    /**
     * Crée un joueur et l'ajoute à la liste de joueurs
     *
     * @param nom           nom du joueur
     * @param adresse       adresse du joueur
     * @param nbSpectateurs nombre de spectateurs du terrain
     * @return terrain créé
     */
    public Terrain creerTerrain(String nom, String adresse, int nbSpectateurs) {
        Terrain terrain = new Terrain(idTerrain, nom, adresse, nbSpectateurs);
        terrains.put(terrain.getIdTerrain(), terrain);
        idTerrain++;
        Log.log(Level.INFO, "Terrain créé : " + nom + " " + adresse + " " + nbSpectateurs);
        return terrain;
    }

    /**
     * Crée un arbitre et l'ajoute à la liste des arbitres
     *
     * @param nom    nom de l'arbitre
     * @param prenom prenom de l'arbitre
     * @param mail   mail de l'arbitre
     * @return arbitre créé
     */
    public Arbitre creerArbitre(String nom, String prenom, String mail) {
        Arbitre arbitre = new Arbitre(idArbitre, nom, prenom, mail);
        arbitres.put(idArbitre, arbitre);
        idArbitre++;
        Log.log(Level.INFO, "Arbitre créé : " + nom + " " + prenom + " " + mail);
        return arbitre;
    }
    //endregion

    //region Supp

    /**
     * Supprime un arbitre de la liste des arbitres
     *
     * @param idArbitre id de l'arbitre
     */
    public void removeArbitre(int idArbitre) {
        this.arbitres.remove(idArbitre);
        Log.log(Level.INFO, "Arbitre supprimé : " + idArbitre);
    }

    /**
     * Supprime un joueur de la liste des joueurs
     *
     * @param idJoueur id du joueur
     */
    public void removeJoueur(int idJoueur) {
        this.joueurs.remove(idJoueur);
        Log.log(Level.INFO, "Joueur supprimé : " + idJoueur);
    }

    /**
     * Supprime un terrain de la liste des terrains
     *
     * @param idTerrain id du terrain
     */
    public void removeTerrain(int idTerrain) {
        this.terrains.remove(idTerrain);
        Log.log(Level.INFO, "Terrain supprimé : " + idTerrain);
    }

    /**
     * Supprime un tournoi de la liste des tournois
     *
     * @param idTournoi id du tournoi
     */
    public void removeTounoi(int idTournoi) {
        this.tournois.remove(idTournoi);
        Log.log(Level.INFO, "Tournoi supprimé : " + idTournoi);
    }

    public int getCounterIdTournoi() {
        return counterIdTournoi;
    }
    //endregion
}
