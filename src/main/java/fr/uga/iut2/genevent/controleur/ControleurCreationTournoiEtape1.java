package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class ControleurCreationTournoiEtape1 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;


    private ArrayList<AbstractControleur> controleurs = new ArrayList<>();

    public Tournoi getTournoi(){
        return this.tournoi;
    }

    /**
     * Fonction d'initialisation, permet de passer le contrôleur du menu latéral
     * @param controleur controleur du menu latéral
     */
    @Override
    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);

        enrengistrerControleur(this);
    }

    public void enrengistrerControleur(AbstractControleur controleur) {
        this.controleurs.add(controleur);
    }

    public <T extends AbstractControleur> T getControleur(Class<T> tClass) {
        for (AbstractControleur controleur : this.controleurs) {
            if (controleur.getClass() == tClass) {
                return (T)controleur ;
            }
        }
        return null;
    }
    @FXML
    public void initialize(){
        // Créer un tournoi.
        Utils.populateTournoi(getGenEvent(), Utils.generateRandomTournoi(getGenEvent()), 15, 4 ,2);
    }

    /**
     * Méthode de validation de la création du tournoi
     * @param event
     * @throws IOException
     */
    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        //DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        //Créer le tournoi a partir des infos entrées par l'utilisateur
        this.tournoi = getGenEvent().creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse("2001-01-01"));

        goToEtape2();
    }

    public void goToEtape2() throws IOException {
        FXMLLoader etape2 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));

        ControleurCreationTournoiEtape2 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape2.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape2();
            controleur.init(getControleurMenuBar(), this);
        }

        etape2.setController(controleur);
        getControleurMenuBar().setContent(etape2.load());
    }

    public void goToEtape3() throws IOException {
        FXMLLoader etape3 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        ControleurCreationTournoiEtape3 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape3.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape3();
            controleur.init(getControleurMenuBar(), this);
        }

        etape3.setController(controleur);
        getControleurMenuBar().setContent(etape3.load());
    }

    public void goToEtape4() throws  IOException {
        FXMLLoader etape4 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        ControleurCreationTournoiEtape4 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape4.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape4();
            controleur.init(getControleurMenuBar(), this);
        }

        etape4.setController(controleur);
        getControleurMenuBar().setContent(etape4.load());

    }


    public void goToEtape5() throws IOException {
        FXMLLoader etape5 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml"));

        ControleurCreationTournoiEtape5 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape5.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape5();
            controleur.init(getControleurMenuBar(), this);
        }

        etape5.setController(controleur);
        getControleurMenuBar().setContent(etape5.load());

    }
}
