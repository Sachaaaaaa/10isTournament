package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class PopUpModifierArbitreControlleur extends AbstractControleur {

    @FXML private TextField tfPrenom;
    @FXML private TextField tfNom;
    @FXML private TextField tfMail;
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;

    private int idArbitre;


    /**
     * Initialise le controleur
     */
    @FXML
    private void initialize(){
        tfPrenom.setText(getGenEvent().getArbitre(idArbitre).getPrenom());
        tfNom.setText(getGenEvent().getArbitre(idArbitre).getNom());
        tfMail.setText(getGenEvent().getArbitre(idArbitre).getMail());
    }
    public void init(ControleurMenuBar controleurMenuBar, int idArbitre){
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
    @FXML
    private void btnValider(ActionEvent event) throws IOException {
        if (correctInput()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de changement");
            alert.setHeaderText("Voulez-vous vraiment modifier cet arbitre ?");
            alert.setContentText("Cette action est irréversible");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK) {
                getGenEvent().getArbitre(idArbitre).setPrenom(tfPrenom.getText());
                getGenEvent().getArbitre(idArbitre).setNom(tfNom.getText());
                getGenEvent().getArbitre(idArbitre).setMail(tfMail.getText());

                Stage stage = (Stage) btnAnnuler.getScene().getWindow();
                stage.close();
                getControleurMenuBar().loadContent("/fr/uga/iut2/genevent/vue/liste-arbitres.fxml", new ListeArbitresControleur());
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
     * Vérifie si les champs pour ajouter un arbitre sont correctement remplis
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
