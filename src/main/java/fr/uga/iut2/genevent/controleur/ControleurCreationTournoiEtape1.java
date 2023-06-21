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
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;

public class ControleurCreationTournoiEtape1 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;


    /**
     * Getter du tournoi, permet la récupération du tournoi depuis d'autres controleurs
     * @return
     */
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

        ControleurCreationTournoiEtape2 ctrl = new ControleurCreationTournoiEtape2();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));

        //Fait passer au controleur de l'étape suivante le controleur du menu latéral ainsi que ce controleur en tant que controleur precedent
        ctrl.init(getControleurMenuBar(), this);

        fxmlLoader.setController(ctrl);
        getControleurMenuBar().setContent(fxmlLoader.load());

        Utils.populateTournoi(this.getGenEvent(),this.tournoi,22,22,22);
    }


}
