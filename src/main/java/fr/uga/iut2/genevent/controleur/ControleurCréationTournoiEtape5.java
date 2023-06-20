package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurCréationTournoiEtape5 {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    private GenEvent genevent;

    @FXML private Button recherchePrenomEtape3;

    boolean validerEtape4 = false;

    public boolean getValiderEtape3(){
        //return validerEtape3;
        return true;
    }

    @FXML
    private void validerEtape4(ActionEvent event) throws IOException {
        this.validerEtape4=true;
    }

    public void init(GenEvent genevent, ControleurCréationTournoiEtape4 controlleurPrecedent){
        this.genevent=genevent;
        this.controlleurPrecedent=controlleurPrecedent;
    }


    private ControleurCréationTournoiEtape4 controlleurPrecedent;


    public ControleurCréationTournoiEtape4 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
       /*FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent, this);

        Stage stage = (Stage) recherchePrenomEtape3.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();*/
    }

    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));

        fxmlLoader.setController(this.controlleurPrecedent);

        Stage stage = (Stage) recherchePrenomEtape3.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
