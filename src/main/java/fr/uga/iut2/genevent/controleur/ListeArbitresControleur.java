package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.utils.PropsUtils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

public class ListeArbitresControleur extends AbstractControleur {

    //region Ajout Arbitres Composants
    @FXML Button btnAddArbitre;

    //region contenu
    @FXML TextField tfMail;
    @FXML TextField tfNom;
    @FXML TextField tfPrenom;
    @FXML Button btnAdd;
    //endregion

    @FXML
    VBox vbListeArbitres;
    // Si on est dans le cadre d'un tournoi spécifique
    private Tournoi tournoiSpecifique = null;

    @FXML
    private void initialize() {
        afficherArbitres();
    }
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoiSpecifique = tournoi;
    }

    @FXML
    private void btnAdd(){
        if (correctInput()) {
            getGenEvent().creerArbitre(tfNom.getText(), tfPrenom.getText(), tfMail.getText());
            afficherArbitres();
            tfNom.setText("");
            tfPrenom.setText("");
            tfMail.setText("");

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Arbitre ajouté");
            alert.setHeaderText("L'arbitre a bien été ajouté");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Erreur dans le formulaire");
            alert.setContentText("Veuillez remplir correctement tous les champs en rouge");
            alert.showAndWait();
        }
    }

    @FXML
    private void modifierArbitre() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Arbitre.fxml"));
        System.out.println("la");
        PopUpModifierArbitreControlleur ctrl = new PopUpModifierArbitreControlleur();
        fxmlLoader.setController(ctrl);
        ctrl.init(getControleurMenuBar());

        Stage stage = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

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

    private void afficherArbitres() {
        vbListeArbitres.getChildren().clear();

        ArrayList<Arbitre> arbitres = tournoiSpecifique != null ? tournoiSpecifique.getArbitres() : getGenEvent().getArbitres();

        for (Arbitre a : arbitres) {
            GridPane ligne = new GridPane();
            ligne.setId(String.valueOf(a.getIdArbitre()));

            VBox.setMargin(ligne, new Insets(10,0,0,10)); // ajout margin a gauche gridpane

            Label prenom = new Label(a.getPrenom());
            Label nom = new Label(a.getNom());


            Label mail = new Label(a.getMail());

            ligne.addColumn(0, prenom);
            GridPane.setMargin(prenom, new Insets(0, 0, 0, 10)); // ajout margin a gauche (évite que les données soient collées au bord)
            ligne.getColumnConstraints().add(new ColumnConstraints(200));
            ligne.addColumn(1, nom);
            ligne.getColumnConstraints().add(new ColumnConstraints(200));
            ligne.addColumn(2, mail);
            ligne.getColumnConstraints().add(new ColumnConstraints(150));

            Button edit = PropsUtils.createEditButton();
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Arbitre.fxml"));
                PopUpModifierArbitreControlleur ctrl = new PopUpModifierArbitreControlleur();
                fxmlLoader.setController(ctrl);
                ctrl.init(getControleurMenuBar(), a.getIdArbitre());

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
                alert.setHeaderText("Voulez-vous vraiment supprimer cet arbitre ?");
                alert.setContentText("Cette action est irréversible");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    if (tournoiSpecifique != null) {
                        tournoiSpecifique.removeArbitre(a.getIdArbitre());
                    } else {
                        getGenEvent().supprimerArbitre(a.getIdArbitre());
                    }

                    afficherArbitres();
                }


            });

            ligne.addColumn(5, edit);
            ligne.addColumn(6, remove);

            // ajout style boutons edit et remove
            GridPane.setMargin(edit, new Insets(0, 5, 0, 0));
            GridPane.setMargin(remove, new Insets(0, 10, 0, 0));

            ligne.getStyleClass().add("ligne");

            vbListeArbitres.getChildren().add(ligne);
        }
    }

}
