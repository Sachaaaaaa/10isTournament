package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurModifierTournoiMain extends AbstractControleur{

    private Tournoi tournoiSpecifique = null;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    @FXML
    private void onbtnRetour() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI, new ListeTournoiControleur());
    }
    @FXML
    private void onbtnModifierJoueurs() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_JOUEURS, new ControleurModifierTournoiJoueurs());
    }
    @FXML
    private void onbtnModifierTerrains() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_TERRAINS, new ControleurModifierTournoiTerrrains());
    }
    @FXML
    private void onbtnModifierArbitres() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_ARBITRES, new ControleurModifierTournoiArbitres());
    }

}
