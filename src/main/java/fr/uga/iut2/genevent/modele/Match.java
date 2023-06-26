package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Représente un Match
 */
public class Match implements Comparable<Match>, Serializable {
    private static final long serialVersionUID = 1L;
    private Joueur joueurA;
    private Joueur joueurB;

    private final int[] score;

    private int etape;

    private LocalDate date;

    private int idMatch;

    private Arbitre arbitre;

    private Terrain terrain;

    private Tournoi tournoi;

    /**
     * Constructeur de la classe Match
     *
     * @param joueurA joueur A du match
     * @param joueurB joueur A du match
     * @param nom     nom du tournoi ex: finale, demie-finale, etc...
     * @param date    date du tournoi ex: 10/11/2018
     * @param arbitre arbitre du tournoi
     */
    public Match(Joueur joueurA, Joueur joueurB, EnumEtape nom, LocalDate date, Arbitre arbitre, Terrain terrain, Tournoi tournoi, int idMatch) {
        setJoueurA(joueurA);
        setJoueurB(joueurB);
        setEtape(nom);
        setDate(date);
        setArbitre(arbitre);
        setTerrain(terrain);
        setTournoi(tournoi);
        setIdMatch(idMatch);

        score = new int[2];
        score[0] = -1;
        score[1] = -1;
    }

    /**
     * Constructeur de la classe Match
     *
     * @param joueurA joueur A du match
     * @param joueurB joueur A du match
     * @param etape   etape du tournoi ex: finale, demie-finale, etc...
     * @param date    date du tournoi ex: 10/11/2018
     * @param arbitre arbitre du tournoi
     * @param terrain terrain du tournoi
     * @param tournoi tournoi du match
     * @param idMatch id du match
     */
    public Match(Joueur joueurA, Joueur joueurB, int etape, LocalDate date, Arbitre arbitre, Terrain terrain, Tournoi tournoi, int idMatch) {
        setJoueurA(joueurA);
        setJoueurB(joueurB);
        setEtape(etape);
        setDate(date);
        setArbitre(arbitre);
        setTerrain(terrain);
        setTournoi(tournoi);
        setIdMatch(idMatch);

        score = new int[2];
        score[0] = -1;
        score[1] = -1;
    }

    //region Getters

    /**
     * Permet d'obtenir l'id du Match
     *
     * @return l'id du Match
     */
    public int getIdMatch() {
        return idMatch;
    }

    /**
     * Permet d'obtenir le joueurA
     *
     * @return le joueurA du Match
     */
    public Joueur getJoueurA() {
        return joueurA;
    }

    /**
     * Permet d'obtenir le joueurB
     *
     * @return le joueurB du Match
     */
    public Joueur getJoueurB() {
        return joueurB;
    }

    /**
     * Permet d'obtenir l'étape du Match
     *
     * @return l'étape du Match ex : finale, demie-finale, etc...
     */
    public EnumEtape getEtape() {
        return EnumEtape.getNom(etape);
    }

    /**
     * Permet d'obtenir l'entier correspondant à l'étape du Match
     *
     * @return int correspondant a l'étape du Match ex : finale, demie-finale, etc...
     */
    public int getEtapeInt() {
        return etape;
    }

    /**
     * Permet d'obtenir la date du Match
     *
     * @return la date du Match
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Permet d'obtenir l'arbitre du Match
     *
     * @return l'arbitre du Match
     */
    public Arbitre getArbitre() {
        return arbitre;
    }

    /**
     * Permet d'obtenir le terrain du Match
     *
     * @return le terrain du Match
     */
    public Terrain getTerrain() {
        return terrain;
    }

    /**
     * Permet d'obtenir le tournoi du Match
     *
     * @return le tournoi dans lequel a lieu le Match
     */
    public Tournoi getTournoi() {
        return tournoi;
    }


    /**
     * Permet de retourner le gagnant du match
     *
     * @return le gagnant du match, initialisé a null de base
     */
    public Joueur getGagnant() {
        if (score[0] == -1) {
            return null;
        }

        return score[0] > score[1] ? joueurA : joueurB;
    }

    /**
     * Permet de retourner le perdant du match
     *
     * @return le perdant du match, initialisé a null de base
     */
    public Joueur getPerdant() {
        if (score[0] == -1) {
            return null;
        }

        return score[0] > score[1] ? joueurB : joueurA;

    }

    /**
     * Permet d'obtenir le score du Match
     *
     * @return le score du Match
     */
    public int[] getScore() {
        return score;
    }

    //endregion

    //region Setters

    /**
     * Permet de modifier le joueurA
     *
     * @param joueurA le joueurA du Match
     */
    public void setJoueurA(Joueur joueurA) {
        this.joueurA = joueurA;
    }

    /**
     * Permet de modifier le joueurB
     *
     * @param joueurB le joueurB du Match
     */
    public void setJoueurB(Joueur joueurB) {
        this.joueurB = joueurB;
    }

    /**
     * Permet de modifier l'étape du Match
     *
     * @param etape étape du Match ex : finale, demie-finale, etc...
     */
    public void setEtape(EnumEtape etape) {
        this.etape = etape.ordinal();
    }

    /**
     * Permet de modifier l'étape du Match
     *
     * @param etape int correspondant a l'étape du Match ex : finale, demie-finale, etc...
     */
    public void setEtape(int etape) {
        this.etape = etape;
    }

    /**
     * Permet de modifier la date du Match
     *
     * @param date date du Match
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Permet de modifier l'arbitre du Match
     *
     * @param arbitre arbitre du Match
     */
    public void setArbitre(Arbitre arbitre) {
        this.arbitre = arbitre;
    }

    /**
     * Permet de modifier le terrain du Match
     *
     * @param terrain terrain du Match
     */
    public void setTerrain(Terrain terrain) {
        this.terrain = terrain;
    }

    /**
     * Permet de modifier le tournoi du Match
     *
     * @param tournoi tournoi dans lequel a lieu le tournoi
     */
    public void setTournoi(Tournoi tournoi) {
        this.tournoi = tournoi;
    }

    /**
     * Permet de modifier le score du Match
     *
     * @param scoreJoueurA score du joueurA
     * @param scoreJoueurB score du joueurB
     */
    public void setScore(int scoreJoueurA, int scoreJoueurB) {
        score[0] = scoreJoueurA;
        score[1] = scoreJoueurB;
    }

    /**
     * Permet de modifier l'id du Match
     */
    public void setIdMatch(int idMatch) {
        this.idMatch = idMatch;
    }

    //endregion


    @Override
    public int compareTo(Match o) {
        int comp = this.date.compareTo(o.date);
        if (comp != 0) return comp;
        return Integer.compare(this.idMatch, o.idMatch);
    }
}
