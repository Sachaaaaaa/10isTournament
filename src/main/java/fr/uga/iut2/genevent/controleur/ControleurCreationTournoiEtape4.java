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

    @FXML private TextField dateTournoi;

    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();

    @FXML private Button recherchePrenomEtape4;

    boolean validerEtape4 = false;

    @FXML
    private VBox conteneurJoueurEtape4;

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
