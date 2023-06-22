package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Set;


public abstract class IHM {
    /**
     * Classe conteneur pour les informations saisies à propos d'un
     * {@link fr.uga.iut2.genevent.modele.Utilisateur}.
     *
     * <ul>
     * <li>Tous les attributs sont `public` par commodité d'accès.</li>
     * <li>Tous les attributs sont `final` pour ne pas être modifiables.</li>
     * </ul>
     */
    public static class InfosUtilisateur {
        public final String email;
        public final String nom;
        public final String prenom;

        public InfosUtilisateur(final String email, final String nom, final String prenom) {
            this.email = email;
            this.nom = nom;
            this.prenom = prenom;
        }
    }

    public static class InfosTournoi {
        public final String nom;
        public final String lieu;
        public final LocalDate dateDebut;

        public final HashMap<Integer, Joueur> joueurs;
        public final HashMap<Integer, Arbitre> arbitres;
        public final HashMap<Integer, Terrain> terrains;

        public InfosTournoi(String nom, String lieu, LocalDate dateDebut) {
            this.nom = nom;
            this.lieu = lieu;
            this.dateDebut = dateDebut;

            joueurs = new HashMap<>();
            arbitres = new HashMap<>();
            terrains = new HashMap<>();
        }
    }

    /**
     * Classe conteneur pour les informations saisies pour un nouvel
     * {@link Tournoi}.
     *
     * <ul>
     * <li>Tous les attributs sont `public` par commodité d'accès.</li>
     * <li>Tous les attributs sont `final` pour ne pas être modifiables.</li>
     * </ul>
     */
    public static class InfosNouveauTournoi {
        public final String nom;
        public final LocalDate dateDebut;

        public InfosNouveauTournoi(final String nom, final LocalDate dateDebut) {
            this.nom = nom;
            this.dateDebut = dateDebut;
        }
    }

    /**
     * Rend actif l'interface Humain-machine.
     *
     * L'appel est bloquant : le contrôle est rendu à l'appelant une fois que
     * l'IHM est fermée.
     *
     */
    public abstract void demarrerInteraction();

    /**
     * Affiche un message d'information à l'attention de l'utilisa·teur/trice.
     *
     * @param msg Le message à afficher.
     *
     * @param succes true si le message informe d'une opération réussie, false
     *     sinon.
     */
    public abstract void informerUtilisateur(final String msg, final boolean succes);

    /**
     * Récupère les informations à propos d'un
     * {@link fr.uga.iut2.genevent.modele.Utilisateur}.
     *
     */
    public abstract void saisirUtilisateur();

    /**
     * Récupère les informations nécessaires à la création d'un nouveau
     * {@link Tournoi}.
     *
     * @param nomsExistants L'ensemble des noms d'évenements qui ne sont plus
     *     disponibles.
     *
     */
    public abstract void saisirNouveauTournoi(final Set<String> nomsExistants);
}
