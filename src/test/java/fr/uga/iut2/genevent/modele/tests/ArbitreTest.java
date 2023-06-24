package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.*;
import fr.uga.iut2.genevent.util.Utils;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ArbitreTest {

    @Test
    void setPrenom() {
        // Test la condition "Majuscule"
        Arbitre arbitre = new Arbitre(0, "Nom", "prenom", "mail@gmail.com");
        assertEquals("Prenom", arbitre.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

        Arbitre joueur2 = new Arbitre(0, "Nom", "prenom-composé", "mail@gmail.com");
        assertEquals("Prenom-Composé", joueur2.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

        Arbitre joueur3 = new Arbitre(0, "Nom", "PRENOM", "mail@gmail.com");
        assertEquals("Prenom", joueur3.getPrenom(), "Le nom doit respecter la condition \"Majuscule\"");
    }

    @Test
    void setNom() {
        // Test la condition "Majuscule"
        Arbitre arbitre = new Arbitre(0, "nom", "Prenom", "mail@gmail.com");
        assertEquals("Nom", arbitre.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

        Arbitre arbitre2 = new Arbitre(0, "nom-composé", "Prenom", "mail@gmail.com");
        assertEquals("Nom-Composé", arbitre2.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

        Arbitre arbitre3 = new Arbitre(0, "NOM", "Prenom", "mail@gmail.com");
        assertEquals("Nom", arbitre3.getNom(), "Le nom doit respecter la condition \"Majuscule\"");
    }

    @Test
    void isDisponible() {
        Arbitre arbitre = new Arbitre(0, "NOM", "Prenom", "mail@gmail.com");

        LocalDate date = LocalDate.of(2021, 1, 1);
        Match match = new Match(null, null, 0, date, arbitre, null, null, 0);
        arbitre.addMatch(match);

        assertFalse(arbitre.isDisponible(date), "L'arbitre ne doit pas être disponible à la date du match");
        assertTrue(arbitre.isDisponible(date.plusDays(1)), "L'arbitre doit être disponible à la date du match + 1 jour");
        assertTrue(arbitre.isDisponible(date.minusDays(1)), "L'arbitre doit être disponible à la date du match - 1 jour");
    }
}