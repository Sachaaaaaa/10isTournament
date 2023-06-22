package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.utils.PropsUtils;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.PopupWindow;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class ControleurListeJoueurs extends AbstractControleur {
    //region Ajout joueur Composants
    @FXML Button btnAddJoueur;

    @FXML RadioButton rbHomme;
    @FXML RadioButton rbFemme;
    @FXML RadioButton rbAutre;

    @FXML ToggleGroup toggleGroup;

    @FXML TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion
    //region Liste joueur Composants
    @FXML
    VBox vbListeJoueur;

    // Si on est dans le cadre d'un tournoi spécifique
    private Tournoi tournoiSpecifique = null;
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoiSpecifique = tournoi;
    }


    @FXML
    private void initialize() {
        lancerAffichageJoueurs();
    }



    /**
     * Gère le clic sur le bouton addJoueur
     * @param event
     */
    @FXML
    private void BtnAddJoueur(ActionEvent event) {
        if (correctInput()) {
            getGenEvent().creerJoueur(tfNomJoueur.getText(), tfPrenomJoueur.getText(), 0, tfMail.getText());
            afficherJoueurs();
            tfNomJoueur.setText("");
            tfPrenomJoueur.setText("");
            tfMail.setText("");
            rbHomme.setSelected(false);
            rbFemme.setSelected(false);
            rbAutre.setSelected(false);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Joueur ajouté");
            alert.setHeaderText("Le joueur a bien été ajouté");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Erreur dans le formulaire");
            alert.setContentText("Veuillez remplir correctement tous les champs en rouge");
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

    private void lancerAffichageJoueurs() {
        Platform.runLater(() -> {
            afficherJoueurs();
        });
    }
    /**
     * Permet d'afficher les joueurs dans la liste
     */
    private void afficherJoueurs() {
        vbListeJoueur.getChildren().clear();

        ArrayList<Joueur> joueurs = tournoiSpecifique != null ? tournoiSpecifique.getJoueurs() : getGenEvent().getJoueurs();


        for (Joueur j : joueurs) {
            GridPane ligne = new GridPane();
            ligne.setId(String.valueOf(j.getIdJoueur()));

            VBox.setMargin(ligne, new Insets(10,0,0,10)); // ajout margin a gauche gridpane

            Label prenom = new Label(j.getPrenom());
            Label nom = new Label(j.getNom());

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
            String formattedDate = j.getDateInscription().format(formatter);
            Label dateInscription = new Label(formattedDate);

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
            ligne.getColumnConstraints().add(new ColumnConstraints(140));
            GridPane.setMargin(prenom, new Insets(0, 0, 0, 10)); // ajout margin a gauche (évite que les données soient collées au bord)
            ligne.addColumn(1, nom);
            ligne.getColumnConstraints().add(new ColumnConstraints(144));
            ligne.addColumn(2, dateInscription);
            ligne.getColumnConstraints().add(new ColumnConstraints(180));
            ligne.addColumn(3, sexe);
            ligne.getColumnConstraints().add(new ColumnConstraints(120));
            ligne.addColumn(4, mail);
            ligne.getColumnConstraints().add(new ColumnConstraints(80));

            Button edit = PropsUtils.createEditButton();
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Joueur.fxml"));
                PopUpModifierJoueurControlleur ctrl = new PopUpModifierJoueurControlleur();
                fxmlLoader.setController(ctrl);
                ctrl.init(getControleurMenuBar(), j.getIdJoueur());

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
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation de suppression");
                alert.setHeaderText("Voulez-vous vraiment supprimer ce joueur ?");
                alert.setContentText("Cette action est irréversible");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    if (tournoiSpecifique != null) {
                        tournoiSpecifique.removeJoueur(j.getIdJoueur());
                    } else {
                        getGenEvent().supprimerJoueur(j.getIdJoueur());
                    }
                    afficherJoueurs();
                }
            });

            ligne.addColumn(5, edit);
            ligne.addColumn(6, remove);

            // ajout style boutons edit et remove
            GridPane.setMargin(edit, new Insets(0, 5, 0, 0));
            GridPane.setMargin(remove, new Insets(0, 10, 0, 0));



            ligne.getStyleClass().add("ligne");

            vbListeJoueur.getChildren().add(ligne);
        }
    }

}
