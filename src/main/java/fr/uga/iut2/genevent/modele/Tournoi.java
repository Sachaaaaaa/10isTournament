package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
import fr.uga.iut2.genevent.vue.IHM;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

/**
 * Cette classe représente un objet Tournoi.
 */
public class Tournoi implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    public static final long MIN_JOUEUR_TOURNOI = 8;

    private final GenEvent genEvent;

    private String nom;
    private String lieu;

    private int idTournoi;

    private LocalDate date;

    private final Map<Integer, Joueur> joueurs = new HashMap<>();
    private final Map<Integer, Arbitre> arbitres = new HashMap<>();
    private final Map<String, Stock> stocks = new HashMap<>();
    private final Map<Integer, Terrain> terrains = new HashMap<>();

    private final TreeSet<Match> matchs = new TreeSet<>();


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

    public Tournoi(GenEvent event, IHM.InfosTournoi info) {
        this(event, info.nom, info.lieu, 0, info.dateDebut);

        for (Joueur joueur : info.joueurs.values()) {
            this.joueurs.put(joueur.getIdJoueur(), joueur);
        }

        for (Arbitre arbitre : info.arbitres.values()) {
            this.arbitres.put(arbitre.getIdArbitre(), arbitre);
        }

        for (Terrain terrain : info.terrains.values()) {
            this.terrains.put(terrain.getIdTerrain(), terrain);
        }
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
    public ArrayList<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }

    /**
     * Permet de rajouter un joueur au tournoi
     * @param joueur joueur
     */
    public void addJoueur(Joueur joueur) {
        joueurs.put(joueur.getIdJoueur(), joueur);
        joueur.addTournoi(this);
    }

    /**
     * Permet de supprimer un joueur du tournoi
     * @param joueur joueur
     */
    public void removeJoueur(Joueur joueur) {
        joueurs.remove(joueur.getIdJoueur());
        joueur.removeTournoi(this);
    }
    //endregion

    //region Arbitre
    /**
     * Permet de récupérer les arbitres présents dans le tournoi
     * @return liste des arbitres
     */
    public ArrayList<Arbitre> getArbitres() {
        return new ArrayList<>(arbitres.values());
    }

    /**
     * Permet de rajouter un joueur au tournoi
     * @param arbitre arbitre
     */
    public void addArbitre(Arbitre arbitre) {
        arbitres.put(arbitre.getIdArbitre(), arbitre);
        arbitre.ajouterTournoi(this);
    }

    /**
     * Permet de supprimer un arbitre du tournoi
     * @param arbitre arbitre
     */
    public void removeArbitre(Arbitre arbitre) {
        arbitres.remove(arbitre.getIdArbitre());
        arbitre.removeTournoi(this);
    }

//endregion

    //region Stock
    /**
     * Permet de récuperer les différents stocks du tournoi
     * @return liste des stocks
     */
    public ArrayList<Stock> getStocks() {
        return new ArrayList<>(stocks.values());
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
    public ArrayList<Terrain> getTerrains() {
        return new ArrayList<>(terrains.values());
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
    public void removeTerrain(Terrain terrain) {
        terrains.remove(terrain.getIdTerrain());
    }
    //endregion

    //region Match
    /**
     * Permet de récuperer les matchs du tournoi
     * @return liste des matchs
     */
    public TreeSet<Match> getMatchs() {
        return matchs;
    }
    //endregion

    private Match creerMatch(Joueur joueurA, Joueur joueurB, EnumNom etape, LocalDate date, Arbitre arbitre, Terrain terrain) {
        Match match = genEvent.creerMatch(this, joueurA, joueurB, etape, date, arbitre, terrain);
        matchs.add(match);
        return match;
    }


    // region getDispo
    private Terrain getTerrainDispo(LocalDate date, ArrayList<Terrain> terrains) {
        for (Terrain terrain : terrains) {
            if (terrain.isDisponible(date)) {
                return terrain;
            }
        }
        return null;
    }

    private Arbitre getArbitreDispo(LocalDate date, ArrayList<Arbitre> arbitres) {
        for (Arbitre arbitre : arbitres) {
            if (arbitre.isDisponible(date)) {
                return arbitre;
            }
        }
        return null;
    }

    private Joueur getJoueurDispo(LocalDate date, ArrayList<Joueur> joueurs, Joueur except) {
        for (Joueur joueur : joueurs) {
            if (joueur.isDisponible(date) && joueur != except) {
                return joueur;
            }
        }
        return null;
    }

    //endregion

    public void generateMatchs() throws NombreJoueursException, MatchPasFiniException, NombreTerrainsException, NombreArbitresException {
        if (joueurs.size() < MIN_JOUEUR_TOURNOI) {
            throw new NombreJoueursException("Il n'y a pas assez de joueurs pour lancer le tournoi (" + joueurs.size() + "/" + MIN_JOUEUR_TOURNOI + ")");
        }

        if (arbitres.isEmpty()) {
            throw new NombreArbitresException("Il n'y a pas d'arbitres, le tournoi ne peut pas se lancer.");
        }
        if (terrains.isEmpty()) {
            throw new NombreTerrainsException("Il n'y a pas de terrains, le tournoi ne peut pas se lancer.");
        }

        // Match qui seront générés
        ArrayList<Match> matchsGenere = new ArrayList<>();


        // Prends tout les joueurs.
        ArrayList<Joueur> possible = getJoueurs();

        // Retire ceux qui ont perdu un match et en même temps, vérifie si un match n'a pas été joué.
        for (Match match : getMatchs()) {
            if (match.getGagnant() == null) {
                throw new MatchPasFiniException("Impossible de générer une nouvelle étape si celle d'avant n'est pas finie!");
            }

            possible.remove(match.getPerdant());
        }

        if (possible.size() <= 1) {
            throw new NombreJoueursException("Le tournoi est fini, il n'est pas possible de générer des matchs.");
        }

        int numMatchs = (int)(possible.size() / 2);

        EnumNom etape = EnumNom.getNom(possible.size() % 2 == 0 ? numMatchs : numMatchs + 1);


        ArrayList<Terrain> listTerrains = getTerrains();
        ArrayList<Arbitre> listArbitre = getArbitres();

        for (int i = 0; i < numMatchs; i++) {
            LocalDate date = getDate().minusDays(1);

            Terrain terrain = null;
            Arbitre arbitre = null;
            Joueur joueurA = null;
            Joueur joueurB = null;


            while (terrain == null || arbitre == null || joueurA == null || joueurB == null || !joueurA.isDisponible(date) || !joueurB.isDisponible(date)) {
                date = date.plusDays(1);
                terrain = getTerrainDispo(date, listTerrains);
                arbitre = getArbitreDispo(date, listArbitre);
                joueurA = getJoueurDispo(date, possible, null);
                joueurB = getJoueurDispo(date, possible, joueurA);
            }
            possible.remove(joueurA);
            possible.remove(joueurB);

            creerMatch(joueurA, joueurB, etape, date, arbitre, terrain);
        }
    }

}
