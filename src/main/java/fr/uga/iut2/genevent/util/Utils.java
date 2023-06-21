package fr.uga.iut2.genevent.util;

import fr.uga.iut2.genevent.modele.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Utils {
    /**
     * Met une majuscule au début de la String donnée et met le reste en minuscule.
     * @param texte texte
     * @return Texte donné en format "Majuscule"
     */
    public static String toMajuscule(String texte) {
        if (texte == null || texte.isBlank() || texte.isEmpty()) {
            return "";
        }

        StringBuilder builder = new StringBuilder(texte.toLowerCase());
        // Met la première lettre en MAJUSCULE
        builder.setCharAt(0, Character.toUpperCase(texte.charAt(0)));


        for (int i = 1; i < texte.length() - 1; i++) {
            // S'il y a un tiret, met la lettre après en majuscule
            if (builder.charAt(i - 1) == '-') {
                builder.setCharAt(i, Character.toUpperCase(builder.charAt(i)));
            }
        }


        return builder.toString();
    }

    static ArrayList<String> noms = new ArrayList<>(Arrays.asList("Lucas", "Emma", "Liam", "Olivia", "Noah", "Ava", "Benjamin", "Sophia", "Ethan", "Isabella", "Jackson", "Mia", "Aiden", "Charlotte", "Mason", "Amelia", "Caden", "Harper", "Logan", "Evelyn", "Elijah", "Abigail", "Oliver", "Emily", "Jacob", "Elizabeth", "William", "Sofia", "Michael", "Avery", "Alexander", "Ella", "James", "Scarlett", "Benjamin", "Grace", "Victoria", "Jack", "Chloe", "Daniel", "Madison", "Henry", "Aria", "Joseph", "Lily", "Samuel", "Zoe", "David", "Penelope"));


    public static Joueur generateRandomJoueur(GenEvent genEvent) {
        return genEvent.creerJoueur(noms.get((int)(Math.random() * noms.size())), noms.get((int)(Math.random() * noms.size())), 0, "mail@mail.com"); // Pas très aléatoire pour l'instant
    }
    public static Arbitre generateRandomArbitre(GenEvent genEvent) {
        return genEvent.creerArbitre(noms.get((int)(Math.random() * noms.size())), noms.get((int)(Math.random() * noms.size())), "mail@mail.com"); // Pas très aléatoire pour l'instant
    }
    public static Terrain generateRandomTerrain(GenEvent genEvent) {
        return genEvent.creerTerrain(noms.get((int)(Math.random() * noms.size())), "adresse", 1500);
    }
    public static Tournoi generateRandomTournoi(GenEvent genEvent) {
        return genEvent.creerTournoi("Tournoi de " + noms.get((int)(Math.random() * noms.size())), "Grenoble", LocalDate.now());
    }
    public static void populateTournoi(GenEvent genEvent, Tournoi tournoi, int nbJoueurs, int nbArbitres, int nbTerrains) {
        for (int i = 0; i < nbJoueurs; i++) {
            Joueur joueur = generateRandomJoueur(genEvent);
            tournoi.addJoueur(joueur);
        }

        for (int i = 0; i < nbArbitres; i++) {
            Arbitre arbitre = generateRandomArbitre(genEvent);
            tournoi.addArbitre(arbitre);
        }

        for (int i = 0; i < nbTerrains; i++) {
            Terrain terrain = generateRandomTerrain(genEvent);
            tournoi.addTerrain(terrain);
        }
    }

    public static void fillEmptyMatchs(Tournoi tournoi) {
        Random random = new Random();
        for (Match match : tournoi.getMatchs()) {
            if (match.getGagnant() != null) {
                continue;
            }


            int scoreA = random.nextInt(10);
            int scoreB = random.nextInt(10);
            if (scoreA == scoreB) { // Pas d'égalité.
                scoreA++;
            }

            match.setScore(scoreA, scoreB);
        }
    }
}
