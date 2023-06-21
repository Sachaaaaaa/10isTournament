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

public class ControleurCréationTournoiEtape3 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    @FXML private Button recherchePrenomEtape3;

    boolean validerEtape3 = false;

    public boolean getValiderEtape3(){
        return validerEtape3;
    }

    @FXML
    private void validerEtape3(ActionEvent event) throws IOException {
        this.validerEtape3=true;
        System.out.println("etape3");
    }

    public void init(ControleurMenuBar controleur, ControleurCréationTournoiEtape2 controlleurPrecedent){
        super.init(controleur);
        this.controlleurPrecedent=controlleurPrecedent;

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }


    private ControleurCréationTournoiEtape2 controlleurPrecedent;


    public ControleurCréationTournoiEtape2 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        FXMLLoader etape4 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        ControleurCréationTournoiEtape4 ctrl = new ControleurCréationTournoiEtape4();
        etape4.setController(ctrl);
        ctrl.init(getControleurMenuBar(), this);

        getControleurMenuBar().setContent(etape4.load());
    }

    @FXML
    private void pagePrecedenteEtape3(ActionEvent event) throws IOException {
        FXMLLoader etape2 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));

        etape2.setController(this.controlleurPrecedent);

        getControleurMenuBar().setContent(etape2.load());
    }
}
