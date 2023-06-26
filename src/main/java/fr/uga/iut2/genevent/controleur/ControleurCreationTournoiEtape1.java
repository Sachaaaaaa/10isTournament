package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Controleur de la première étape de la création d'un tournoi
 */
public class ControleurCreationTournoiEtape1 extends AbstractControleur {

    private IHM.InfosTournoi infosTournoi;

    @FXML
    private DatePicker dateTournoi;

    @FXML
    private TextField lieuTournoi;

    @FXML
    private TextField nomTournoi;


    private final ArrayList<AbstractControleur> controleurs = new ArrayList<>();

    /**
     * Permet
     *
     * @return
     */
    public IHM.InfosTournoi getInfoTournoi() {
        return this.infosTournoi;
    }

    @FXML
    public void initialize() {
        dateTournoi.setValue(LocalDate.now());
        dateTournoi.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                LocalDate today = LocalDate.now();
                setDisable(empty || date.compareTo(today) < 0);
            }
        });
    }

    /**
     * Fonction d'initialisation, permet de passer le contrôleur du menu latéral
     *
     * @param controleur controleur du menu latéral
     */
    @Override
    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
        enrengistrerControleur(this);
        //desactive les dates antérieures au jour d'aujourd'hui du datepicker
    }

    /**
     * Enrengistre un controleur dans la liste des controleurs
     *
     * @param controleur controleur à enrengistrer
     */
    public void enrengistrerControleur(AbstractControleur controleur) {
        this.controleurs.add(controleur);
    }

    /**
     * Retourne un controleur de la liste des controleurs
     *
     * @param tClass classe du controleur à retourner
     * @param <T>    classe du controleur à retourner
     * @return le controleur de la classe tClass
     */
    public <T extends AbstractControleur> T getControleur(Class<T> tClass) {

        for (AbstractControleur controleur : this.controleurs) {
            if (controleur.getClass() == tClass) {
                return (T) controleur;
            }
        }
        return null;
    }


    /**
     * Méthode de validation de la création du tournoi
     *
     * @param event évènement de validation
     * @throws IOException exception
     */
    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        if (Utils.correctInputTournoi(nomTournoi, lieuTournoi, dateTournoi)) {
            //Créer une instance d'info tournoi à l'aide des informations données
            infosTournoi = new IHM.InfosTournoi(nomTournoi.getText(), lieuTournoi.getText(), dateTournoi.getValue());
            goToEtape2();
        } else {
            PropsUtils.createAlertErreurFormulaire().showAndWait();
        }
    }

    /**
     * Méthode d'annulation de la création du tournoi
     *
     * @param event event
     * @throws IOException exception
     */
    @FXML
    private void onClickAnnuler(ActionEvent event) throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI, new ControleurListeTournois());
    }

    /**
     * Permet de passer à l'étape 2 de la création du tournoi
     *
     * @throws IOException exception
     */
    public void goToEtape2() throws IOException {
        FXMLLoader etape2 = new FXMLLoader(getClass().getResource(CHEMIN_CREER_TOURNOI_ETAPE_2));

        ControleurCreationTournoiEtape2 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape2.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape2();
            controleur.init(getControleurMenuBar(), this);
        }

        etape2.setController(controleur);
        getControleurMenuBar().setContent(etape2.load());
    }

    /**
     * Permet de passer à l'étape 3 de la création du tournoi
     *
     * @throws IOException exception
     */
    public void goToEtape3() throws IOException {
        FXMLLoader etape3 = new FXMLLoader(getClass().getResource(CHEMIN_CREER_TOURNOI_ETAPE_3));

        ControleurCreationTournoiEtape3 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape3.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape3();
            controleur.init(getControleurMenuBar(), this);
        }

        etape3.setController(controleur);
        getControleurMenuBar().setContent(etape3.load());
    }

    /**
     * Permet de passer à l'étape 4 de la création du tournoi
     *
     * @throws IOException
     */
    public void goToEtape4() throws IOException {
        FXMLLoader etape4 = new FXMLLoader(getClass().getResource(CHEMIN_CREER_TOURNOI_ETAPE_4));

        ControleurCreationTournoiEtape4 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape4.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape4();
            controleur.init(getControleurMenuBar(), this);
        }

        etape4.setController(controleur);
        getControleurMenuBar().setContent(etape4.load());

    }


    /**
     * Permet de passer à l'étape 5 de la création du tournoi
     *
     * @throws IOException exception
     */
    public void goToEtape5() throws IOException {
        FXMLLoader etape5 = new FXMLLoader(getClass().getResource(CHEMIN_CREER_TOURNOI_ETAPE_5));

        ControleurCreationTournoiEtape5 controleur;
        controleur = this.getControleur(ControleurCreationTournoiEtape5.class);

        if (controleur == null) {
            // Créer un nouveau contoleur
            controleur = new ControleurCreationTournoiEtape5();
            controleur.init(getControleurMenuBar(), this);
        }

        etape5.setController(controleur);
        getControleurMenuBar().setContent(etape5.load());
    }


    /**
     * Met les boutons de navigations de la bonne couleur (bleu/vert) si l'étape est validée
     *
     * @param btnAjouterJoueurs bouton ajouter joueurs
     * @param btnAjouterTerrain bouton ajouter terrain
     * @param btnAjouterArbitre bouton ajouter arbitre
     */
    public void setButtonValidation(Button btnAjouterJoueurs, Button btnAjouterTerrain, Button btnAjouterArbitre) {
        ControleurCreationTournoiEtape2 ajouterJoueur = getControleur(ControleurCreationTournoiEtape2.class);
        ControleurCreationTournoiEtape3 ajouterTerrains = getControleur(ControleurCreationTournoiEtape3.class);
        ControleurCreationTournoiEtape4 ajouterArbitres = getControleur(ControleurCreationTournoiEtape4.class);

        if (ajouterJoueur != null && ajouterJoueur.validerEtape) {
            btnAjouterJoueurs.getStyleClass().add("btn_navigation_etape_valide");
        }
        if (ajouterTerrains != null && ajouterTerrains.validerEtape) {
            btnAjouterTerrain.getStyleClass().add("btn_navigation_etape_valide");
        }
        if (ajouterArbitres != null && ajouterArbitres.validerEtape) {
            btnAjouterArbitre.getStyleClass().add("btn_navigation_etape_valide");
        }
    }
}
