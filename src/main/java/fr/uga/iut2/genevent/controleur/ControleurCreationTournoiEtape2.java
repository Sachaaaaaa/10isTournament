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

    private Tournoi tournoi;
    private ControleurCreationTournoiEtape1 controlleurPrecedent;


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

    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 ctrl) {
        super.init(controleur);
        this.controlleurPrecedent=ctrl;
        this.tournoi=ctrl.getTournoi();

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }



    /**
     * Getter du tournoi, permet la récupération du tournoi depuis d'autres controleurs
     * @return
     */
    public Tournoi getTournoi(){
        return this.tournoi;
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
        System.out.println("ddd");
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));


        if(this.controlleurSuivant==null) {
            this.controlleurSuivant= new ControleurCreationTournoiEtape3();
            this.controlleurSuivant.init(getControleurMenuBar(), this);
        }
        fxmlLoader.setController(controlleurSuivant);

        //Fait passer au controleur de l'étape suivante le controleur du menu latéral ainsi que ce controleur en tant que controleur precedent

        getControleurMenuBar().setContent(fxmlLoader.load());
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
}
