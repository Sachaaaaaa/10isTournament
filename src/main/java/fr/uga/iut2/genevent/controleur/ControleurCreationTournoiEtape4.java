package fr.uga.iut2.genevent.controleur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class ControleurCreationTournoiEtape4 extends AbstractControleur {

    @FXML private TextField dateTournoi;


    @FXML private Button recherchePrenomEtape4;

    boolean validerEtape4 = false;

    public boolean getValiderEtape4(){
        return this.validerEtape4;
    }


    private ControleurCreationTournoiEtape1 etape1;
    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1){
        super.init(controleur);

        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }


    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
        this.validerEtape4=true;

        etape1.goToEtape5();

        // TODO Verifier
        etape1.getControleur(ControleurCreationTournoiEtape5.class).makeRecap();
    }

    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException{
        etape1.goToEtape2();
    }
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException{
        etape1.goToEtape3();
    }
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException{
        etape1.goToEtape4();
    }
}
