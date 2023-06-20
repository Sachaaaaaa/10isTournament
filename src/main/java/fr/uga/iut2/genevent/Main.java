package fr.uga.iut2.genevent;

import fr.uga.iut2.genevent.controleur.Controleur;
import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.Persisteur;
import java.io.IOException;
import java.time.LocalDate;

public class Main {

    public static final int EXIT_ERR_LOAD = 2;
    public static final int EXIT_ERR_SAVE = 3;

    public static void main(String[] args) {
        GenEvent genevent = new GenEvent();

/*
        try {
            //genevent = Persisteur.lireEtat();
            genevent = new GenEvent();
        }
        catch (Exception ignored){//ClassNotFoundException | IOException ignored) {
            System.err.println("Erreur irrécupérable pendant le chargement de l'état : fin d'exécution !");
            System.err.flush();
            System.exit(Main.EXIT_ERR_LOAD);
        }

*/


        // Ajout données pour test

        Tournoi t = genevent.creerTournoi("1","gap", LocalDate.parse("2008-01-01"));


        Terrain terrain = genevent.creerTerrain("1", 22);
        t.addTerrain(terrain);
        t.addTerrain(genevent.creerTerrain("2", 22));
        t.addTerrain(genevent.creerTerrain("3", 22));

        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t.addJoueur(genevent.creerJoueur("1","2",1, "2"));

        Arbitre arbitre = genevent.creerArbitre("1","2", "2");
        t.addArbitre(arbitre);


        Tournoi t2 = genevent.creerTournoi("1","gap", LocalDate.parse("2008-01-01"));

        t2.addTerrain(terrain);
        t2.addTerrain(genevent.creerTerrain("2", 22));

        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));
        t2.addJoueur(genevent.creerJoueur("1","2",1, "2"));

        t2.addArbitre(arbitre);


        try {
            t.generateMatchs();
            t2.generateMatchs();
        } catch (NombreJoueursException e) {
            throw new RuntimeException(e);
        } catch (MatchPasFiniException e) {
            throw new RuntimeException(e);
        } catch (NombreTerrainsException e) {
            throw new RuntimeException(e);
        } catch (NombreArbitresException e) {
            throw new RuntimeException(e);
        }

        Controleur controleur = new Controleur(genevent);
        // `Controleur.demarrer` garde le contrôle de l'exécution tant que
        // l'utilisa·teur/trice n'a pas saisi la commande QUITTER.
        controleur.demarrer();

        try {
            Persisteur.sauverEtat(genevent);
        }
        catch (IOException ignored) {
            System.err.println("Erreur irrécupérable pendant la sauvegarde de l'état : fin d'exécution !");
            System.err.flush();
            System.exit(Main.EXIT_ERR_SAVE);
        }
    }
}
