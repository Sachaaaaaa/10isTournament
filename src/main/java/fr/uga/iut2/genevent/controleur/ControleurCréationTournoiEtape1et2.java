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



    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        //DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        //this.tournoi=this.genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse(dateTournoi.getText(), dateTimeFormatter));

        this.tournoi = genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse("2001-01-01"));

        ControleurCréationTournoiEtape2 ctrl = new ControleurCréationTournoiEtape2();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));
        ctrl.init(genevent, tournoi);
        fxmlLoader.setController(ctrl);

        Stage stage = (Stage) nomTournoi.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }


}
