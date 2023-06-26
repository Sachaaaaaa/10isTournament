package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.*;
import fr.uga.iut2.genevent.vue.IHM;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * Représente un tournoi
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
    private final Map<Integer, Terrain> terrains = new HashMap<>();

    private final TreeSet<Match> matchs = new TreeSet<>();


    /**
     * Constructeur de la classe Tournoi
     *
     * @param nom       nom du tournoi
     * @param lieu      lieu du tournoi
     * @param idTournoi id du tournoi
     * @param date      date du tournoi
     */
    public Tournoi(GenEvent genEvent, String nom, String lieu, int idTournoi, LocalDate date) {
        this.genEvent = genEvent;
        setNom(nom);
        setLieu(lieu);
        setIdTournoi(idTournoi);
        setDate(date);
    }

    /**
     * Constructeur de la classe Tournoi
     *
     * @param event genEvent
     * @param info  infos du tournoi
     */
    public Tournoi(GenEvent event, IHM.InfosTournoi info) {
        this(event, info.nom, info.lieu, event.getCounterIdTournoi(), info.dateDebut);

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

    //region Getters

    /**
     * Permet d'obtenir le nom du tournoi
     *
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet d'obtenir le lieu du tournoi
     *
     * @return lieu
     */
    public String getLieu() {
        return lieu;
    }

    /**
     * Permet d'obtenir l'id du tournoi
     *
     * @return id du tournoi
     */
    public int getIdTournoi() {
        return idTournoi;
    }

    /**
     * Permet d'obtenir la date du tournoi
     *
     * @return date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Permet d'obtenir les terrains du tournoi
     *
     * @return liste des terrains
     */
    public ArrayList<Terrain> getTerrains() {
        return new ArrayList<>(terrains.values());
    }

    /**
     * Permet d'obtenir les joueurs présent dans le tournoi
     *
     * @return liste des joueurs
     */
    public ArrayList<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }

    /**
     * Permet d'obtenir les arbitres présents dans le tournoi
     *
     * @return liste des arbitres
     */
    public ArrayList<Arbitre> getArbitres() {
        return new ArrayList<>(arbitres.values());
    }

    /**
     * Permet d'obtenir les matchs du tournoi
     *
     * @return liste des matchs
     */
    public TreeSet<Match> getMatchs() {
        return matchs;
    }

    /**
     * Permet d'enlever tous les matchs du tournois
     */
    public void removeAllMatchs() {
        for (Match m : matchs) {
            m.getTerrain().removeMatch(m);
            m.getArbitre().removeMatch(m);
            m.getJoueurA().removeMatch(m);
            m.getJoueurB().removeMatch(m);
        }
        matchs.clear();
    }

    /**
     * Permet de savoir si un terrain est disponible à une date donnée
     *
     * @param date     date
     * @param terrains terrains
     * @return un terrain si il est disponible, null sinon
     */
    private Terrain getTerrainDispo(LocalDate date, ArrayList<Terrain> terrains) {
        for (Terrain terrain : terrains) {
            if (terrain.isDisponible(date)) {
                return terrain;
            }
        }
        return null;
    }

    /**
     * Permet de savoir si un arbitre est disponible à une date donnée
     *
     * @param date     date
     * @param arbitres arbitres
     * @return un arbitre si il est disponible, null sinon
     */
    private Arbitre getArbitreDispo(LocalDate date, ArrayList<Arbitre> arbitres) {
        for (Arbitre arbitre : arbitres) {
            if (arbitre.isDisponible(date)) {
                return arbitre;
            }
        }
        return null;
    }

    /**
     * Permet de savoir si un joueur est disponible à une date donnée
     *
     * @param date    date
     * @param joueurs joueurs
     * @param except  joueur à ne pas prendre en compte
     * @return un joueur s'il est disponible, null sinon
     */
    private Joueur getJoueurDispo(LocalDate date, ArrayList<Joueur> joueurs, Joueur except) {
        for (Joueur joueur : joueurs) {
            if (joueur.isDisponible(date) && joueur != except) {
                return joueur;
            }
        }
        return null;
    }

    /**
     * Permet d'obtenir les matchs par étape
     *
     * @return matchs par étape
     */
    public HashMap<Integer, TreeSet<Match>> getMatchsParEtape() {
        HashMap<Integer, TreeSet<Match>> matchsParEtape = new HashMap<>();

        for (Match match : getMatchs()) {
            if (!matchsParEtape.containsKey(match.getEtapeInt())) {
                matchsParEtape.put(match.getEtapeInt(), new TreeSet<>());
            }

            matchsParEtape.get(match.getEtapeInt()).add(match);
        }

        return matchsParEtape;
    }

    //endregion

    //region Setters

    /**
     * Permet de modifier le nom du tournoi
     *
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Permet de modifier le lieu du tournoi
     *
     * @param lieu lieu
     */
    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    /**
     * Permet de modifier l'id du tournoi
     *
     * @param idTournoi id
     */
    public void setIdTournoi(int idTournoi) {
        this.idTournoi = idTournoi;
    }

    /**
     * Permet de modifier la date du tournoi
     *
     * @param date date
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    //endregion

    //region Add

    /**
     * Permet d'ajouter un joueur au tournoi
     *
     * @param joueur joueur
     */
    public void addJoueur(Joueur joueur) {
        joueurs.put(joueur.getIdJoueur(), joueur);
    }

    /**
     * Permet d'ajouter un joueur au tournoi
     *
     * @param arbitre arbitre
     */
    public void addArbitre(Arbitre arbitre) {
        arbitres.put(arbitre.getIdArbitre(), arbitre);
    }

    /**
     * Permet d'ajouter un terrain au tournoi
     *
     * @param terrain terrain
     */
    public void addTerrain(Terrain terrain) {
        terrains.put(terrain.getIdTerrain(), terrain);
    }
    //endregion

    //region Remove

    /**
     * Permet de supprimer un joueur du tournoi
     *
     * @param idJoueur id du joueur
     */
    public void removeJoueur(int idJoueur) {
        Joueur joueur = joueurs.get(idJoueur);

        joueurs.remove(idJoueur);
    }

    /**
     * Permet de supprimer un arbitre du tournoi
     *
     * @param idArbitre id de l'arbitre
     */
    public void removeArbitre(int idArbitre) {
        Arbitre arbitre = arbitres.get(idArbitre);

        arbitres.remove(idArbitre);
    }


    /**
     * Permet de supprimer un terrain du tournoi
     *
     * @param idTerrain id du terrain
     */
    public void removeTerrain(int idTerrain) {
        terrains.remove(idTerrain);
    }
    //endregion


    /**
     * Permet de créer un match et de l'ajouter à la liste des matchs
     *
     * @param joueurA joueur A
     * @param joueurB joueur B
     * @param etape   étape
     * @param date    date
     * @param arbitre arbitre
     * @param terrain terrain
     * @return le match créé
     */
    public Match creerMatch(Joueur joueurA, Joueur joueurB, int etape, LocalDate date, Arbitre arbitre, Terrain terrain) {
        Match match = genEvent.creerMatch(this, joueurA, joueurB, etape, date, arbitre, terrain);
        matchs.add(match);
        return match;
    }

    /**
     * Permet de générer les matchs du tournoi
     *
     * @throws NombreJoueursException  s'il n'y a pas assez de joueurs
     * @throws MatchPasFiniException   si un match n'est pas fini
     * @throws NombreTerrainsException s'il n'y a pas assez de terrains
     * @throws NombreArbitresException s'il n'y a pas assez d'arbitres
     */
    public TreeSet<Match> generateMatchs() throws NombreJoueursException, MatchPasFiniException, NombreTerrainsException, NombreArbitresException, TournoiFiniException {
        if (joueurs.size() < MIN_JOUEUR_TOURNOI) {
            throw new NombreJoueursException("Il n'y a pas assez de joueurs pour lancer le tournoi (" + joueurs.size() + "/" + MIN_JOUEUR_TOURNOI + ")");
        }

        if (arbitres.isEmpty()) {
            throw new NombreArbitresException("Il n'y a pas d'arbitres, le tournoi ne peut pas se lancer.");
        }
        if (terrains.isEmpty()) {
            throw new NombreTerrainsException("Il n'y a pas de terrains, le tournoi ne peut pas se lancer.");
        }

        TreeSet<Match> matchs = new TreeSet<>();

        // Prends tous les joueurs.
        ArrayList<Joueur> possible = getJoueurs();

        // Retire ceux qui ont perdu un match et en même temps, vérifie si un match n'a pas été joué.
        for (Match match : getMatchs()) {
            if (match.getGagnant() == null) {
                throw new MatchPasFiniException("Impossible de générer une nouvelle étape si celle d'avant n'est pas finie!");
            }

            possible.remove(match.getPerdant());
        }

        if (possible.size() <= 1) {
            throw new TournoiFiniException("Le tournoi est fini, il n'est pas possible de générer des matchs.");
        }

        int numMatchs = possible.size() / 2;

        // TODO Ne fonctionne plus pour trouver l'étape correspondante. (EnumEtape -> comparaison "entre x et y" et pas "égale à")
        int etape = possible.size() % 2 == 0 ? numMatchs : numMatchs + 1;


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

            matchs.add(creerMatch(joueurA, joueurB, etape, date, arbitre, terrain));
        }

        return matchs;
    }

}
