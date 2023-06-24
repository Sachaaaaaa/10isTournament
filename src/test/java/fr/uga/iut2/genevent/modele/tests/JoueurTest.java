package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.*;
import fr.uga.iut2.genevent.util.Utils;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class JoueurTest {

    @Test
    void setPrenom() {
        // Test la condition "Majuscule"
        Joueur joueur = new Joueur(0, "Nom", "prenom", 0, "mail@gmail.com");
        assertEquals("Prenom", joueur.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

        Joueur joueur2 = new Joueur(0, "Nom", "prenom-composé", 0, "mail@gmail.com");
        assertEquals("Prenom-Composé", joueur2.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

        Joueur joueur3 = new Joueur(0, "Nom", "PRENOM", 0, "mail@gmail.com");
        assertEquals("Prenom", joueur3.getPrenom(), "Le nom doit respecter la condition \"Majuscule\"");
    }

    @Test
    void setNom() {
        // Test la condition "Majuscule"
        Joueur joueur = new Joueur(0, "nom", "Prenom", 0, "mail@gmail.com");
        assertEquals("Nom", joueur.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

        Joueur joueur2 = new Joueur(0, "nom-composé", "Prenom", 0, "mail@gmail.com");
        assertEquals("Nom-Composé", joueur2.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

        Joueur joueur3 = new Joueur(0, "NOM", "Prenom", 0, "mail@gmail.com");
        assertEquals("Nom", joueur3.getNom(), "Le nom doit respecter la condition \"Majuscule\"");
    }

    @Test
    void isDisponible() {
        Joueur joueur = new Joueur(0, "NOM", "Prenom", 0, "mail@gmail.com");

        LocalDate date = LocalDate.of(2021, 1, 1);
        Match match = new Match(joueur, null, 0, date, null, null, null, 0);
        joueur.addMatch(match);

        assertFalse(joueur.isDisponible(date), "Le joueur ne doit pas être disponible à la date du match");
        assertTrue(joueur.isDisponible(date.plusDays(1)), "Le joueur doit être disponible à la date du match + 1 jour");
        assertTrue(joueur.isDisponible(date.minusDays(1)), "Le joueur doit être disponible à la date du match - 1 jour");
    }
}