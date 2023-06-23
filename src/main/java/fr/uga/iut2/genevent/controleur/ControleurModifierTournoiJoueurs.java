package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurModifierTournoiJoueurs extends AbstractControleur{
    private Tournoi tournoiSpecifique = null;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }
    @FXML
    private void OnClickRechercher(Event e) {

    }
    @FXML
    private void onbtnRetour() throws IOException {
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }


}
