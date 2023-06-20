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

public class ControleurCréationTournoiEtape4 {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    private GenEvent genevent;

    @FXML private Button recherchePrenomEtape4;

    boolean validerEtape4 = false;

    public boolean getValiderEtape4(){
        return this.validerEtape4;
    }



    public void init(GenEvent genevent, ControleurCréationTournoiEtape3 controlleurPrecedent, Tournoi tournoi){
        this.genevent=genevent;
        this.controlleurPrecedent=controlleurPrecedent;
        this.tournoi=tournoi;
    }


    private ControleurCréationTournoiEtape3 controlleurPrecedent;


    public ControleurCréationTournoiEtape3 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
        this.validerEtape4=true;
        System.out.println("etape4");
       FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml"));

        ControleurCréationTournoiEtape5 ctrl = new ControleurCréationTournoiEtape5();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent, this, tournoi);

        Stage stage = (Stage) recherchePrenomEtape4.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();

        ctrl.makeRecap();
    }

    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        fxmlLoader.setController(this.controlleurPrecedent);

        Stage stage = (Stage) recherchePrenomEtape4.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
