package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Contrôleur de la vue PopupModifierJoueur
 */
public class ControleurPopupModifierJoueur extends AbstractControleur {
    //region Composant modification joueur
    @FXML
    private TextField tfPrenom;
    @FXML
    private TextField tfNom;
    @FXML
    private TextField tfMail;
    @FXML
    private DatePicker dpDateInscription;
    @FXML
    private ToggleGroup toggleGroup;
    @FXML
    private RadioButton rbHomme;
    @FXML
    private RadioButton rbFemme;
    @FXML
    private RadioButton rbAutre;
    //endregion
    //region Composant boutons
    @FXML
    private Button btnAnnuler;
    @FXML
    private Button btnValider;
    //endregion
    /**
     * Id du joueur à modifier
     */
    private int idJoueur;

    /**
     * Initialise la fenêtre
     */
    @FXML
    private void initialize() {
        tfPrenom.setText(getGenEvent().getJoueur(idJoueur).getPrenom());
        tfNom.setText(getGenEvent().getJoueur(idJoueur).getNom());
        tfMail.setText(getGenEvent().getJoueur(idJoueur).getMail());
        dpDateInscription.setValue(getGenEvent().getJoueur(idJoueur).getDateInscription());

        if (getGenEvent().getJoueur(idJoueur).getSexe() == 0) {
            rbHomme.setSelected(true);
        } else if (getGenEvent().getJoueur(idJoueur).getSexe() == 1) {
            rbFemme.setSelected(true);
        } else {
            rbAutre.setSelected(true);
        }
    }

    /**
     * Initialise le contrôleur
     *
     * @param controleurMenuBar Controleur de la barre de menu
     * @param idJoueur          Id du joueur à modifier
     */
    public void init(ControleurMenuBar controleurMenuBar, int idJoueur) {
        super.init(controleurMenuBar);
        this.idJoueur = idJoueur;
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
        if (Utils.correctInputJoueur(toggleGroup, tfNom, tfPrenom, tfMail)) {
            Optional<ButtonType> result = PropsUtils.createAlertConfirmModif().showAndWait();
            if (result.get() == ButtonType.OK) {
                getGenEvent().getJoueur(idJoueur).setPrenom(tfPrenom.getText());
                getGenEvent().getJoueur(idJoueur).setNom(tfNom.getText());

                if (dpDateInscription.getValue() != null) {
                    getGenEvent().getJoueur(idJoueur).setDateInscription(dpDateInscription.getValue().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
                }

                if (rbHomme.isSelected()) {
                    getGenEvent().getJoueur(idJoueur).setSexe(0);
                } else if (rbFemme.isSelected()) {
                    getGenEvent().getJoueur(idJoueur).setSexe(1);
                } else {
                    getGenEvent().getJoueur(idJoueur).setSexe(2);
                }
                getGenEvent().getJoueur(idJoueur).setMail(tfMail.getText());

                Stage stage = (Stage) btnAnnuler.getScene().getWindow();
                stage.close();
            }

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }
}
