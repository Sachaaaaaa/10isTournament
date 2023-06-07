package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;


public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<String, Utilisateur> utilisateurs;  // association qualifiée par l'email
    private final Map<String, Tournoi> tournois;  // association qualifiée par le nom

    public GenEvent() {
        this.utilisateurs = new HashMap<>();
        this.tournois = new HashMap<>();
    }

    public boolean ajouteUtilisateur(String email, String nom, String prenom) {
        if (this.utilisateurs.containsKey(email)) {
            return false;
        } else {
            this.utilisateurs.put(email, new Utilisateur(email, nom, prenom));
            return true;
        }
    }

    public Map<String, Tournoi> getTournois() {
        return this.tournois;
    }

    public void nouveauTournoi(String nom, LocalDate dateDebut, LocalDate dateFin, String adminEmail) {
        assert !this.tournois.containsKey(nom);
        assert this.utilisateurs.containsKey(adminEmail);
        Utilisateur admin = this.utilisateurs.get(adminEmail);
        Tournoi tournoi = Tournoi.initialiseTournoi(this, nom, dateDebut, dateFin, admin);
        this.tournois.put(nom, tournoi);
    }

}
