package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.utils.PropsUtils;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;

public class ControleurListeJoueurs {

    private GenEvent genEvent;
    //region Nav Composants
    @FXML Button btnAccueil;
    @FXML Button btnTournois;
    @FXML Button btnPlanning;
    @FXML Button btnArbitre;
    @FXML Button btnTerrain;
    //endregion

    //region Ajout joueur Composants
    @FXML Button btnAddJoueur;

    @FXML RadioButton rbHomme;
    @FXML RadioButton rbFemme;
    @FXML RadioButton rbAutre;

    private ToggleGroup toggleGroup;

    @FXML TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion

    @FXML
    VBox vbListeJoueur;

    @FXML
    private void initialize() {
        toggleGroup = new ToggleGroup();
        rbHomme.setToggleGroup(toggleGroup);
        rbFemme.setToggleGroup(toggleGroup);
        rbAutre.setToggleGroup(toggleGroup);
        afficherJoueurs();
    }

    /**
     * Permet de récuperer le genevent
     * @param genEvent
     */
    public void init(GenEvent genEvent) {
        this.genEvent = genEvent;
    }

    /**
     * Gère le clic sur le bouton btnAccueil
     * @param event
     */
    @FXML
    private void BtnAccueil(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("home-final.fxml"));

        Stage stage = (Stage) btnAccueil.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Gère le clic sur le bouton addJoueur
     * @param event
     */
    @FXML
    private void BtnAddJoueur(ActionEvent event) {
        if (CorrectInput()) {
            genEvent.creerJoueur(tfNomJoueur.getText(), tfPrenomJoueur.getText(), 0, tfMail.getText());
            afficherJoueurs();
            tfNomJoueur.setText("");
            tfPrenomJoueur.setText("");
            tfMail.setText("");
        }
    }

    /**
     * Vérifie si les champs pour ajouter un joueur sont correctement remplis
     *
     * @return bool
     */
    private boolean CorrectInput() {
        boolean correct = true;
        if (tfPrenomJoueur.getText().isEmpty()) {
            tfPrenomJoueur.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfPrenomJoueur.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNomJoueur.getText().isEmpty()) {
            tfNomJoueur.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNomJoueur.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        EmailValidator validator = EmailValidator.getInstance(false, false);
        if (tfMail.getText().isEmpty() || !validator.isValid(tfMail.getText())) {
            tfMail.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfMail.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (toggleGroup.getSelectedToggle() == null) {
            correct = false;
            rbHomme.setStyle("-fx-color: red");
            rbFemme.setStyle("-fx-color: red");
            rbAutre.setStyle("-fx-color: red");
        } else {
            rbHomme.setStyle("-fx-color: white");
            rbFemme.setStyle("-fx-color: white");
            rbAutre.setStyle("-fx-color: white");
        }

        return correct;
    }

    /**
     * Permet dd'afficher les joueurs dans la liste
     */
    private void afficherJoueurs() {
        vbListeJoueur.getChildren().clear();
        for (Joueur j :
                genEvent.getJoueurs()) {
            GridPane ligne = new GridPane();
            ligne.setId(String.valueOf(j.getIdJoueur()));

            Label prenom = new Label(j.getPrenom());
            Label nom = new Label(j.getNom());
            Label dateInscrption = new Label(j.getDateInscription());
            Label mail = new Label(j.getMail());
            Label sexe = new Label();
            if (j.getSexe() == 0) {
                sexe.setText("Homme");
            } else if (j.getSexe() == 1) {
                sexe.setText("Femme");
            } else {
                sexe.setText("Autre");
            }
            ligne.addColumn(0, prenom);
            ligne.getColumnConstraints().add(new ColumnConstraints(100));
            ligne.addColumn(1, nom);
            ligne.getColumnConstraints().add(new ColumnConstraints(100));
            ligne.addColumn(2, dateInscrption);
            ligne.getColumnConstraints().add(new ColumnConstraints(100));
            ligne.addColumn(3, sexe);
            ligne.getColumnConstraints().add(new ColumnConstraints(100));
            ligne.addColumn(4, mail);
            ligne.getColumnConstraints().add(new ColumnConstraints(100));

            Button edit = PropsUtils.createEditButton();
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Joueur.fxml"));
                PopUpModifierJoueurControlleur ctrl = new PopUpModifierJoueurControlleur();
                fxmlLoader.setController(ctrl);
                ctrl.init(this.genEvent, j.getIdJoueur());

                Stage stage = new Stage();
                Scene scene = null;
                try {
                    scene = new Scene(fxmlLoader.load());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                stage.setScene(scene);
                stage.show();
            });

            Button remove = PropsUtils.createSupprimerButton();
            remove.setOnAction(event -> {

                genEvent.supprimerJoueur(j.getIdJoueur());
                afficherJoueurs();
            });

            ligne.addColumn(5, edit);
            ligne.addColumn(6, remove);



            ligne.getStyleClass().add("ligne");

            vbListeJoueur.getChildren().add(ligne);
        }
    }

}
