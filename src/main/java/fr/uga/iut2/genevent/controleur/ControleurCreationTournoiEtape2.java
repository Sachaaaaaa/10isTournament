package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ControleurCreationTournoiEtape2 extends AbstractControleur {

    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();


    @FXML private Button recherchePrenomEtape2;

    boolean validerEtape2 = false;

    private ControleurCreationTournoiEtape3 controlleurSuivant;

    public boolean getValiderEtape2(){
        return validerEtape2;
    }


    public void setControlleurSuivant(ControleurCreationTournoiEtape3 ctrl){
        this.controlleurSuivant=ctrl;
    }

    @FXML
    private VBox conteneurJoueurEtape2;

    private ControleurCreationTournoiEtape1 etape1;


    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1) {
        super.init(controleur);
        this.etape1=etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }



    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les joueurs contenu dans l'application et les affiche sous forme de checkbox
     */
    @FXML
    private void initialize(){

        if(checkBoxes.isEmpty()) { //si aucunes checkbox sauvegardés
            //pour chaque joueurs dans l'appli, on créer une checkbox a son nom, on l'ajoute a l'arraylist contenant les checkbox saugardés et on l'affiche
            for (Joueur j : getGenEvent().getJoueurs()) {
                CheckBox checkBox = new CheckBox(j.getNom());
                checkBoxes.add(checkBox);
                //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
                checkBox.setOnAction(event -> {
                    if (checkBox.isSelected()) {
                        tournoi.addJoueur(j);
                    } else {
                        tournoi.removeJoueur(j);
                    }
                });
                conteneurJoueurEtape2.getChildren().add(checkBox);
            }
        } else {
            //Affiche les checkbox sauvegardés
            for (CheckBox c:checkBoxes) {
                conteneurJoueurEtape2.getChildren().add(c);
            }
        }
    }

    /**
     * Fonction permettant le passage a l'étape suivante, elle est appelé lors de l'appuie sur le boutoin page suivante
     * @param event
     * @throws IOException
     */
    @FXML
    private void pageSuivanteEtape2(ActionEvent event) throws IOException {
        etape1.goToEtape3();
        // Recuperer le controleur de la page suivante s'il existe
        // Sinon on le créé
        //sauvgarderCheckBox();
    }


    /**
     * Fonction appelé lors de la validation de l'etape 2, elle valide cette etape a travers une variable booléenne
     * @param event
     * @throws IOException
     */
    @FXML
    private void validerEtape2(ActionEvent event) throws IOException {
        this.validerEtape2=true;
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
