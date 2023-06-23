package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.util.StopWatch;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;

import static fr.uga.iut2.genevent.controleur.AbstractControleur.*;

public class ControleurMenuBar {
    private FXMLLoader loader;

    @FXML private Button accueil;
    @FXML private Button tournois;
    @FXML private Button joueurs;
    @FXML private Button terrains;
    @FXML private Button arbitres;
    @FXML private Button planning;


    private GenEvent genEvent;
    private Pane contenuPane;
    private boolean confirmation = false;



    public void init(GenEvent genEvent, Pane contenuPane){
        this.genEvent=genEvent;
        this.contenuPane = contenuPane;
        loader = new FXMLLoader();
    }

    public GenEvent getGenEvent() {
        return genEvent;
    }


    public void setConfirmation(boolean confirmation) {
        this.confirmation = confirmation;
    }


    //region Changement de scène
    public void loadContent(String chemin, AbstractControleur controleur, boolean bypass) throws IOException {
        if (confirmation && !bypass) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Confirmation");
            alert.setContentText("Voulez-vous vraiment changer de fenêtre ?");
            alert.showAndWait();
            if (!alert.getResult().getText().equals("OK"))  {
                return;
            }
        }

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        loader = new FXMLLoader(getClass().getResource(chemin));
        loader.setController(controleur);
        controleur.init(this);
        setContent(loader.load());
        stopWatch.stop();
        System.out.println("Temps de chargement de la page " + chemin + " : " + stopWatch.getTime() + "ms");
    }

    public void loadContent(String chemin, AbstractControleur controleur) throws IOException {
        loadContent(chemin, controleur, false);
    }

    public void setContent(Pane pane) {
        contenuPane.getChildren().clear();
        contenuPane.getChildren().add(pane);
    }
    private void loadContentAvecControleurPrecharge(String scene, AbstractControleur controleur) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(scene));
        loader.setController(controleur);
        try {
            setContent(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //endregion
    @FXML
    private void onTournoiButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_TOURNOI, new ListeTournoiControleur());
        setStyleButton();
        tournois.getStyleClass().add("btn_menu_active");
    }
    @FXML
    private void onJoueurButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_JOUEURS, new ControleurListeJoueurs());
        setStyleButton();
        joueurs.getStyleClass().add("btn_menu_active");
    }
    @FXML
    private void onPlanningButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_PLANNING, new ControleurPlanning());
        setStyleButton();
        planning.getStyleClass().add("btn_menu_active");
    }
    @FXML
    private void onTerrainsButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_TERRAINS, new ListeTerrainsControleur());
        setStyleButton();
        terrains.getStyleClass().add("btn_menu_active");
    }
    @FXML
    private void onArbitresButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_LISTE_ARBITRES, new ListeArbitresControleur());
        setStyleButton();
        arbitres.getStyleClass().add("btn_menu_active");
    }

    @FXML
    private void onAccueilButtonClicked(ActionEvent event) throws IOException {
        loadContent(CHEMIN_HOME_FINAL, new HomeFinalControleur());
        setStyleButton();
        accueil.getStyleClass().add("btn_menu_active");
    }

    private void setStyleButton(){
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
