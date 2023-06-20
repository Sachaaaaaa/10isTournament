package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;

public class ControleurListeJoueurs {

    private GenEvent genEvent;
    //region Nav Composants
    @FXML Button btnAccueil;
    @FXML Button btnTournois;
    @FXML Button btnPlanning;
    @FXML Button btnArbitre;
    @FXML Button btnTerrain;
    //endregion

    //region Ajout joueur Composants
    @FXML Button btnAddJoueur;

    @FXML RadioButton rbHomme;
    @FXML RadioButton rbFemme;
    @FXML RadioButton rbAutre;

    private ToggleGroup toggleGroup;

    @FXML TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion


    @FXML
    private void initialize() {
        toggleGroup = new ToggleGroup();
        rbHomme.setToggleGroup(toggleGroup);
        rbFemme.setToggleGroup(toggleGroup);
        rbAutre.setToggleGroup(toggleGroup);
    }

    /**
     * Permet de récuperer le genevent
     * @param genEvent
     */
    public void init(GenEvent genEvent) {
        this.genEvent = genEvent;
    }

    /**
     * Gère le clic sur le bouton btnAccueil
     * @param event
     */
    @FXML
    private void BtnAccueil(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("home-final.fxml"));

        Stage stage = (Stage) btnAccueil.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Gère le clic sur le bouton addJoueur
     * @param event
     */
    @FXML
    private void BtnAddJoueur(ActionEvent event) {
        if (CorrectInput()) {
            genEvent.creerJoueur(tfNomJoueur.getText(), tfPrenomJoueur.getText(), 0, tfMail.getText());
            System.out.println("added");
        }
    }

    /**
     * Vérifie si les champs pour ajouter un joueur sont correctement remplis
     *
     * @return bool
     */
    private boolean CorrectInput() {
        boolean correct = true;
        if (tfPrenomJoueur.getText().isEmpty()) {
            tfPrenomJoueur.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfPrenomJoueur.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNomJoueur.getText().isEmpty()) {
            tfNomJoueur.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNomJoueur.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        EmailValidator validator = EmailValidator.getInstance(false, false);
        if (tfMail.getText().isEmpty() || !validator.isValid(tfMail.getText())) {
            tfMail.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfMail.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (toggleGroup.getSelectedToggle() == null) {
            correct = false;
            rbHomme.setStyle("-fx-color: red");
            rbFemme.setStyle("-fx-color: red");
            rbAutre.setStyle("-fx-color: red");
        } else {
            rbHomme.setStyle("-fx-color: white");
            rbFemme.setStyle("-fx-color: white");
            rbAutre.setStyle("-fx-color: white");
        }



        return correct;
    }

}
