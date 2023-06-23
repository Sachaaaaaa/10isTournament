package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeFinalControleur extends AbstractControleur {

    @FXML
    private VBox contenuPane;

    public VBox getHomeFinalPane() {
        return contenuPane;
    }

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
    }
    @FXML
    private void onButtonCreate(ActionEvent event) throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_CREER_TOURNOI_ETAPE_1, new ControleurCreationTournoiEtape1());
    }


}
