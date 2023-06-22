package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.Utils;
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
    @FXML ToggleGroup toggleGroup;
    @FXML RadioButton rbHomme;
    @FXML RadioButton rbFemme;
    @FXML RadioButton rbAutre;

    @FXML TextField tfMail;
    @FXML TextField tfNomJoueur;
    @FXML TextField tfPrenomJoueur;
    //endregion
    //region Liste joueur Composants
    @FXML
    VBox vbListeJoueur;
    //endregion
    /**
     * Si on est dans le cadre d'un tournoi spécifique
     */
    private Tournoi tournoiSpecifique = null;

    /**
     * Initialise le controleur
     * @param controleur le controleur de la barre de menu
     * @param tournoi le tournoi spécifique
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoiSpecifique = tournoi;
    }

    /**
     * Initialise la fenêtre
     */
    @FXML
    private void initialize() {
        afficherJoueurs();
    }



    /**
     * Gère le clic sur le bouton addJoueur
     */
    @FXML
    private void BtnAddJoueur() {
        if (Utils.correctInputJoueur(toggleGroup, tfNomJoueur, tfPrenomJoueur, tfMail)) {
            int sexe = -1;
            if (rbHomme.isSelected()) {
                sexe = 0;
            } else if (rbFemme.isSelected()) {
                sexe = 1;
            } else {
                sexe = 2;
            }
            getGenEvent().creerJoueur(tfNomJoueur.getText(), tfPrenomJoueur.getText(), sexe, tfMail.getText());
            afficherJoueurs();
            Utils.wipeTextField(tfNomJoueur, tfPrenomJoueur, tfMail);
            PropsUtils.createAlertInfo().showAndWait();

        } else {
            PropsUtils.createAlertErrorForm().showAndWait();
        }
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

            //Ajoute un listener sur le bouton edit
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(CHEMIN_POPUP_JOUEUR));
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
                stage.setOnHidden(e -> {
                    afficherJoueurs();
                });
            });

            Button remove = PropsUtils.createSupprimerButton();
            //Ajoute un listener sur le bouton remove
            remove.setOnAction(event -> {
                Alert alert = PropsUtils.createSuppressionAlert();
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
