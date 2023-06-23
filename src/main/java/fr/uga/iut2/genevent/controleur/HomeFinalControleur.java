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

    /**
     * Initialise le controleur
     * @param controleur le contrôleur principal
     */
    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
    }

    /**
     * Fonction qui permet de charger le contenu de la page de l'étape 1 de la création d'un tournoi
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonCreate(ActionEvent event) throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_CREER_TOURNOI_ETAPE_1, new ControleurCreationTournoiEtape1());
    }


}
