package fr.uga.iut2.genevent.controleur;

import java.io.IOException;

public class ControleurModifierTournoiJoueurs extends AbstractControleur{


    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }
    private void onbtnRetour() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_MAIN, new ControleurListeJoueurs());
    }
}
