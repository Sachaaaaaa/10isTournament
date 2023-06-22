package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.EventListener;
import java.util.Optional;

public class PopUpModifierJoueurControlleur extends AbstractControleur {
    //region Composant modification joueur
    @FXML private TextField tfPrenom;
    @FXML private TextField tfNom;
    @FXML private TextField tfMail;
    @FXML private DatePicker dpDateInscription;
    @FXML private ToggleGroup toggleGroup;
    @FXML private RadioButton rbHomme;
    @FXML private RadioButton rbFemme;
    @FXML private RadioButton rbAutre;
    //endregion
    //region Composant bouton
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;
    //endregion
    /**
     * Id du joueur à modifier
     */
    private int idJoueur;

    /**
     * Initialise le controleur
     */
    @FXML
    private void initialize(){
        tfPrenom.setText(getGenEvent().getJoueur(idJoueur).getPrenom());
        tfNom.setText(getGenEvent().getJoueur(idJoueur).getNom());
        tfMail.setText(getGenEvent().getJoueur(idJoueur).getMail());

        if (getGenEvent().getJoueur(idJoueur).getSexe() == 0) {
            rbHomme.setSelected(true);
        } else if (getGenEvent().getJoueur(idJoueur).getSexe() == 1) {
            rbFemme.setSelected(true);
        } else {
            rbAutre.setSelected(true);
        }
    }

    public void init(ControleurMenuBar controleurMenuBar, int idJoueur){
        super.init(controleurMenuBar);
        this.idJoueur = idJoueur;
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
            alert.setHeaderText("Voulez-vous vraiment modifier ce joueur ?");
            alert.setContentText("Cette action est irréversible");
            Optional<ButtonType> result = alert.showAndWait();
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
                getControleurMenuBar().loadContent("/fr/uga/iut2/genevent/vue/liste-joueurs.fxml", new ControleurListeJoueurs());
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
        if (tfPrenom.getText().isEmpty()) {
            tfPrenom.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfPrenom.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNom.getText().isEmpty()) {
            tfNom.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNom.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        EmailValidator validator = EmailValidator.getInstance(false, false);
        if (tfMail.getText().isEmpty() || !validator.isValid(tfMail.getText())) {
            tfMail.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfMail.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }
        return correct;
    }
}
