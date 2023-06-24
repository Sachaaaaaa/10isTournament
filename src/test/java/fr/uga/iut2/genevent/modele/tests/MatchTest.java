package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Match;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {

    @Test
    void getGagnant() {
        Joueur joueurA = new Joueur(0, "JoueurA", "prenom", 0, "mail@mail.com");
        Joueur JoueurB = new Joueur(1, "JoueurB", "prenom", 0, "mail@mail.com");

        Match match = new Match(joueurA, JoueurB, 0, null, null, null, null, 0);
        match.setScore(1, 0);

        assertEquals(joueurA, match.getGagnant(), "Le joueur A doit être le gagnant");
    }

    @Test
    void getPerdant() {
        Joueur joueurA = new Joueur(0, "JoueurA", "prenom", 0, "mail@mail.com");
        Joueur JoueurB = new Joueur(1, "JoueurB", "prenom", 0, "mail@mail.com");

        Match match = new Match(joueurA, JoueurB, 0, null, null, null, null, 0);
        match.setScore(4, 5);

        assertEquals(joueurA, match.getPerdant(), "Le joueur A doit être le perdant");
    }

    @Test
    void getScore() {
        Match match = new Match(null, null, 0, null, null, null, null, 0);
        match.setScore(4, 5);
        assertEquals(4, match.getScore()[0], "Le score du joueur A doit être 4");
        assertEquals(5, match.getScore()[1], "Le score du joueur B doit être 5");
    }
}