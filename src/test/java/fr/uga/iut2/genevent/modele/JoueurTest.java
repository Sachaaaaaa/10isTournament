package fr.uga.iut2.genevent.modele;

import static org.junit.jupiter.api.Assertions.*;

class JoueurTest {

    @org.junit.jupiter.api.Test
    void setPrenom() {
        // Test la condition "Majuscule"
        Joueur joueur = new Joueur("testmail@gmail.com", 0, "prenom", "Nom", 0);
        assertEquals(joueur.getPrenom(), "Prenom");

    }

    @org.junit.jupiter.api.Test
    void setNom() {
    }
}