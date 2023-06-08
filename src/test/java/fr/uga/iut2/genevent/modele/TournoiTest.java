package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class TournoiTest {

    private static void afficherBracket(Tournoi tournoi) {
        System.out.println("Affichage de " + tournoi.getMatchs().size() + " matchs");
        for (Match match : tournoi.getMatchs()) {
            System.out.println("Match " + match.getIdMatch() + ", " + match.getEtape() + " -> " + match.getJoueurA().getIdJoueur() + " vs " + match.getJoueurB().getIdJoueur() + " (" + match.getScore()[0] + "-" + match.getScore()[1] + ") >>> ");
        }
    }


    //TODO Vérifier nombre impaire de joueurs.
    @Test
    void generateMatch() throws NombreJoueursException, MatchPasFiniException {
        GenEvent genEvent = new GenEvent();

        Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
        TestUtils.populateTournoi(genEvent, tournoi, 16);

        tournoi.generateMatchs();
        TestUtils.fillEmptyMatchs(tournoi);
        tournoi.generateMatchs();
        TestUtils.fillEmptyMatchs(tournoi);
        tournoi.generateMatchs();
        TestUtils.fillEmptyMatchs(tournoi);
        tournoi.generateMatchs();
        TestUtils.fillEmptyMatchs(tournoi);

        afficherBracket(tournoi);
    }
}