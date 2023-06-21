package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.scene.control.MenuBar;

public abstract class AbstractControleur {
    private ControleurMenuBar controleurMenuBar;
    public ControleurMenuBar getControleurMenuBar() {
        return controleurMenuBar;
    }

    public GenEvent getGenEvent() {
        return controleurMenuBar.getGenEvent();
    }

    public void init(ControleurMenuBar controleur) {
        this.controleurMenuBar = controleur;
        // Par défaut, désactive la confirmation lors de changement de fenêtre
        this.controleurMenuBar.setConfirmation(false);
    }
}
