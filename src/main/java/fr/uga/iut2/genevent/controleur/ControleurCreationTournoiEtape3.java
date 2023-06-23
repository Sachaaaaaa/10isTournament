package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.util.PropsUtils;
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

public class ControleurCreationTournoiEtape3 extends AbstractControleur {
    @FXML private TextField tfFiltreNom;
    @FXML private TextField tfFiltreAdresse;
    //region Terrain
    @FXML TextField tfNom;
    @FXML TextField tfAdresse;
    @FXML TextField tfNbPlaces;
    //endregion

    @FXML private Button btnAjouterJoueurs;
    @FXML private Button btnAjouterTerrains;
    @FXML private Button btnAjouterArbitres;
    @FXML
    private VBox conteneurJoueurEtape3;
    boolean validerEtape = false;

    private ControleurCreationTournoiEtape1 etape1;

    public boolean getValiderEtape(){
        return validerEtape;
    }


    @FXML
    private void validerEtape(ActionEvent event) throws IOException {
        this.validerEtape =true;

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1){
        super.init(controleur);
        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }



    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }
    @FXML
    private void initialize(){
        afficherTerrains(getGenEvent().getTerrains());

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }
    @FXML
    private void onClickRechercher(Event e) {
        afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfAdresse.getText()));
    }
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



    @FXML
    private void pagePrecedenteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape2();
    }
    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException{
        etape1.goToEtape2();
    }
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException{
        etape1.goToEtape3();
    }
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException{
        etape1.goToEtape4();
    }
    @FXML
    private void onClickAjouter(){
        if (Utils.correctInputTerrain(tfNom, tfAdresse, tfNbPlaces)) {
            getGenEvent().creerTerrain(tfNom.getText(), tfAdresse.getText(), Integer.parseInt(tfNbPlaces.getText()));
            Utils.wipeTextField(tfNom, tfAdresse, tfNbPlaces);

            PropsUtils.createAlertInfo().showAndWait();
            afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfAdresse.getText()));

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }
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
