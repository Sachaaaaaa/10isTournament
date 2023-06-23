package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import org.junit.jupiter.api.Test;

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
    void addMatch() {
    }

    @Test
    void addTournoi() {
        GenEvent genEvent = new GenEvent();


    }
}