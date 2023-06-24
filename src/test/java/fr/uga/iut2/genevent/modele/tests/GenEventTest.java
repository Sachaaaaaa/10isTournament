package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.*;
import fr.uga.iut2.genevent.util.Utils;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GenEventTest {

    @Test
    void getTerrains() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Terrain> terrainsCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Terrain terrain = genEvent.creerTerrain("Terrain" + i, "Adresse" + i, 100);
            terrainsCreee.add(terrain);
        }

        assertEquals(terrainsCreee.size(), genEvent.getTerrains().size(), "Le nombre de terrain doit être égale à 32");
        for (Terrain terrain : terrainsCreee) {
            assertTrue(genEvent.getTerrains().contains(terrain), "Le terrain doit être présent dans la liste des terrains");
        }
    }

    @Test
    void getTerrain() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Terrain> terrainsCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Terrain terrain = genEvent.creerTerrain("Terrain" + i, "Adresse" + i, 100);
            terrainsCreee.add(terrain);
        }

        for (Terrain terrain : terrainsCreee) {
            assertEquals(terrain, genEvent.getTerrain(terrain.getIdTerrain()), "Le terrain doit être présent dans la liste des terrains");
        }
    }

    @Test
    void getJoueurs() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Joueur> joueursCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Joueur joueur = genEvent.creerJoueur("Joueur" + i, "Prenom" + i, 0, "Mail" + i);
            joueursCreee.add(joueur);
        }

        assertEquals(joueursCreee.size(), genEvent.getJoueurs().size(), "Le nombre de joueur doit être égale à 32");
        for (Joueur joueur : joueursCreee) {
            assertTrue(genEvent.getJoueurs().contains(joueur), "Le joueur doit être présent dans la liste des joueurs");
        }
    }

    @Test
    void getJoueur() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Joueur> joueursCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Joueur joueur = genEvent.creerJoueur("Joueur" + i, "Prenom" + i, 0, "Mail" + i);
            joueursCreee.add(joueur);
        }

        for (Joueur joueur : joueursCreee) {
            assertEquals(joueur, genEvent.getJoueur(joueur.getIdJoueur()), "Le joueur doit être présent dans la liste des joueurs");
        }
    }

    @Test
    void getArbitres() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Arbitre> arbitresCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Arbitre arbitre = genEvent.creerArbitre("Arbitre" + i, "Prenom" + i, "Mail" + i);
            arbitresCreee.add(arbitre);
        }

        assertEquals(arbitresCreee.size(), genEvent.getArbitres().size(), "Le nombre d'arbitre doit être égale à 32");
        for (Arbitre arbitre : arbitresCreee) {
            assertTrue(genEvent.getArbitres().contains(arbitre), "L'arbitre doit être présent dans la liste des arbitres");
        }
    }

    @Test
    void getArbitre() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Arbitre> arbitresCreee = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            Arbitre arbitre = genEvent.creerArbitre("Arbitre" + i, "Prenom" + i, "Mail" + i);
            arbitresCreee.add(arbitre);
        }

        for (Arbitre arbitre : arbitresCreee) {
            assertEquals(arbitre, genEvent.getArbitre(arbitre.getIdArbitre()), "L'arbitre doit être présent dans la liste des arbitres");
        }
    }

    @Test
    void getTournois() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Tournoi> tournoisCreee = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            Tournoi tournoi = genEvent.creerTournoi("Tournoi" + i, "Adresse" + i, LocalDate.now());
            tournoisCreee.add(tournoi);
        }

        assertEquals(tournoisCreee.size(), genEvent.getTournois().size(), "Le nombre de tournoi doit être égale à 4");
        for (Tournoi tournoi : tournoisCreee) {
            assertTrue(genEvent.getTournois().contains(tournoi), "Le tournoi doit être présent dans la liste des tournois");
        }
    }

    @Test
    void getTournoi() {
        GenEvent genEvent = new GenEvent();
        ArrayList<Tournoi> tournoisCreee = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            Tournoi tournoi = genEvent.creerTournoi("Tournoi" + i, "Adresse" + i, LocalDate.now());
            tournoisCreee.add(tournoi);
        }

        for (Tournoi tournoi : tournoisCreee) {
            assertEquals(tournoi, genEvent.getTournoi(tournoi.getIdTournoi()), "Le tournoi doit être présent dans la liste des tournois");
        }
    }

    @Test
    void creerTournoi() {
        Set<Integer> ids = new HashSet<>();

        GenEvent genEvent = new GenEvent();
        for (int i = 0; i < 100; i++) {
            Tournoi tournoi = genEvent.creerTournoi("Tournoi" + i, "Adresse" + i, LocalDate.now());
            assertTrue(ids.add(tournoi.getIdTournoi()), "L'id du tournoi doit être unique");
        }
    }

    @Test
    void creerMatch() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = genEvent.creerTournoi("Tournoi", "Adresse", LocalDate.now());

        Arbitre arbitre = genEvent.creerArbitre("Arbitre", "Prenom", "Mail");
        Joueur joueur1 = genEvent.creerJoueur("Joueur1", "Prenom1", 0, "Mail1");
        Joueur joueur2 = genEvent.creerJoueur("Joueur2", "Prenom2", 0, "Mail2");
        Terrain terrain = genEvent.creerTerrain("Terrain", "Adresse", 1500);

        Match match = genEvent.creerMatch(tournoi, joueur1, joueur2, 0, LocalDate.now(), arbitre, terrain);

        assertTrue(arbitre.getMatchs().contains(match), "Le match doit être présent dans la liste des matchs de l'arbitre");
        assertTrue(joueur1.getMatchs().contains(match), "Le match doit être présent dans la liste des matchs du joueur 1");
        assertTrue(joueur2.getMatchs().contains(match), "Le match doit être présent dans la liste des matchs du joueur 2");
        assertTrue(terrain.getMatchs().contains(match), "Le match doit être présent dans la liste des matchs du terrain");
    }

    @Test
    void removeArbitre() {
        GenEvent genEvent = new GenEvent();
        Arbitre arbitre = genEvent.creerArbitre("Arbitre", "Prenom", "Mail");
        genEvent.removeArbitre(arbitre.getIdArbitre());

        assertFalse(genEvent.getArbitres().contains(arbitre), "L'arbitre ne doit plus être présent dans la liste des arbitres");
    }

    @Test
    void removeJoueur() {
        GenEvent genEvent = new GenEvent();
        Joueur joueur = genEvent.creerJoueur("Joueur", "Prenom", 0, "Mail");
        genEvent.removeJoueur(joueur.getIdJoueur());

        assertFalse(genEvent.getJoueurs().contains(joueur), "Le joueur ne doit plus être présent dans la liste des joueurs");
    }

    @Test
    void removeTerrain() {
        GenEvent genEvent = new GenEvent();
        Terrain terrain = genEvent.creerTerrain("Terrain", "Adresse", 1);
        genEvent.removeTerrain(terrain.getIdTerrain());

        assertFalse(genEvent.getTerrains().contains(terrain), "Le terrain ne doit plus être présent dans la liste des terrains");
    }

    @Test
    void removeTounoi() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = genEvent.creerTournoi("Tournoi", "Adresse", LocalDate.now());
        genEvent.removeTounoi(tournoi.getIdTournoi());

        assertFalse(genEvent.getTournois().contains(tournoi), "Le tournoi ne doit plus être présent dans la liste des tournois");
    }
}