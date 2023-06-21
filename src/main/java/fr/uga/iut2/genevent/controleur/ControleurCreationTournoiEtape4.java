package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurCreationTournoiEtape4 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();

    @FXML private Button recherchePrenomEtape4;

    boolean validerEtape4 = false;

    @FXML
    private VBox conteneurJoueurEtape4;

    public boolean getValiderEtape4(){
        return this.validerEtape4;
    }


    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape3 controlleurPrecedent){
        super.init(controleur);
        this.controlleurPrecedent=controlleurPrecedent;


        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }


    private ControleurCreationTournoiEtape3 controlleurPrecedent;

    @FXML
    private void initialize(){

        if(checkBoxes.isEmpty()) { //si aucunes checkbox sauvegardés
            //pour chaque joueurs dans l'appli, on créer une checkbox a son nom, on l'ajoute a l'arraylist contenant les checkbox saugardés et on l'affiche
            for (Arbitre a : getGenEvent().getArbitres()) {
                CheckBox checkBox = new CheckBox(a.getNom());
                checkBoxes.add(checkBox);
                //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
                checkBox.setOnAction(event -> {
                    if (checkBox.isSelected()) {
                        tournoi.addArbitre(a);
                    } else {
                        tournoi.removeArbitre(a);
                    }
                });
                conteneurJoueurEtape4.getChildren().add(checkBox);
            }
        } else {
            //Affiche les checkbox sauvegardés
            for (CheckBox c:checkBoxes) {
                conteneurJoueurEtape4.getChildren().add(c);
            }
        }
    }
    public ControleurCreationTournoiEtape3 getControlleurPrecedent(){
        return this.controlleurPrecedent;
    }


    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
        this.validerEtape4=true;
        System.out.println("etape4");
        FXMLLoader etape5 = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-5.fxml"));

        ControleurCreationTournoiEtape5 ctrl = new ControleurCreationTournoiEtape5();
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
