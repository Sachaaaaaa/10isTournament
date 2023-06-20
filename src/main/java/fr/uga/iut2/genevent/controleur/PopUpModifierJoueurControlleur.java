package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.util.EventListener;

public class PopUpModifierJoueurControlleur extends AbstractControleur {

    @FXML private TextField tfPrenom;
    @FXML private TextField tfNom;
    @FXML private TextField tfMail;
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;

    private int idJoueur;

    @FXML
    private void initialize(){
        tfPrenom.setText(getGenEvent().getJoueur(idJoueur).getPrenom());
        tfPrenom.setText(getGenEvent().getJoueur(idJoueur).getPrenom());
        tfNom.setText(getGenEvent().getJoueur(idJoueur).getNom());
        tfMail.setText(getGenEvent().getJoueur(idJoueur).getMail());

        System.out.println("test");
    }

    public void init(ControleurMenuBar controleurMenuBar, int idJoueur){
        super.init(controleurMenuBar);
        this.idJoueur = idJoueur;
    }
    @FXML
    private void btnAnnuler() throws IOException {
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }

    //TODO faire le bouton valider (qui va envoyer les nouvelles infos du joueur)
    @FXML
    private void btnValider(ActionEvent event) {
        if (correctInput()) {
            getGenEvent().getJoueur(idJoueur).setPrenom(tfPrenom.getText());
            getGenEvent().getJoueur(idJoueur).setNom(tfNom.getText());
            getGenEvent().getJoueur(idJoueur).setMail(tfMail.getText());
            Stage stage = (Stage) btnAnnuler.getScene().getWindow();
            stage.close();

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
        System.out.println(correct);
        return correct;
    }
}
