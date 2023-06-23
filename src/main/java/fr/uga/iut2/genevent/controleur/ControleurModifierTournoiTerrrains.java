package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;

import java.io.IOException;

public class ControleurModifierTournoiTerrrains extends AbstractControleur{
    private Tournoi tournoiSpecifique = null;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }
    @FXML
    private void onbtnRetour() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_MAIN, new ControleurModifierTournoiMain());
    }
}
