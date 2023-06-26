package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

/**
 * Contrôleur de la vue PopupModifierArbitre
 */

public class ControleurPopupModifierArbitre extends AbstractControleur {
    //region Composant modification arbitre
    @FXML
    private TextField tfPrenom;
    @FXML
    private TextField tfNom;
    @FXML
    private TextField tfMail;
    //endregion
    //region Boutons
    @FXML
    private Button btnAnnuler;
    @FXML
    private Button btnValider;
    //endregion
    /**
     * Id de l'arbitre à modifier
     */
    private int idArbitre;


    /**
     * Initialise la fenêtre
     */
    @FXML
    private void initialize() {
        tfPrenom.setText(getGenEvent().getArbitre(idArbitre).getPrenom());
        tfNom.setText(getGenEvent().getArbitre(idArbitre).getNom());
        tfMail.setText(getGenEvent().getArbitre(idArbitre).getMail());
    }

    /**
     * Initialise le contrôleur
     *
     * @param controleurMenuBar Controleur de la barre de menu
     * @param idArbitre         Id de l'arbitre à modifier
     */
    public void init(ControleurMenuBar controleurMenuBar, int idArbitre) {
        super.init(controleurMenuBar);
        this.idArbitre = idArbitre;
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
    private void btnValider() {
        if (Utils.correctInputArbitre(tfNom, tfPrenom, tfMail)) {
            Optional<ButtonType> result = PropsUtils.createAlertConfirmModif().showAndWait();
            if (result.get() == ButtonType.OK) {
                getGenEvent().getArbitre(idArbitre).setPrenom(tfPrenom.getText());
                getGenEvent().getArbitre(idArbitre).setNom(tfNom.getText());
                getGenEvent().getArbitre(idArbitre).setMail(tfMail.getText());

                Stage stage = (Stage) btnAnnuler.getScene().getWindow();
                stage.close();
            }

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }
}
