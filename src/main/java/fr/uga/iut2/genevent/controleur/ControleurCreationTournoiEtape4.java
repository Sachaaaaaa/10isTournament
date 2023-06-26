package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Contrôleur de la vue CreationTournoiEtape3
 */

public class ControleurCreationTournoiEtape4 extends AbstractControleur {

    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private TextField tfFiltreNom;

    //region Arbitre
    @FXML
    private TextField tfNom;
    @FXML
    private TextField tfPrenom;
    @FXML
    private TextField tfMail;
    //endregion

    @FXML
    private Button btnAjouterJoueurs;
    @FXML
    private Button btnAjouterTerrains;
    @FXML
    private Button btnAjouterArbitres;

    boolean validerEtape = false;

    @FXML
    private VBox conteneurJoueurEtape4;

    /**
     * Permet de récupérer la valeur de validerEtape
     *
     * @return validerEtape
     */
    public boolean getValiderEtape4() {
        return this.validerEtape;
    }


    private ControleurCreationTournoiEtape1 etape1;

    /**
     * Initialise le controleur
     *
     * @param controleur controleur principal
     * @param etape1     controleur de l'étape 1
     */
    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1) {
        super.init(controleur);

        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les arbitres contenu dans l'application et les affiche sous forme de checkbox
     */
    @FXML
    private void initialize() {
        afficherArbitres(getGenEvent().getArbitres());
        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Permet de filtrer les arbitres en fonction des champs nom et prenom
     *
     * @param e
     */
    @FXML
    private void onClickRechercher(Event e) {
        afficherArbitres(getGenEvent().getArbitres(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
    }

    /**
     * Permet d'afficher les arbitres sous forme de checkbox dans le conteneur
     *
     * @param arbitres liste des arbitres de genEvent
     */
    private void afficherArbitres(ArrayList<Arbitre> arbitres) {
        conteneurJoueurEtape4.getChildren().clear();

        for (Arbitre arbitre : arbitres) {
            CheckBox checkBox = new CheckBox(arbitre.getNom() + " - " + arbitre.getPrenom());

            if (etape1.getInfoTournoi().arbitres.containsKey(arbitre.getIdArbitre())) {
                checkBox.setSelected(true);
            }
            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    etape1.getInfoTournoi().arbitres.put(arbitre.getIdArbitre(), arbitre);
                } else {
                    etape1.getInfoTournoi().arbitres.remove(arbitre.getIdArbitre());
                }
            });

            conteneurJoueurEtape4.getChildren().add(checkBox);
        }
    }


    /**
     * Permet de valider l'étape 4 et de passer à l'étape 5
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void validerEtape(ActionEvent event) throws IOException {
        this.validerEtape = true;

        etape1.goToEtape5();

        etape1.getControleur(ControleurCreationTournoiEtape5.class).makeRecap();

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Permet de revenir à l'étape 3 avec le bouton précédent
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    /**
     * Permet de revenir à l'étape 2 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException {
        etape1.goToEtape2();
    }

    /**
     * Permet de revenir à l'étape 3 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    /**
     * Permet de revenir à l'étape 4 par la barre de navigation au dessus du conteneur
     *
     * @param event
     * @throws IOException
     */
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    /**
     * Permet d'ajouter un arbitre à l'application avec les vérifications de saisie
     */
    @FXML
    private void onClickAjouter() {
        if (Utils.correctInputArbitre(tfNom, tfPrenom, tfMail)) {
            getGenEvent().creerArbitre(tfNom.getText(), tfPrenom.getText(), tfMail.getText());
            Utils.wipeTextField(tfNom, tfPrenom, tfMail);

            PropsUtils.createAlertInfo().showAndWait();
            afficherArbitres(getGenEvent().getArbitres(tfFiltreNom.getText(), tfFiltrePrenom.getText()));

        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }
}
