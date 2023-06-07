package fr.uga.iut2.genevent.modele;

import static org.junit.jupiter.api.Assertions.*;

class JoueurTest {

    @org.junit.jupiter.api.Test
    void setPrenom() {
        // Test la condition "Majuscule"
        Joueur joueur = new Joueur("testmail@gmail.com", 0, "prenom", "Nom", 0);
        assertEquals("Prenom", joueur.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

        Joueur joueur2 = new Joueur("testmail@gmail.com", 0, "prenom-composé", "Nom", 0);
        assertEquals("Prenom-Composé", joueur2.getPrenom(), "Le prénom doit respecter la condition \"Majuscule\"");

    }

    @org.junit.jupiter.api.Test
    void setNom() {
        // Test la condition "Majuscule"
        Joueur joueur = new Joueur("testmail@gmail.com", 0, "Prenom", "nom", 0);
        assertEquals("Nom", joueur.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

        Joueur joueur2 = new Joueur("testmail@gmail.com", 0, "Prenom", "nom-composé", 0);
        assertEquals("Nom-Composé", joueur2.getNom(), "Le nom doit respecter la condition \"Majuscule\"");

    }
}