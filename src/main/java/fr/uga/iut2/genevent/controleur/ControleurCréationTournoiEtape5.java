package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurCréationTournoiEtape5 {

    private Tournoi tournoi;

    private GenEvent genevent;

    @FXML private Button boutonValiderEtape5;
    @FXML private TextArea recap;

    private ControleurCréationTournoiEtape4 controlleurPrecedent;


    @FXML
    private void validerEtape5(ActionEvent event) throws IOException {
        if (this.controlleurPrecedent.getValiderEtape4() && this.controlleurPrecedent.getControlleurPrecedent().getValiderEtape3() && this.controlleurPrecedent.getControlleurPrecedent().getControlleurPrecedent().getValiderEtape2()){
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/home-final.fxml"));
            HomeFinalControleur ctrl = new HomeFinalControleur();
            ctrl.init(this.genevent);
            fxmlLoader.setController(ctrl);

            Stage stage = (Stage) boutonValiderEtape5.getScene().getWindow();
            Scene scene = new Scene(fxmlLoader.load());
            stage.setScene(scene);
            stage.show();
        } else {
            System.out.println("pas validay");
        }
    }

    public void init(GenEvent genevent, ControleurCréationTournoiEtape4 controlleurPrecedent, Tournoi tournoi){
        this.genevent=genevent;
        this.controlleurPrecedent=controlleurPrecedent;
        this.tournoi=tournoi;

    }

    @FXML
    private void pagePrecedenteEtape5(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        fxmlLoader.setController(this.controlleurPrecedent);

        Stage stage = (Stage) boutonValiderEtape5.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    public void makeRecap(){
        recap.setText(tournoi.getNom()+" "+ tournoi.getLieu()+" "+ tournoi.getDate());
    }

}
