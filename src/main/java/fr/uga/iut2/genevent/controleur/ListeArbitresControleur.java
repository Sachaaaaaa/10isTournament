package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ListeArbitresControleur {

    //region Nav Composants
    @FXML Button btnAccueil;
    @FXML Button btnPlanning;
    @FXML Button btnTournois;
    @FXML Button btnJoueur;
    @FXML Button btnTerrain;

    //region Ajout Arbitres Composants
    @FXML Button btnAddArbitre;

    @FXML
    RadioButton rbHomme;
    @FXML RadioButton rbFemme;
    @FXML RadioButton rbAutre;

    @FXML
    TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion

    private GenEvent genevent;

    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    private void BtnAccueil(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("home-final.fxml"));

        HomeFinalControleur ctrl = new HomeFinalControleur();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent);

        Stage stage = (Stage) btnAccueil.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void addArbitre(){
        if (tfNomJoueur.getText()!="" && tfPrenomJoueur.getText() !="" && tfMail.getText() !=""){
            genevent.creerArbitre(tfNomJoueur.getText(), tfPrenomJoueur.getText(), tfMail.getText());
        }
    }




}
