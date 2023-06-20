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

public class ControleurCréationTournoiEtape3 {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    private GenEvent genevent;

    @FXML private Button recherchePrenomEtape3;

    boolean validerEtape3 = false;

    public boolean getValiderEtape3(){
        return validerEtape3;
    }

    @FXML
    private void validerEtape3(ActionEvent event) throws IOException {
        this.validerEtape3=true;
        System.out.println("etape3");
    }

    public void init(GenEvent genevent, ControleurCréationTournoiEtape1et2 controlleurPrecedent, Tournoi tournoi){
        this.genevent=genevent;
        this.controlleurPrecedent=controlleurPrecedent;
        this.tournoi=tournoi;
    }


    private ControleurCréationTournoiEtape1et2 controlleurPrecedent;


    public ControleurCréationTournoiEtape1et2 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        ControleurCréationTournoiEtape4 ctrl = new ControleurCréationTournoiEtape4();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent, this,tournoi);

        Stage stage = (Stage) recherchePrenomEtape3.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void pagePrecedenteEtape3(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));

        fxmlLoader.setController(this.controlleurPrecedent);

        Stage stage = (Stage) recherchePrenomEtape3.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
