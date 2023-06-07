package fr.uga.iut2.genevent.modele;

public class Match {
    private Joueur gagnant= null;
    private Joueur joueurA;
    private Joueur joueurB;

    private Enumnom nom;

    private String date;

    private int idMatch;

    private Arbitre arbitre;


    /**
     * Constructeur de la classe Match
     * @param joueurA joueur A du match
     * @param joueurB joueur A du match
     * @param nom nom du tournoi ex: final, demi-final, etc...
     * @param date date du tournoi ex: 10/11/2018
     * @param arbitre arbitre du tournoi
     */
    Match(Joueur joueurA, Joueur joueurB, Enumnom nom, String date, Arbitre arbitre){
        setJoueurA(joueurA);
        setJoueurB(joueurB);
        setNom(nom);
        setDate(date);
        setArbitre(arbitre);
    }

    public Joueur getGagnant() {
        return gagnant;
    }

    public void setGagnant(Joueur gagnant) {
        this.gagnant = gagnant;
    }

    public Joueur getJoueurA() {
        return joueurA;
    }

    public void setJoueurA(Joueur joueurA) {
        this.joueurA = joueurA;
    }

    public Enumnom getNom() {
        return nom;
    }

    public void setNom(Enumnom nom) {
        this.nom = nom;
    }

    public Joueur getJoueurB() {
        return joueurB;
    }

    public void setJoueurB(Joueur joueurB) {
        this.joueurB = joueurB;
    }

    public int getIdMatch() {
        return idMatch;
    }

    public void setIdMatch(int idMatch) {
        this.idMatch = idMatch;
    }

    public Arbitre getArbitre() {
        return arbitre;
    }

    public void setArbitre(Arbitre arbitre) {
        this.arbitre = arbitre;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
