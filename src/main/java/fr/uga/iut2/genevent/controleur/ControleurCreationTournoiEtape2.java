package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Contrôleur de la vue CreationTournoiEtape2
 */
public class ControleurCreationTournoiEtape2 extends AbstractControleur {
    private ControleurCreationTournoiEtape1 etape1;

    // Filtres
    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private TextField tfFiltreNom;

    // Ajouter joueur
    @FXML
    private TextField tfNom;
    @FXML
    private TextField tfPrenom;
    @FXML
    private TextField tfMail;
    @FXML
    private ToggleGroup toggleGroup;

    // Navigation
    @FXML
    private Button btnAjouterJoueurs;
    @FXML
    private Button btnAjouterTerrains;
    @FXML
    private Button btnAjouterArbitres;


    // Contient les joueurs
    @FXML
    private VBox conteneurJoueurs;

    // Si l'étape est validée
    boolean validerEtape = false;

    /**
     * Permet de récupérer la valeur de validerEtape
     *
     * @return validerEtape
     */
    public boolean getValiderEtape() {
        return validerEtape;
    }


    /**
     * Intialise le controleur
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
     * Fonction s'executant au "chargement" de l'etape, elle récupère les joueurs contenu dans l'application et les affiche sous forme de checkbox
     */
    @FXML
    private void initialize() {
        afficherJoueurs();

        // Met les boutons de navigation de la bonne couleur.
        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Applique le filtre sur les joueurs
     *
     * @param e event
     */
    @FXML
    private void onClickRechercher(Event e) {
        afficherJoueurs();
    }

    /**
     * Affiche les joueurs dans la liste des joueurs
     */
    private void afficherJoueurs() {
        ArrayList<Joueur> joueurs = new ArrayList<>(getGenEvent().getJoueurs(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
        conteneurJoueurs.getChildren().clear();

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

            conteneurJoueurs.getChildren().add(checkBox);
        }
    }


    /**
     * Fonction permettant le passage à l'étape suivante, elle est appelé lors de l'appuie sur le bouton page suivante
     *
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
     * Fonction appelé lors de la validation de l'étape 2, elle valide cette étape à travers une variable booléenne
     *
     * @param event event
     * @throws IOException exception
     */
    @FXML
    private void validerEtape(ActionEvent event) throws IOException {
        this.validerEtape = true;
        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    /**
     * Permet de passer à l'étape 2
     *
     * @param event event
     * @throws IOException exception
     */
    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException {
        etape1.goToEtape2();
    }

    /**
     * Permet de passer à l'étape 3
     *
     * @param event event
     * @throws IOException exception
     */
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    /**
     * Permet de passer à l'étape 4
     *
     * @param event event
     * @throws IOException exception
     */
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }


    /**
     * Permet d'ajouter un jouoeur à l'application lorsque l'utilisateur appuie sur le bouton ajouter
     *
     * @param event event
     */
    @FXML
    private void onClickAjouter(ActionEvent event) {
        if (Utils.correctInputJoueur(toggleGroup, tfNom, tfPrenom, tfMail)) {
            getGenEvent().creerJoueur(tfNom.getText(), tfPrenom.getText(), 0, tfMail.getText());
            Utils.wipeTextField(tfNom, tfPrenom, tfMail);
            Utils.wipeToggleGroup(toggleGroup);

            PropsUtils.createAlertInfo().showAndWait();
            afficherJoueurs();


        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }

}
