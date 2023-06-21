package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurCréationTournoiEtape4 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;


    @FXML private Button recherchePrenomEtape4;

    boolean validerEtape4 = false;

    public boolean getValiderEtape4(){
        return this.validerEtape4;
    }


    public void init(ControleurMenuBar controleur, ControleurCréationTournoiEtape3 controlleurPrecedent){
        super.init(controleur);
        this.controlleurPrecedent=controlleurPrecedent;


        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }


    private ControleurCréationTournoiEtape3 controlleurPrecedent;


    public ControleurCréationTournoiEtape3 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
        this.validerEtape4=true;
        System.out.println("etape4");
        FXMLLoader etape5 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml"));

        ControleurCréationTournoiEtape5 ctrl = new ControleurCréationTournoiEtape5();
        etape5.setController(ctrl);
        ctrl.init(getControleurMenuBar(), this);

        getControleurMenuBar().setContent(etape5.load());

        // TODO Verifier
        ctrl.makeRecap();
    }

    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {
        FXMLLoader etape3 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        etape3.setController(this.controlleurPrecedent);

        getControleurMenuBar().setContent(etape3.load());
    }
}
