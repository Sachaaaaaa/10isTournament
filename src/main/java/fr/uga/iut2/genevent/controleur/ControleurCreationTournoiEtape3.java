package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Contrôleur de la vue CreationTournoiEtape3
 */

public class ControleurCreationTournoiEtape3 extends AbstractControleur {
    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltreAdresse;
    //region Terrain
    @FXML
    TextField tfNom;
    @FXML
    TextField tfAdresse;
    @FXML
    TextField tfNbPlaces;
    //endregion

    @FXML
    private Button btnAjouterJoueurs;
    @FXML
    private Button btnAjouterTerrains;
    @FXML
    private Button btnAjouterArbitres;
    @FXML
    private VBox conteneurJoueurEtape3;
    boolean validerEtape = false;

    private ControleurCreationTournoiEtape1 etape1;

    /**
     * Permet de récupérer la valeur de validerEtape
     *
     * @return validerEtape
     */
    public boolean getValiderEtape() {
        return validerEtape;
    }

    /**
     * Permet de valider l'étape
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void validerEtape(ActionEvent event) throws IOException {
        this.validerEtape = true;

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Permet d'initialiser le controleur
     *
     * @param controleur controleur principal
     * @param etape1     controleur de l'étape 1
     */
    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1) {
        super.init(controleur);
        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }


    /**
     * Permet de passer à l'étape 4
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les terrains contenu dans l'application et les affiche sous forme de checkbox
     */
    @FXML
    private void initialize() {
        afficherTerrains(getGenEvent().getTerrains());

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Permet de filtrer les terrains en fonction du nom et de l'adresse
     *
     * @param e
     */
    @FXML
    private void onClickRechercher(Event e) {
        afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfAdresse.getText()));
    }

    /**
     * Permet d'afficher les terrains sous forme de checkbox dans le conteneur
     *
     * @param terrains liste des terrains de genevent
     */
    private void afficherTerrains(ArrayList<Terrain> terrains) {
        conteneurJoueurEtape3.getChildren().clear();

        for (Terrain terrain : terrains) {
            CheckBox checkBox = new CheckBox(terrain.getNom() + " - " + terrain.getAdresse());

            if (etape1.getInfoTournoi().terrains.containsKey(terrain.getIdTerrain())) {
                checkBox.setSelected(true);
            }
            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    etape1.getInfoTournoi().terrains.put(terrain.getIdTerrain(), terrain);
                } else {
                    etape1.getInfoTournoi().terrains.remove(terrain.getIdTerrain());
                }
            });

            conteneurJoueurEtape3.getChildren().add(checkBox);
        }
    }


    /**
     * Permet de revenir à l'étape 2 avec le bouton précédent
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void pagePrecedenteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape2();
    }

    /**
     * Permet de revenir à l'étape 2 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException {
        etape1.goToEtape2();
    }

    /**
     * Permet de revenir à l'étape 3 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    /**
     * Permet de revenir à l'étape 4 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    /**
     * Permet d'ajouter un terrain à l'application avec les vérifications de saisie
     */
    @FXML
    private void onClickAjouter() {
        if (Utils.correctInputTerrain(tfNom, tfAdresse, tfNbPlaces)) {
            getGenEvent().creerTerrain(tfNom.getText(), tfAdresse.getText(), Integer.parseInt(tfNbPlaces.getText()));
            Utils.wipeTextField(tfNom, tfAdresse, tfNbPlaces);

            PropsUtils.createAlertInfo().showAndWait();
            afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfAdresse.getText()));

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }

    /**
     * limite la saisie du textfield du nombre de places à des valeurs de types int
     *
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
