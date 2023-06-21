package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class ControleurCreationTournoiEtape3 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    @FXML private Button recherchePrenomEtape3;

    boolean validerEtape3 = false;

    private ControleurCreationTournoiEtape1 etape1;

    public boolean getValiderEtape3(){
        return validerEtape3;
    }

    @FXML
    private void validerEtape3(ActionEvent event) throws IOException {
        this.validerEtape3=true;
        System.out.println("etape3");
    }

    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1){
        super.init(controleur);
        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }





    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    @FXML
    private void pagePrecedenteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape2();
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
