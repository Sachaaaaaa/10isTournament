package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;


public class Tournoi implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    private final GenEvent genevent;

    private final String nom;
    private final String lieu;

    private LocalDate date;

    private final Map<String, Joueur> joueurs;
    private final Map<String, Arbitre> arbitres;
    private final Map<String, Stock> stocks;
    private final Map<Integer, Terrain> terrains;




    // Invariant de classe : !dateDebut.isAfter(dateFin)
    //     On utilise la négation ici pour exprimer (dateDebut <= dateFin), ce
    //     qui est équivalent à !(dateDebut > dateFin).



    public Tournoi(GenEvent genevent, String nom, LocalDate dateDebut, LocalDate dateFin) {

    }


}
