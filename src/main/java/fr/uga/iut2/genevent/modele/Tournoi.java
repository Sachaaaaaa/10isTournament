package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Cette classe représente un objet Tournoi.
 */
public class Tournoi implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    private final GenEvent genEvent;

    private String nom;
    private String lieu;

    private int idTournoi;

    private LocalDate date;

    private final Map<Integer, Joueur> joueurs = new HashMap<>();
    private final Map<Integer, Arbitre> arbitres = new HashMap<>();
    private final Map<String, Stock> stocks = new HashMap<>();
    private final Map<Integer, Terrain> terrains = new HashMap<>();

    private final ArrayList<Match> matchs = new ArrayList<>();



    public static Tournoi initialiseTournoi(GenEvent genevent, String nom, LocalDate dateDebut, LocalDate dateFin, Utilisateur admin) {
        //Tournoi tournoi = new Tournoi(genevent, nom, dateDebut, dateFin);
        //return tournoi;

        return null;
    }

    /**
     * Créer un objet Tournoi avec les valeurs données
     * @param nom nom
     * @param lieu lieu
     * @param idTournoi id tournoi
     * @param date date
     */
    public Tournoi(GenEvent genEvent, String nom, String lieu, int idTournoi, LocalDate date) {
        this.genEvent = genEvent;
        setNom(nom);
        setLieu(lieu);
        setIdTournoi(idTournoi);
        setDate(date);
    }

    //region Tournoi

    /**
     * Permet de récupérer le nom du tournoi
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet de set le nom du tournoi
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Permet de récupérer l'id du tournoi
     * @return id du tournoi
     */
    public int getIdTournoi() {
        return idTournoi;
    }

    /**
     * Permet de set l'id du tournoi
     * @param idTournoi id du tournoi
     */
    public void setIdTournoi(int idTournoi) {
        this.idTournoi = idTournoi;
    }

    /**
     * Permet de récupérer le lieu du tournoi
     * @return lieu
     */
    public String getLieu() {
        return lieu;
    }

    /**
     * Permet de set le lieu du tournoi
     * @param lieu lieu
     */
    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    /**
     * Permet de récupérer la date du tournoi
     * @return date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Permet de set la date du tournoi
     * @param date date
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }
    //endregion

    //region Joueur
    /**
     * Permet de récuperer les joueurs présent dans le tournoi
     * @return liste des joueurs
     */
    public Map<Integer, Joueur> getJoueurs() {
        return joueurs;
    }

    /**
     * Permet de rajouter un joueur au tournoi
     * @param joueur joueur
     */
    public void addJoueur(Joueur joueur) {
        joueurs.put(joueur.getIdJoueur(), joueur);
    }

    /**
     * Permet de supprimer un joueur du tournoi
     * @param joueur joueur
     */
    public void supprimerJoueur(Joueur joueur) {
        joueurs.remove(joueur.getIdJoueur());
    }
    //endregion

    //region Arbitre
    /**
     * Permet de récupérer les arbitres présents dans le tournoi
     * @return liste des arbitres
     */
    public Map<Integer, Arbitre> getArbitres() {
        return arbitres;
    }

    /**
     * Permet de rajouter un joueur au tournoi
     * @param arbitre arbitre
     */
    public void addArbitre(Arbitre arbitre) {
        arbitres.put(arbitre.getIdArbitre(), arbitre);
    }

    /**
     * Permet de supprimer un arbitre du tournoi
     * @param arbitre arbitre
     */
    public void supprimerArbitre(Arbitre arbitre) {
        arbitres.remove(arbitre.getIdArbitre());
    }
    //endregion

    //region Stock
    /**
     * Permet de récuperer les différents stocks du tournoi
     * @return liste des stocks
     */
    public Map<String, Stock> getStocks() {
        return stocks;
    }

    /**
     * Permet de rajouter un stock au tournoi
     * @param stock stock
     */
    public void addStock(Stock stock) {
        stocks.put(stock.getNom(), stock);
    }

    /**
     * Permet de supprimer un stock du tournoi
     * @param stock stock
     */
    public void supprimerStock(Stock stock) {
        stocks.remove(stock.getNom());
    }
    //endregion

    //region Terrain
    /**
     * Permet de récupérer les terrains du tournoi
     * @return liste des terrains
     */
    public Map<Integer, Terrain> getTerrains() {
        return terrains;
    }

    /**
     * Permet de rajouter un terrain au tournoi
     * @param terrain terrain
     */
    public void addTerrain(Terrain terrain) {
        terrains.put(terrain.getIdTerrain(), terrain);
    }

    /**
     * Permet de supprimer un terrain du tournoi
     * @param terrain terrain
     */
    public void supprimerTerrain(Terrain terrain) {
        terrains.remove(terrain.getIdTerrain());
    }
    //endregion

    //region Match
    /**
     * Permet de récuperer les matchs du tournoi
     * @return liste des matchs
     */
    public ArrayList<Match> getMatchs() {
        return matchs;
    }
    //TODO generateMatch();
    //endregion

}
