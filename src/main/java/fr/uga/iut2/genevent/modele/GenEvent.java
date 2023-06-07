package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;


public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<String, Joueur> joueurs;
    private final Map<String, Tournoi> tournois;
    private final Map<String, Match> matchs;

    public GenEvent() {
        this.joueurs = new HashMap<>();
        this.tournois = new HashMap<>();
        this.matchs = new HashMap<>();
    }

    public boolean ajouteUtilisateur(String email, String nom, String prenom) {
        throw new UnsupportedOperationException("Pas implementé!");
    }

    public Map<String, Tournoi> getTournois() {
        return this.tournois;
    }

    public void nouveauTournoi(String nom, LocalDate dateDebut) {

    }

}
