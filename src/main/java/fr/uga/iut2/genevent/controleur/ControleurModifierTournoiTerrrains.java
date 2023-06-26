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

/**
 * Contrôleur de la vue ModifierTournoiTerrains
 */

public class ControleurModifierTournoiTerrrains extends AbstractControleur {
    private Tournoi tournoiSpecifique = null;

    @FXML
    private VBox vbConteneurTerrain;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltreAdresse;


    /**
     * Initialise le controleur
     *
     * @param controleur controleur principal
     * @param tournoi    tournoi à modifier
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }

    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les terrains contenu dans
     * l'application sous forme de checkbox non cochés et récupère les terrains déjà inscrits au tournoi
     */
    @FXML
    private void initialize() {
        lancerAffichageJoueurs();
    }

    /**
     * Fonction s'executant lors du clic sur le bouton rechercher, elle récupère les en fonction des filtres du nom et de l'adresse
     *
     * @param e
     */
    @FXML
    private void onClickRechercher(Event e) {
        lancerAffichageJoueurs();
    }

    /**
     * Fonction qui permet l'affichage des terrains
     */
    private void lancerAffichageJoueurs() {
        afficherTerrains(getGenEvent().getTerrains(tfFiltreNom.getText(), tfFiltreAdresse.getText()));
    }

    /**
     * Permet de valider la modification du tournoi et de revenir à la page d'accueil de modification
     *
     * @throws IOException
     */
    @FXML
    private void onClickValider() throws IOException {
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }

    /**
     * Permet d'afficher les terrains de l'application sous forme de checkbox non cochés et celles du tournoi cochés
     *
     * @param terrains
     */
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
