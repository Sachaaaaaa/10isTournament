package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.Optional;

/**
 * Contrôleur de la vue PopupModifierTerrain
 */
public class ControleurPopupModifierTerrain extends AbstractControleur {

    //region Composant modification terrain
    @FXML
    private TextField tfNom;
    @FXML
    private TextField tfLieu;
    @FXML
    private TextField tfNbPlace;
    //endregion
    //region Boutons
    @FXML
    private Button btnAnnuler;
    @FXML
    private Button btnValider;
    //endregion
    /**
     * Id du terrain à modifier
     */
    private int idTerrain;

    /**
     * Initialise le contrôleur
     *
     * @param controleurMenuBar Controleur de la barre de menu
     * @param idTerrain         Id du joueur à modifier
     */
    public void init(ControleurMenuBar controleurMenuBar, int idTerrain) {
        super.init(controleurMenuBar);
        this.idTerrain = idTerrain;
    }


    /**
     * Initialise la fenêtre
     */
    @FXML
    private void initialize() {
        tfLieu.setText(getGenEvent().getTerrain(idTerrain).getAdresse());
        tfNom.setText(getGenEvent().getTerrain(idTerrain).getNom());
        tfNbPlace.setText(String.valueOf(getGenEvent().getTerrain(idTerrain).getNbSpectateur()));
    }

    /**
     * Gère le clique sur le bouton annuler
     */
    @FXML
    private void btnAnnuler() {
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }

    /**
     * Gère le clique sur le bouton valider
     */
    @FXML
    private void btnValider() {
        if (Utils.correctInputTerrain(tfNom, tfLieu, tfNbPlace)) {
            Optional<ButtonType> result = PropsUtils.createAlertConfirmModif().showAndWait();
            if (result.get() == ButtonType.OK) {
                getGenEvent().getTerrain(idTerrain).setNom(tfNom.getText());
                getGenEvent().getTerrain(idTerrain).setAdresse(tfLieu.getText());
                getGenEvent().getTerrain(idTerrain).setNbSpectateur(Integer.parseInt(tfNbPlace.getText()));

                Stage stage = (Stage) btnAnnuler.getScene().getWindow();
                stage.close();
            }

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }
}
