package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Match;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.util.Optional;

public class PopUpScoreMatchControlleur extends AbstractControleur {

    @FXML private TextField tfJoueurA;
    @FXML private TextField tfJoueurB;
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;
    private Match match;
    private int idArbitre;


    /**
     * initialise la fenêtre
     */
    @FXML
    private void initialize(){
        //tfPrenom.setText(getGenEvent().getArbitre(idArbitre).getPrenom());
        //tfNom.setText(getGenEvent().getArbitre(idArbitre).getNom());
        //tfMail.setText(getGenEvent().getArbitre(idArbitre).getMail());
    }

    /**
     * Initialise le contrôleur
     * @param controleurMenuBar Controleur principal
     * @param match Match à modifier
     */
    public void init(ControleurMenuBar controleurMenuBar, Match match){
        super.init(controleurMenuBar);
        this.match=match;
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
     * @param event
     */
    @FXML
    private void btnValider(ActionEvent event) {
        match.setScore(Integer.parseInt(tfJoueurA.getText()), Integer.parseInt(tfJoueurB.getText()));
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }




}
