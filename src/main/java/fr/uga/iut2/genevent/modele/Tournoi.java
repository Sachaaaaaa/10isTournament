package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Tournoi implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    private final String nom;
    private final String lieu;

    private final int idTournoi;

    private LocalDate date;

    private final Map<Integer, Joueur> joueurs;
    private final Map<Integer, Arbitre> arbitres;
    private final Map<String, Stock> stocks;
    private final Map<Integer, Terrain> terrains;

    private final ArrayList<Match> matchs;




    // Invariant de classe : !dateDebut.isAfter(dateFin)
    //     On utilise la négation ici pour exprimer (dateDebut <= dateFin), ce
    //     qui est équivalent à !(dateDebut > dateFin).
    public static Tournoi initialiseTournoi(GenEvent genevent, String nom, LocalDate dateDebut, LocalDate dateFin, Utilisateur admin) {
        Tournoi tournoi = new Tournoi(genevent, nom, dateDebut, dateFin);
        return tournoi;
    }


    public Tournoi(String nom, String lieu, int idTournoi, LocalDate date) {
        this.nom = nom;
        this.lieu = lieu;
        this.idTournoi = idTournoi;
        this.date = date;
        joueurs = new HashMap<>();
        arbitres = new HashMap<>();
        stocks = new HashMap<>();
        terrains = new HashMap<>();
        matchs = new ArrayList<>();
    }


    public Map<Integer, Joueur> getJoueurs() {
        return joueurs;
    }

}
