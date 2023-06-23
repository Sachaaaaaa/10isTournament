package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public class Match implements Comparable<Match>, Serializable {
    private static final long serialVersionUID = 1L;
    private Joueur joueurA;
    private Joueur joueurB;

    private int[] score;

    private int etape;

    private LocalDate date;

    private int idMatch;

    private Arbitre arbitre;

    private Terrain terrain;

    private Tournoi tournoi;

    /**
     * Constructeur de la classe Match
     * @param joueurA joueur A du match
     * @param joueurB joueur A du match
     * @param nom nom du tournoi ex: final, demi-final, etc...
     * @param date date du tournoi ex: 10/11/2018
     * @param arbitre arbitre du tournoi
     */
    public Match(Joueur joueurA, Joueur joueurB, EnumNom nom, LocalDate date, Arbitre arbitre, Terrain terrain, Tournoi tournoi, int idMatch){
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
    public Match(Joueur joueurA, Joueur joueurB, int etape, LocalDate date, Arbitre arbitre, Terrain terrain, Tournoi tournoi, int idMatch){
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


    // Gagnant

    /**
     * Getter de gagnant
     * @return le gagnant du match, initalisé a null de base
     */
    public Joueur getGagnant() {
        if (score[0] == -1) {
            return null;
        }

        return score[0] > score[1] ? joueurA : joueurB;
    }

    public Joueur getPerdant() {
        if (score[0] == -1) {
            return null;
        }

        return score[0] > score[1] ? joueurB : joueurA;

    }

    // JoueurA

    /**
     * Getter de JoueurA
     * @return le joueurA du Match
     */
    public Joueur getJoueurA() {
        return joueurA;
    }

    /**
     * Getter de JoueurA
     * @param joueurA le joueurA du Match
     */
    public void setJoueurA(Joueur joueurA) {
        this.joueurA = joueurA;
    }

    // nom

    /**
     * Getter du nom du Match
     * @return le nom du Match ex: final, demi-final, etc...
     */
    public EnumNom getEtape() {
        return EnumNom.getNom(etape);
    }

    public int getEtapeInt() {
        return etape;
    }

    /**
     * Setter du nom du Match
     * @param etape nom a définir au Match ex: final, demi-final, etc...
     */
    public void setEtape(EnumNom etape) {
        this.etape = etape.ordinal();
    }

    public void setEtape(int etape) {
        this.etape = etape;
    }

    // JoueurB

    /**
     * Getter de JoueurB
     * @return le joueurB du Match
     */
    public Joueur getJoueurB() {
        return joueurB;
    }

    /**
     * Setter de JoueurB
     * @param joueurB joueur a définir comme joueurB du Match
     */
    public void setJoueurB(Joueur joueurB) {
        this.joueurB = joueurB;
    }

    // idMatch

    /**
     * Getter de l'id du match
     * @return l'id du Match, valeur unique, généré aléatoirement
     */
    public int getIdMatch() {
        return idMatch;
    }

    /**
     * Setter de l'id du Match, valeur unique, généré aléatoirement
     */
    public void setIdMatch(int idMatch) {
        this.idMatch = idMatch;
    }

    // arbitre

    /**
     * Getter de arbitre
     * @return l'arbitre du Match
     */
    public Arbitre getArbitre() {
        return arbitre;
    }

    /**
     * Setter de arbitre
     * @param arbitre arbitre du Match
     */
    public void setArbitre(Arbitre arbitre) {
        this.arbitre = arbitre;
    }

    // date


    /**
     * Getter de date
     * @return la date du Match
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Setter de date
     * @param date date du Match
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    // terrain

    /**
     * Getter du terrain
     * @return le terrain du Match
     */
    public Terrain getTerrain() {
        return terrain;
    }

    /**
     * Setter du Terrain
     * @param terrain terrain du Match
     */
    public void setTerrain(Terrain terrain) {
        this.terrain = terrain;
    }

    // tournoi

    /**
     * Getter du tournoi
     * @return le tournoi dans lequel a lieu le Match
     */
    public Tournoi getTournoi() {
        return tournoi;
    }

    /**
     * Setter du tournoi
     * @param tournoi tournoi dans lequel a lieu le tournoi
     */
    public void setTournoi(Tournoi tournoi) {
        this.tournoi = tournoi;
    }

    public void setScore(int scoreJoueurA, int scoreJoueurB) {
        score[0] = scoreJoueurA;
        score[1] = scoreJoueurB;
    }

    public int[] getScore() {
        return score;
    }

    @Override
    public int compareTo(Match o) {
        int comp = this.date.compareTo(o.date);
        if (comp != 0) return comp;
        return Integer.compare(this.idMatch, o.idMatch);
    }

}
