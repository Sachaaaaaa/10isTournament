package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurCréationTournoiEtape5 extends AbstractControleur {

    private Tournoi tournoi;


    @FXML private Button boutonValiderEtape5;
    @FXML private TextArea recap;

    private ControleurCréationTournoiEtape4 controlleurPrecedent;


    @FXML
    private void validerEtape5(ActionEvent event) throws IOException {
        if (this.controlleurPrecedent.getValiderEtape4() && this.controlleurPrecedent.getControlleurPrecedent().getValiderEtape3() && this.controlleurPrecedent.getControlleurPrecedent().getControlleurPrecedent().getValiderEtape2()){
            getControleurMenuBar().loadContent("/fr/uga/iut2/genevent/vue/home-final.fxml",new HomeFinalControleur());
        } else {
            System.out.println("pas validay");
        }
    }

    public void init(ControleurMenuBar controleur, ControleurCréationTournoiEtape4 controlleurPrecedent){
        super.init(controleur);
        this.controlleurPrecedent=controlleurPrecedent;

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    @FXML
    private void pagePrecedenteEtape5(ActionEvent event) throws IOException {
        FXMLLoader etape4 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-4.fxml"));

        etape4.setController(this.controlleurPrecedent);

        getControleurMenuBar().setContent(etape4.load());
    }

    public void makeRecap(){
        recap.setText("Recapitulatif du Tournois : \n \n"+"Nom : "+tournoi.getNom()+" \n"+ "Lieu : "+tournoi.getLieu()+" \n"+ "Date : "+tournoi.getDate()+"" +
                "\n\nLes Joueurs : "+tournoi.getJoueurs().size()+"\n");
        for (Joueur joueur: tournoi.getJoueurs()
             ) {
            recap.setText(recap.getText()+"-"+joueur.getPrenom()+" "+joueur.getNom()+"\n");
        }

        recap.setText(recap.getText()+"\nLes arbitres : "+tournoi.getArbitres().size()+"\n");
        for (Arbitre arbitre: tournoi.getArbitres()
        ) {
            recap.setText(recap.getText()+"-"+arbitre.getPrenom()+" "+arbitre.getNom()+"\n");
        }

        recap.setText(recap.getText()+"\nLes terrains : "+tournoi.getTerrains().size()+"\n");
        for (Terrain terrain: tournoi.getTerrains()
        ) {
            recap.setText(recap.getText()+"-"+terrain.getNom()+" : "+terrain.getNbSpectateur()+"\n");
        }

    }

}
