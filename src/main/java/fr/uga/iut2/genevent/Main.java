package fr.uga.iut2.genevent;

import fr.uga.iut2.genevent.controleur.Controleur;
import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.util.Log;
import fr.uga.iut2.genevent.util.Persisteur;
import java.io.IOException;

public class Main {

    public static final int EXIT_ERR_LOAD = 2;
    public static final int EXIT_ERR_SAVE = 3;

    public static void main(String[] args) {
        GenEvent genevent = null;



        try {
            genevent = Persisteur.lireEtat();
        }
        catch (Exception ignored){//ClassNotFoundException | IOException ignored) {
            System.err.println("Erreur irrécupérable pendant le chargement de l'état : fin d'exécution !");
            System.err.flush();
            //System.exit(Main.EXIT_ERR_LOAD);
            genevent = new GenEvent();
        }
        /*
        genevent.creerJoueur("Durand", "Théo", 0, "mail@mail.com");
        genevent.creerJoueur("Dubois", "Robert", 0, "mail@mail.com");
        genevent.creerJoueur("Durand", "Amélia", 1, "mail@mail.com");
        genevent.creerJoueur("Maillard", "Gaetan", 0, "mail@mail.com");
        genevent.creerJoueur("Louis", "Léo", 0, "mail@mail.com");
        genevent.creerJoueur("Dupont", "Sacha", 0, "mail@mail.com");
        genevent.creerJoueur("Petit", "Sacha", 0, "mail@mail.com");
        genevent.creerJoueur("Moraud", "Thomas", 0, "mail@mail.com");
        genevent.creerJoueur("Lefevre", "Mathéo", 0, "mail@mail.com");
        genevent.creerJoueur("Rouxq", "Mathis", 0, "mail@mail.com");
        */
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
