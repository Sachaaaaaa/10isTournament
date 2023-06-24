package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.Log;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.util.PropsUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.UnaryOperator;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ListeTerrainsControleur extends AbstractControleur {

    @FXML
    TextField tfNom;
    @FXML TextField tfAdresse;
    @FXML TextField tfNbPlaces;
    @FXML
    VBox vbListeTerrains;
    private Tournoi tournoiSpecifique = null;

    /**
     * Initialise le controleur
     * @param controleur le contrôleur principal
     * @param tournoi le tournoi spécifique
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        tournoiSpecifique = tournoi;
        super.init(controleur);
    }
    /**
     * permet de charger la scene de la liste des terrains
     */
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



            Button edit = PropsUtils.createEditBoutton();
            edit.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(CHEMIN_POPUP_TERRAIN));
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
                stage.setOnHiding(e -> {
                    afficherTerrains();
                });
            });




            Button remove = PropsUtils.createSupprimerBoutton();
            remove.setOnAction(event -> {
                Alert alert = PropsUtils.createAlertSupression();
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    if (tournoiSpecifique != null) {
                        tournoiSpecifique.removeTerrain(t.getIdTerrain());
                    } else {
                        getGenEvent().removeTerrain(t.getIdTerrain());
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

    /**
     * Permet d'ajouter un terrain à l'application avec les vérifications
     */
    @FXML
    private void onClickAjouter(){
        if (Utils.correctInputTerrain(tfNom, tfAdresse, tfNbPlaces)) {
            getGenEvent().creerTerrain(tfNom.getText(), tfAdresse.getText(), Integer.parseInt(tfNbPlaces.getText()));
            afficherTerrains();
            Utils.wipeTextField(tfNom, tfAdresse, tfNbPlaces);

            PropsUtils.createAlertInfo().showAndWait();

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }

    /**
     * Permet de n'autoriser que les chiffres dans le champ nbPlaces
     * @param event
     */
    @FXML
    private void onKeyPressedNbPlaces(KeyEvent event) {
        // Enregistrer la position du curseur
        int caretPosition = tfNbPlaces.getCaretPosition();
        // Appliquer la modification du texte
        String result = tfNbPlaces.getText().replaceAll("\\D+", "");
        tfNbPlaces.setText(result);
        // Restaurer la position du curseur
        tfNbPlaces.positionCaret(caretPosition);
    }

}
