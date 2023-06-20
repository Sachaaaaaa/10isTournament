package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;

public abstract class AbstractControleur {
    protected GenEvent genEvent;

    public void init(GenEvent genEvent) {
        this.genEvent = genEvent;
    }
}
