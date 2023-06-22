package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.util.StopWatch;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.util.PropsUtils;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurCreationTournoiEtape2 extends AbstractControleur {
    @FXML private TextField filtrePrenom;
    @FXML private TextField filtreNom;
    //region addJoueur
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfMail;
    @FXML private ToggleGroup toggleGroup;
    //endregion

    @FXML private Button btnAjouterJoueurs;
    @FXML private Button btnAjouterTerrains;
    @FXML private Button btnAjouterArbitres;

    boolean validerEtape = false;


    public boolean getValiderEtape(){
        return validerEtape;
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
        afficherJoueurs(getGenEvent().getJoueurs());


        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    @FXML
    private void OnClickRechercher(Event e) {
        afficherJoueurs(getGenEvent().getJoueurs(filtreNom.getText(), filtrePrenom.getText()));
    }
    private void afficherJoueurs(ArrayList<Joueur> joueurs) {
        conteneurJoueurEtape2.getChildren().clear();

        for (Joueur joueur : joueurs) {
            CheckBox checkBox = new CheckBox(joueur.getPrenom() + " " + joueur.getNom());

            // Coche la checkbox si le joueur est déjà inscrit
            if (etape1.getInfoTournoi().joueurs.containsKey(joueur.getIdJoueur())) {
                checkBox.setSelected(true);
            }

            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    etape1.getInfoTournoi().joueurs.put(joueur.getIdJoueur(), joueur);
                } else {
                    etape1.getInfoTournoi().joueurs.remove(joueur.getIdJoueur());
                }
            });

            conteneurJoueurEtape2.getChildren().add(checkBox);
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
        this.validerEtape =true;

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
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

    @FXML
    private void btnAdd(ActionEvent event) {
        if (Utils.correctInputJoueur(toggleGroup, tfNom, tfPrenom, tfMail)) {
            getGenEvent().creerJoueur(tfNom.getText(), tfPrenom.getText(), 0, tfMail.getText());
            Utils.wipeTextField(tfNom, tfPrenom, tfMail);
            Utils.wipeToggleGroup(toggleGroup);

            PropsUtils.createAlertInfo("Joueur", "Le joueur a bien été ajouté").showAndWait();
            afficherJoueurs(getGenEvent().getJoueurs(filtreNom.getText(), filtrePrenom.getText()));


        } else {
            PropsUtils.createAlertErrorForm().showAndWait();
        }
    }

}
