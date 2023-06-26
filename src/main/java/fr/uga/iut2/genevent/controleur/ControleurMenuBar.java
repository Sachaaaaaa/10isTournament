package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.util.PropsUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;

import java.io.IOException;

import static fr.uga.iut2.genevent.controleur.AbstractControleur.*;

/**
 * Contrôleur de la vue MenuBar
 */

public class ControleurMenuBar {
    private FXMLLoader loader;

    //region Boutons de navigation

    @FXML
    private Button accueil;
    @FXML
    private Button tournois;
    @FXML
    private Button joueurs;
    @FXML
    private Button terrains;
    @FXML
    private Button arbitres;
    @FXML
    private Button planning;
    //endregion

    private GenEvent genEvent;
    private Pane contenuPane;
    private boolean confirmation = false;


    /**
     * Initialise le controleur
     *
     * @param genEvent    genEvent
     * @param contenuPane pane qui contient le contenu
     */
    public void init(GenEvent genEvent, Pane contenuPane) {
        this.genEvent = genEvent;
        this.contenuPane = contenuPane;
        loader = new FXMLLoader();
    }

    //region Getters

    /**
     * Permet de récupérer le genEvent
     *
     * @return
     */
    public GenEvent getGenEvent() {
        return genEvent;
    }

    //endregion

    //region Setters

    /**
     * Permet de mettre une confirmation lors du changement de scène
     *
     * @param confirmation
     */
    public void setConfirmation(boolean confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Permet de charger une scène avec son controleur avec ou sans confirmation
     * @param chemin chemin de la scène
     * @param controleur controleur de la scène
     * @param bypass permet de bypass la confirmation
     * @throws IOException
     */
    //endregion

    //region Changement de scène

    /**
     * Charge une vue avec un contrôleur <b>non initialisé</b>
     *
     * @param chemin     chemin vers la vue
     * @param controleur contrôleur
     * @param bypass     permet d'éviter la confirmation si true
     * @throws IOException exception
     */
    public void loadContent(String chemin, AbstractControleur controleur, boolean bypass) throws IOException {
        if (confirmation && !bypass) {
            Alert alert = PropsUtils.createAlert(Alert.AlertType.CONFIRMATION, "Confirmation", "Confirmation", "Voulez-vous vraiment changer de fenêtre ?");
            alert.showAndWait();
            if (!alert.getResult().getText().equals("OK")) {
                return;
            }
        }

        // Juste pour calculer le temps de chargement
         /*StopWatch stopWatch = new StopWatch();
        stopWatch.start(); */

        loader = new FXMLLoader(getClass().getResource(chemin));
        loader.setController(controleur);
        controleur.init(this);
        setContent(loader.load());

        // Fin du calcul du temps de chargement
        /*stopWatch.stop();
        System.out.println("Temps de chargement de la page " + chemin + " : " + stopWatch.getTime() + "ms"); */
    }

    /**
     * Permet de charger une scène avec son controleur
     *
     * @param chemin     chemin de la scène
     * @param controleur controleur de la scène
     * @throws IOException exception
     */
    public void loadContent(String chemin, AbstractControleur controleur) throws IOException {
        loadContent(chemin, controleur, false);
    }

    /**
     * Permet de recharger le contenu de la contenuPane
     *
     * @param pane pane à charger
     */
    public void setContent(Pane pane) {
        contenuPane.getChildren().clear();
        contenuPane.getChildren().add(pane);
    }

    /**
     * Permet de charger une scène sans confirmation avec un contrôleur préchargé (déjà initialisé)
     *
     * @param scene      scene
     * @param controleur contrôleur
     */
    public void loadContentAvecControleurPrecharge(String scene, AbstractControleur controleur) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(scene));
        loader.setController(controleur);
        try {
            setContent(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //endregion

    /**
     * Permet de charger la scène de la liste des tournois
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onTournoiButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_TOURNOI, new ControleurListeTournois());
        resetStyleBoutonNavigation();
        tournois.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de charger la scène de la liste des joueurs par le menu
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onJoueurButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_JOUEURS, new ControleurListeJoueurs());
        resetStyleBoutonNavigation();
        joueurs.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de charger la scène du planning par le menu
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onPlanningButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_PLANNING, new ControleurPlanning());
        resetStyleBoutonNavigation();
        planning.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de charger la scène de la liste des terrains par le menu
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onTerrainsButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_TERRAINS, new ControleurListeTerrains());
        resetStyleBoutonNavigation();
        terrains.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de charger la scène de la liste des arbitres par le menu
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onArbitresButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_ARBITRES, new ControleurListeArbitres());
        resetStyleBoutonNavigation();
        arbitres.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de charger la scène de l'accueil par le menu
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onAccueilButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_HOME_FINAL, new ControleurAccueil());
        resetStyleBoutonNavigation();
        accueil.getStyleClass().add("btn_menu_active");
    }

    /**
     * Permet de mettre à jour le style des boutons du menu en fonction de la page affichée
     */
    private void resetStyleBoutonNavigation() {
        tournois.getStyleClass().remove("btn_menu_active");
        tournois.getStyleClass().add("btn-menu");
        accueil.getStyleClass().remove("btn_menu_active");
        accueil.getStyleClass().add("btn-menu");
        arbitres.getStyleClass().remove("btn_menu_active");
        arbitres.getStyleClass().add("btn-menu");
        planning.getStyleClass().remove("btn_menu_active");
        planning.getStyleClass().add("btn-menu");
        joueurs.getStyleClass().remove("btn_menu_active");
        joueurs.getStyleClass().add("btn-menu");
        terrains.getStyleClass().remove("btn_menu_active");
        terrains.getStyleClass().add("btn-menu");
    }
}
