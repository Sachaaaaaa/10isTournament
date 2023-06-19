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

public class ControleurCréationTournoi {

    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;

    private GenEvent genevent;


    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        this.genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse(dateTournoi.getText()));
    }
}
