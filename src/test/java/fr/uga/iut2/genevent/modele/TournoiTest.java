package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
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

        /*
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

         */
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = TestUtils.generateRandomTournoi(genEvent);
        TestUtils.populateTournoi(genEvent, tournoi, 22, 2, 2);
        tournoi.generateMatchs();
        System.out.println(tournoi.getMatchs().size());
    }
}