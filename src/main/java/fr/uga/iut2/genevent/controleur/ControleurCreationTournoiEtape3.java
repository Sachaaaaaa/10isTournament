package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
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

public class ControleurCreationTournoiEtape3 extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private TextField dateTournoi;

    @FXML private Button recherchePrenomEtape3;

    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();
    boolean validerEtape3 = false;

    private ControleurCreationTournoiEtape1 etape1;

    public boolean getValiderEtape3(){
        return validerEtape3;
    }


    public void setControlleurSuivant(ControleurCreationTournoiEtape4 ctrl){
        this.controlleurSuivant=ctrl;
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
    private VBox conteneurJoueurEtape3;

    @FXML
    private void pageSuivanteEtape3(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    @FXML
    private void initialize(){

        if(checkBoxes.isEmpty()) { //si aucunes checkbox sauvegardés
            //pour chaque joueurs dans l'appli, on créer une checkbox a son nom, on l'ajoute a l'arraylist contenant les checkbox saugardés et on l'affiche
            for (Terrain t : getGenEvent().getTerrains()) {
                CheckBox checkBox = new CheckBox(t.getNom());
                checkBoxes.add(checkBox);
                //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
                checkBox.setOnAction(event -> {
                    if (checkBox.isSelected()) {
                        tournoi.addTerrain(t);
                    } else {
                        tournoi.supprimerTerrain(t);
                    }
                });
                conteneurJoueurEtape3.getChildren().add(checkBox);
            }
        } else {
            //Affiche les checkbox sauvegardés
            for (CheckBox c:checkBoxes) {
                conteneurJoueurEtape3.getChildren().add(c);
            }
        }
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
