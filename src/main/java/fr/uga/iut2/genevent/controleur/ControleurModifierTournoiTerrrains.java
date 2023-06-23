package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurModifierTournoiTerrrains extends AbstractControleur{
    private Tournoi tournoiSpecifique = null;

    @FXML
    private VBox vbConteneurTerrain;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltreAdresse;



    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }

    @FXML
    private void initialize() {
        lancerAffichageJoueurs();
    }

    @FXML
    private void onClickRechercher(Event e) {
        lancerAffichageJoueurs();
    }
    private void lancerAffichageJoueurs() {
        afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfFiltreAdresse.getText()));
    }
    @FXML
    private void onClickValider() throws IOException {
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }
    private void afficherTerrains(ArrayList<Terrain> terrains) {
        vbConteneurTerrain.getChildren().clear();

        for (Terrain terrain : terrains) {
            CheckBox checkBox = new CheckBox(terrain.getNom() + " - " + terrain.getAdresse());

            if (tournoiSpecifique.getTerrains().contains(terrain)) {
                checkBox.setSelected(true);
            }
            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    tournoiSpecifique.addTerrain(terrain);
                } else {
                    tournoiSpecifique.removeTerrain(terrain.getIdTerrain());
                }
            });

            vbConteneurTerrain.getChildren().add(checkBox);
        }
    }
}
