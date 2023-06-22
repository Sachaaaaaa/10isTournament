package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Terrain;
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

public class ListeTerrainsControleur extends AbstractControleur {

    @FXML
    TextField tfNom;
    @FXML TextField tfAdresse;
    @FXML TextField tfNbPlaces;
    @FXML
    VBox vbListeTerrains;
    private Tournoi tournoiSpecifique = null;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        tournoiSpecifique = tournoi;
        super.init(controleur);
    }

    @FXML
    private void initialize() {
        afficherTerrains();
    }

    /**
     * Permet d'afficher les terrains dans la liste
     */
    private void afficherTerrains() {
        vbListeTerrains.getChildren().clear();

        ArrayList<Terrain> terrains = tournoiSpecifique != null ? tournoiSpecifique.getTerrains() : getGenEvent().getTerrains();

        for (Terrain t : terrains) {
            GridPane ligne = new GridPane();
            VBox.setMargin(ligne, new Insets(10,0,0,10)); // ajout margin a gauche gridpane
            ligne.setMaxWidth(510);
            ligne.setId(String.valueOf(t.getIdTerrain()));

            Label nom = new Label(t.getNom());
            Label adresse = new Label(t.getAdresse());
            Label places = new Label(String.valueOf(t.getNbSpectateur()));


            ligne.addColumn(0, nom);
            GridPane.setMargin(nom, new Insets(0, 0, 0, 10)); // ajout margin a gauche (évite que les données soient collées au bord)
            ligne.getColumnConstraints().add(new ColumnConstraints(220));
            ligne.addColumn(1, adresse);
            ligne.getColumnConstraints().add(new ColumnConstraints(220));
            ligne.addColumn(2, places);
            ligne.getColumnConstraints().add(new ColumnConstraints(140));



            Button edit = PropsUtils.createEditButton();
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Terrain.fxml"));
                PopUpModifierTerrainControlleur ctrl = new PopUpModifierTerrainControlleur();
                fxmlLoader.setController(ctrl);
                ctrl.init(getControleurMenuBar(), t.getIdTerrain());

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
                alert.setHeaderText("Voulez-vous vraiment supprimer ce terrain ?");
                alert.setContentText("Cette action est irréversible");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    if (tournoiSpecifique != null) {
                        tournoiSpecifique.removeTerrain(t.getIdTerrain());
                    } else {
                        getGenEvent().supprimetTerrain(t.getIdTerrain());
                    }
                    afficherTerrains();
                }


            });

            ligne.addColumn(5, edit);
            ligne.addColumn(6, remove);

            // ajout style boutons edit et remove
            GridPane.setMargin(edit, new Insets(0, 5, 0, 0));
            GridPane.setMargin(remove, new Insets(0, 10, 0, 0));




            ligne.getStyleClass().add("ligne");

            vbListeTerrains.getChildren().add(ligne);
        }
    }
    @FXML
    private void btnAdd(){
        if (correctInput()) {
            getGenEvent().creerTerrain(tfNom.getText(), tfAdresse.getText(), Integer.parseInt(tfNbPlaces.getText()));
            afficherTerrains();
            tfNom.setText("");
            tfAdresse.setText("");
            tfNbPlaces.setText("");

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Terrain ajouté");
            alert.setHeaderText("Le terrain a bien été ajouté");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Erreur dans le formulaire");
            alert.setContentText("Veuillez remplir correctement tous les champs en rouge");
            alert.showAndWait();
        }
    }
    private boolean correctInput() {
        boolean correct = true;
        if (tfNom.getText().isEmpty()) {
            tfNom.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNom.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfAdresse.getText().isEmpty()) {
            tfAdresse.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfAdresse.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }

        if (tfNbPlaces.getText().isEmpty() || !tfNbPlaces.getText().matches("\\d+")) {
            tfNbPlaces.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
            correct = false;
        } else {
            tfNbPlaces.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: gray");
        }
        return correct;
    }
}
