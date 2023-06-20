package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ControleurCréationTournoiEtape2 extends AbstractControleur {

    private Tournoi tournoi;
    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;


    @FXML private Button recherchePrenomEtape2;

    private ControleurCréationTournoiEtape1et2 controleurPrecedent;

    boolean validerEtape2 = false;

    public boolean getValiderEtape2(){
        return validerEtape2;
    }


    @FXML
    private VBox conteneurJoueurEtape2;

    public void init(ControleurMenuBar controleurMenuBar, ControleurCréationTournoiEtape1et2 controleurPrecedent){
        super.init(controleurMenuBar);
        this.controleurPrecedent = controleurPrecedent;
    }


    @FXML
    private void initialize(){
        /*
        VBox contentPane = new VBox();
        for (Joueur j :genevent.getJoueurs()) {
            contentPane.getChildren().add(new Text(j.getNom()));
        }
        conteneurJoueurEtape2.setContent(contentPane);*/
    }

    @FXML
    private void pageSuivanteEtape2(ActionEvent event) throws IOException {
        System.out.println("ddd");
        FXMLLoader etape1 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        etape1.setController(ctrl);
        ctrl.init(getControleurMenuBar(), this);

        getControleurMenuBar().setContent(etape1.load());
    }

    @FXML
    private void validerEtape2(ActionEvent event) throws IOException {
        System.out.println("etape2");
        this.validerEtape2=true;
    }
}
