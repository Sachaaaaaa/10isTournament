package fr.uga.iut2.genevent.controleur;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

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


}
