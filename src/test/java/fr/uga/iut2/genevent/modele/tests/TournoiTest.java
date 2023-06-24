package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.exceptions.*;
import fr.uga.iut2.genevent.modele.*;
import fr.uga.iut2.genevent.util.Utils;
import jdk.jshell.execution.Util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class TournoiTest {

    private static void TestNombreMatch(int numJoueurs, int ...attendus) throws Exception {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);
        Utils.populateTournoi(genEvent, tournoi, numJoueurs, 1, 1);

        for (int i = 0; i < attendus.length; i++) {
            TreeSet<Match> matchs = tournoi.generateMatchs();
            assertEquals(attendus[i], matchs.size(), "Le nombre de matchs doit être égal à " + attendus[i] + " pour l'étape " + i + " avec " + numJoueurs + " joueurs");
            Utils.fillEmptyMatchs(tournoi);
        }

        assertThrows(TournoiFiniException.class, tournoi::generateMatchs, "Le tournoi doit être fini");

        HashMap<Integer, TreeSet<Match>> matchsParEtape = tournoi.getMatchsParEtape();
        Set<Integer> keys = matchsParEtape.keySet();
        // Conversion des clés en une liste
        ArrayList<Integer> keysList = new ArrayList<>(keys);
        // Inversion de l'ordre des éléments dans la liste
        Collections.sort(keysList);
        Collections.reverse(keysList);

        for (int i = 0; i < attendus.length; i++) {
            assertEquals(attendus[i], matchsParEtape.get(keysList.get(i)).size(), "Le nombre de matchs doit être égal à " + attendus[i] + " pour l'étape " + i + " avec " + numJoueurs + " joueurs");
        }
    }

    @Test
    void generateMatchEtGetMatchParEtape() throws Exception {
        assertThrows(NombreJoueursException.class, () -> {
            for (int i = 0; i < Tournoi.MIN_JOUEUR_TOURNOI; i++) {
                GenEvent genEvent = new GenEvent();
                Tournoi tournoi = Utils.generateRandomTournoi(genEvent);
                Utils.populateTournoi(genEvent, tournoi, i, 1, 1);
                tournoi.generateMatchs();
            }

        }, "L'arborescence ne peut pas être créée s'il n'y a pas assez de joueurs");

        assertThrows(NombreArbitresException.class, () ->{
            GenEvent genEvent = new GenEvent();
            Tournoi tournoi = Utils.generateRandomTournoi(genEvent);
            Utils.populateTournoi(genEvent, tournoi, 16, 0, 1);
            tournoi.generateMatchs();
        }, "L'arborescence ne peut pas être créée s'il n'y a pas assez d'arbitres");

        assertThrows(NombreTerrainsException.class, () -> {
            GenEvent genEvent = new GenEvent();
            Tournoi tournoi = Utils.generateRandomTournoi(genEvent);
            Utils.populateTournoi(genEvent, tournoi, 16, 1, 0);
            tournoi.generateMatchs();
        }, "L'arborescence ne peut pas être créée s'il n'y a pas assez de terrains");


        assertThrows(MatchPasFiniException.class, () -> {
            GenEvent genEvent = new GenEvent();
            Tournoi tournoi = Utils.generateRandomTournoi(genEvent);
            Utils.populateTournoi(genEvent, tournoi, 16, 1, 1);
            tournoi.generateMatchs();
            tournoi.generateMatchs();
        }, "L'arborescence ne peut pas être créée si les matchs précédents n'ont pas été finis");

        TestNombreMatch(8, 4, 2, 1);
        TestNombreMatch(9, 4, 2, 1, 1);
        TestNombreMatch(22, 11, 5, 3, 1, 1);
        TestNombreMatch(29, 14, 7, 4, 2, 1);
        TestNombreMatch(31, 15, 8, 4, 2, 1);
        TestNombreMatch(32, 16, 8, 4, 2, 1);
        TestNombreMatch(64, 32, 16, 8, 4, 2, 1);
        TestNombreMatch(128, 64, 32, 16, 8, 4, 2, 1);
        TestNombreMatch(256, 128, 64, 32, 16, 8, 4, 2, 1);
        TestNombreMatch(512, 256, 128, 64, 32, 16, 8, 4, 2, 1);
    }

    @Test
    void addJoueur() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Joueur joueur = Utils.generateRandomJoueur(genEvent);
            tournoi.addJoueur(joueur);
            assertTrue(tournoi.getJoueurs().contains(joueur), "Le joueur doit être dans la liste des joueurs");
        }
    }

    @Test
    void addArbitre() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Arbitre arbitre = Utils.generateRandomArbitre(genEvent);
            tournoi.addArbitre(arbitre);

            assertTrue(tournoi.getArbitres().contains(arbitre), "L'arbitre doit être dans la liste des arbitres");
        }
    }

    @Test
    void addTerrain() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Terrain terrain = Utils.generateRandomTerrain(genEvent);
            tournoi.addTerrain(terrain);
            assertTrue(tournoi.getTerrains().contains(terrain), "Le terrain doit être dans la liste des terrains");
        }
    }

    @Test
    void getJoueurs() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Joueur joueur = Utils.generateRandomJoueur(genEvent);
            tournoi.addJoueur(joueur);
        }

        assertEquals(16, tournoi.getJoueurs().size(), "Le nombre de joueurs doit être égal à 16");
    }

    @Test
    void getArbitres() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Arbitre arbitre = Utils.generateRandomArbitre(genEvent);
            tournoi.addArbitre(arbitre);
        }

        assertEquals(16, tournoi.getArbitres().size(), "Le nombre d'arbitres doit être égal à 16");
    }

    @Test
    void getTerrains() {
        GenEvent genEvent = new GenEvent();
        Tournoi tournoi = Utils.generateRandomTournoi(genEvent);

        for (int i = 0; i < 16; i++) {
            Terrain terrain = Utils.generateRandomTerrain(genEvent);
            tournoi.addTerrain(terrain);
        }

        assertEquals(16, tournoi.getTerrains().size(), "Le nombre de terrains doit être égal à 16");
    }

}