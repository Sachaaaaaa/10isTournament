package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ControleurCréationTournoi {

    private Tournoi tournoi;
    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;

    private GenEvent genevent;

    @FXML private TextField recherchePrenom;


    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        this.tournoi=this.genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse(dateTournoi.getText(), dateTimeFormatter));

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));
        fxmlLoader.setController(this);

        Stage stage = (Stage) nomTournoi.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void pageSuivanteEtape2(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent);

        Stage stage = (Stage) recherchePrenom.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }


}
