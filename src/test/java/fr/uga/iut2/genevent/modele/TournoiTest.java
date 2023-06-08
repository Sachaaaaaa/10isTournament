package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class TournoiTest {

    @Test
    void generateMatch() throws NombreJoueursException {
        GenEvent genEvent = new GenEvent();

        Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
        TestUtils.populateTournoi(genEvent, tournoi, 16);



        ArrayList<Match> matches = tournoi.generateMatchs();
        TestUtils.fillEmptyMatchs(tournoi);
    }
}