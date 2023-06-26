package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Contrôleur de la vue PopupSetMatchScore
 */
public class ControleurPopupSetMatchScore extends AbstractControleur {

    @FXML
    private TextField tfJoueurA;
    @FXML
    private TextField tfJoueurB;
    @FXML
    private Button btnAnnuler;
    @FXML
    private Button btnValider;
    private Match match;
    private int idArbitre;


    /**
     * initialise la fenêtre
     */
    @FXML
    private void initialize() {

    }

    /**
     * Initialise le contrôleur
     *
     * @param controleurMenuBar Controleur principal
     * @param match             Match à modifier
     */
    public void init(ControleurMenuBar controleurMenuBar, Match match) {
        super.init(controleurMenuBar);
        this.match = match;
    }

    /**
     * Gère le clic sur le bouton annuler
     */
    @FXML
    private void btnAnnuler() throws IOException {
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }

    /**
     * Gère le clique sur le bouton valider
     *
     * @param event
     */
    @FXML
    private void btnValider(ActionEvent event) {
        if (Utils.correctTextFieldInt(tfJoueurA, tfJoueurB)) {
            match.setScore(Integer.parseInt(tfJoueurA.getText()), Integer.parseInt(tfJoueurB.getText()));
            Stage stage = (Stage) btnAnnuler.getScene().getWindow();
            stage.close();
        }

    }


}
