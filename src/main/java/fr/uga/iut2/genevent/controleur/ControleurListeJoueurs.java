package fr.uga.iut2.genevent.controleur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Stack;

public class ControleurListeJoueurs {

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

    @FXML TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion


    @FXML
    private void BtnAccueil(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("home-final.fxml"));

        Stage stage = (Stage) btnAccueil.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

}
