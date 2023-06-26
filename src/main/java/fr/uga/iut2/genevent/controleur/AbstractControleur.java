package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;

/**
 * Classe abstraite pour les contrôleurs.
 * Permet d'avoir une référence à GenEvent et au contrôleur principal.
 */
public abstract class AbstractControleur {
    // region chemins vers les fichiers FXML
    public static final String CHEMIN_MENU_BAR = "/fr/uga/iut2/genevent/vue/menubar.fxml";
    public static final String CHEMIN_HOME_FINAL = "/fr/uga/iut2/genevent/vue/accueil.fxml";
    public static final String CHEMIN_CREER_TOURNOI_ETAPE_1 = "/fr/uga/iut2/genevent/vue/creer-tournoi-etape-1.fxml";
    public static final String CHEMIN_CREER_TOURNOI_ETAPE_2 = "/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml";
    public static final String CHEMIN_CREER_TOURNOI_ETAPE_3 = "/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml";
    public static final String CHEMIN_CREER_TOURNOI_ETAPE_4 = "/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml";
    public static final String CHEMIN_CREER_TOURNOI_ETAPE_5 = "/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml";
    public static final String CHEMIN_LISTE_ARBITRES = "/fr/uga/iut2/genevent/vue/liste-arbitres.fxml";
    public static final String CHEMIN_LISTE_ARBORESCENCE = "/fr/uga/iut2/genevent/vue/arborescence.fxml";
    public static final String CHEMIN_LISTE_JOUEURS = "/fr/uga/iut2/genevent/vue/liste-joueurs.fxml";
    public static final String CHEMIN_LISTE_TERRAINS = "/fr/uga/iut2/genevent/vue/liste-terrains.fxml";
    public static final String CHEMIN_LISTE_TOURNOI = "/fr/uga/iut2/genevent/vue/liste-tournoi.fxml";

    public static final String CHEMIN_PLANNING = "/fr/uga/iut2/genevent/vue/planning.fxml";
    public static final String CHEMIN_POPUP_ARBITRE = "/fr/uga/iut2/genevent/vue/pop-up_modifier_Arbitre.fxml";
    public static final String CHEMIN_POPUP_JOUEUR = "/fr/uga/iut2/genevent/vue/pop-up_modifier_Joueur.fxml";
    public static final String CHEMIN_POPUP_TERRAIN = "/fr/uga/iut2/genevent/vue/pop-up_modifier_Terrain.fxml";
    public static final String CHEMIN_MODIFIER_TOURNOI_MAIN = "/fr/uga/iut2/genevent/vue/modifier-tournoi-main.fxml";
    public static final String CHEMIN_MODIFIER_TOURNOI_JOUEURS = "/fr/uga/iut2/genevent/vue/modifier-tournoi-joueurs.fxml";
    public static final String CHEMIN_MODIFIER_TOURNOI_ARBITRES = "/fr/uga/iut2/genevent/vue/modifier-tournoi-arbitres.fxml";
    public static final String CHEMIN_MODIFIER_TOURNOI_TERRAINS = "/fr/uga/iut2/genevent/vue/modifier-tournoi-terrains.fxml";
//endregion

    private ControleurMenuBar controleurMenuBar;

    //region Getters

    /**
     * Retourne le contrôleur principal.
     *
     * @return le contrôleur principal
     */
    public ControleurMenuBar getControleurMenuBar() {
        return controleurMenuBar;
    }

    /**
     * Retourne l'instance de GenEvent.
     *
     * @return l'instance de GenEvent
     */
    public GenEvent getGenEvent() {
        return controleurMenuBar.getGenEvent();
    }
    //endregion

    /**
     * Initialise le contrôleur.
     *
     * @param controleur le contrôleur principal
     */
    public void init(ControleurMenuBar controleur) {
        this.controleurMenuBar = controleur;
        // Par défaut, désactive la confirmation lors de changement de fenêtre
        this.controleurMenuBar.setConfirmation(false);
    }
}
