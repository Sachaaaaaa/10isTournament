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

public class ControleurCréationTournoiEtape3 {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    private GenEvent genevent;

    @FXML private TextField recherchePrenom;


    public void init(GenEvent genevent){
        this.genevent=genevent;
    }



    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genevent);

        Stage stage = (Stage) recherchePrenom.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
