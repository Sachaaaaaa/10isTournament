package fr.uga.iut2.genevent.controleur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controleur de la page d'accueil
 */
public class ControleurAccueil extends AbstractControleur {

    @FXML
    private VBox contenuPane;

    public VBox getContenuPane() {
        return contenuPane;
    }

    /**
     * Initialise le controleur
     *
     * @param controleur le contrôleur principal
     */
    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
    }

    /**
     * Fonction qui permet de charger le contenu de la page de l'étape 1 de la création d'un tournoi
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonCreate(ActionEvent event) throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_CREER_TOURNOI_ETAPE_1, new ControleurCreationTournoiEtape1());
    }


}
