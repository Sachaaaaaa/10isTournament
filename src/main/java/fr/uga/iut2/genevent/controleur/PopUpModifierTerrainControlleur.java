package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class PopUpModifierTerrainControlleur extends AbstractControleur {


    @FXML private TextField tfNom;
    @FXML private TextField tfLieu;
    @FXML private TextField tfNbPlace;
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;

    private int idTerrain;

    public void init(ControleurMenuBar controleurMenuBar, int idJoueur){
        super.init(controleurMenuBar);
        this.idTerrain = idJoueur;
    }


    /**
     * Initialise le controleur
     */
    @FXML
    private void initialize(){
        tfLieu.setText(getGenEvent().getTerrain(idTerrain).getAdresse());
        tfNom.setText(getGenEvent().getTerrain(idTerrain).getNom());
        tfNbPlace.setText(String.valueOf(getGenEvent().getTerrain(idTerrain).getNbSpectateur()));
    }
    /**
     * Gère le clique sur le bouton annuler
     */
    @FXML
    private void btnAnnuler() throws IOException {
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }
    /**
     * Gère le clique sur le bouton valider
     */

    @FXML
    private void btnValider(ActionEvent event) throws IOException {
        if (correctInput()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de changement");
            alert.setHeaderText("Voulez-vous vraiment modifier ce terrain ?");
            alert.setContentText("Cette action est irréversible");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK) {
                getGenEvent().getTerrain(idTerrain).setNom(tfNom.getText());
                getGenEvent().getTerrain(idTerrain).setAdresse(tfLieu.getText());
                getGenEvent().getTerrain(idTerrain).setNbSpectateur(Integer.parseInt(tfNbPlace.getText()));

                Stage stage = (Stage) btnAnnuler.getScene().getWindow();
                stage.close();
                getControleurMenuBar().loadContent("/fr/uga/iut2/genevent/vue/liste-terrains.fxml", new ListeTerrainsControleur());
            }

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Erreur dans le formulaire");
            alert.setContentText("Veuillez remplir correctement tous les champs");
            alert.showAndWait();
        }
    }
    /**
     * Vérifie si les champs pour ajouter un joueur sont correctement remplis
     *
     * @return bool
     */
    private boolean correctInput() {
        boolean correct = true;
        if (tfLieu.getText().isEmpty()) {
            tfLieu.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfLieu.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNom.getText().isEmpty()) {
            tfNom.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNom.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNbPlace.getText().isEmpty() || !tfNbPlace.getText().matches("\\d+")) {
            tfNbPlace.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNbPlace.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }
        return correct;
    }
}
