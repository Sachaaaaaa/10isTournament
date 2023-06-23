package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
import fr.uga.iut2.genevent.util.StopWatch;
import jdk.jshell.execution.Util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

class TournoiTest {

    private static void afficherBracket(Tournoi tournoi) {
        System.out.println("Affichage de " + tournoi.getMatchs().size() + " matchs");
        for (Match match : tournoi.getMatchs()) {
            System.out.println("Match " + match.getIdMatch() + ", " + match.getEtape() + " -> " + match.getJoueurA().getIdJoueur() + " vs " + match.getJoueurB().getIdJoueur() + " (" + match.getScore()[0] + "-" + match.getScore()[1] + ") >>> " + match.getTerrain().getNom() + " -- " + match.getArbitre().getNom());
        }
    }

    //TODO Vérifier nombre impaire de joueurs.
    @Test
    void generateMatch() throws NombreJoueursException, MatchPasFiniException, NombreTerrainsException, NombreArbitresException {
        assertThrows(NombreJoueursException.class, () -> {
            GenEvent genEvent = new GenEvent();
            Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
            TestUtils.populateTournoi(genEvent, tournoi, 0, 1, 1);
            tournoi.generateMatchs();
        }, "L'arborescence ne peut pas être créer s'il n'y a pas assez de joueurs");

        assertThrows(MatchPasFiniException.class, () -> {
            GenEvent genEvent = new GenEvent();
            Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
            TestUtils.populateTournoi(genEvent, tournoi, 16, 1, 1);
            tournoi.generateMatchs();
            tournoi.generateMatchs();
        }, "L'arborescence ne peut pas être créer si les matchs précedents n'ont pas été finis");

        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
        TestUtils.populateTournoi(genEvent, tournoi, 32, 1, 1);
        assertEquals(32, tournoi.getJoueurs().size(), "Le nombre de joueurs doit être égal à 128");

        StopWatch stopWatch = new StopWatch();


        int total = 0;
        for (int i = 32; i > 1; i/=2) {
            stopWatch.reset();
            stopWatch.start();

            tournoi.generateMatchs();
            System.out.println("Temps de création pour " + i + " joueurs : " + stopWatch.getTime() + "ms");

            assertEquals(i/2, tournoi.getMatchs().size() - total, "Le nombre de matchs doit être égal à " + i/2);
            TestUtils.fillEmptyMatchs(tournoi);

            total = tournoi.getMatchs().size();
        }

        afficherBracket(tournoi);
        System.out.println(total);

    }
}