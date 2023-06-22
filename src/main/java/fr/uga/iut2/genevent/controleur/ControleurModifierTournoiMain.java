package fr.uga.iut2.genevent.controleur;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurModifierTournoiMain extends AbstractControleur{


    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    private void onbtnRetour() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI, new ListeTournoiControleur());
    }
    private void onbtnModifierJoueurs() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_JOUEURS, new ListeTournoiControleur());
    }
    private void onbtnModifierTerrains() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_TERRAINS, new ListeTournoiControleur());
    }
    private void onbtnArbitres() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_ARBITRES, new ListeTournoiControleur());
    }

}
