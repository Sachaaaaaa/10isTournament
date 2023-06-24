package fr.uga.iut2.genevent.modele.tests;

import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.modele.Terrain;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TerrainTest {

    @Test
    void getMatchs() {
        Terrain terrain = new Terrain(0, "Terrain", "Adresse", 1500);

        Match match = new Match(null, null, 0, LocalDate.now(), null, terrain, null, 0);
        terrain.addMatch(match);

        assertEquals(1, terrain.getMatchs().size(), "Le terrain doit avoir 1 match");
    }


    @Test
    void isDisponible() {
        Terrain terrain = new Terrain(0, "Terrain", "Adresse", 1500);

        LocalDate date = LocalDate.of(2021, 1, 1);
        Match match = new Match(null, null, 0, date, null, terrain, null, 0);
        terrain.addMatch(match);

        assertFalse(terrain.isDisponible(date), "Le terrain ne doit pas être disponible à la date du match");
        assertTrue(terrain.isDisponible(date.plusDays(1)), "Le terrain doit être disponible à la date du match + 1 jour");
        assertTrue(terrain.isDisponible(date.minusDays(1)), "Le terrain doit être disponible à la date du match - 1 jour");
    }
}