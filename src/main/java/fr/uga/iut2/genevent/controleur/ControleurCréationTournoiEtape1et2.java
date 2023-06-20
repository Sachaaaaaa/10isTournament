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
import java.time.LocalDate;

public class ControleurCréationTournoiEtape1et2 {

    private Tournoi tournoi;
    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;

    private GenEvent genevent;

    @FXML private Button recherchePrenomEtape2;

    boolean validerEtape2 = false;

    public boolean getValiderEtape2(){
        return validerEtape2;
    }

    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        //DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        //this.tournoi=this.genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse(dateTournoi.getText(), dateTimeFormatter));


        this.tournoi=this.genevent.creerTournoi("test", "test", LocalDate.parse("2001-01-01"));
        System.out.println("ookeok");
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));
        fxmlLoader.setController(this);

        Stage stage = (Stage) nomTournoi.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void pageSuivanteEtape2(ActionEvent event) throws IOException {
        System.out.println("ddd");
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent, this);

        Stage stage = (Stage) recherchePrenomEtape2.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void validerEtape2(ActionEvent event) throws IOException {
        System.out.println("etape2");
        this.validerEtape2=true;
    }
}
