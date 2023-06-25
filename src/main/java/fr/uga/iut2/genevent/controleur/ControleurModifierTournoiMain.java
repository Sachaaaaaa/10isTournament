package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ControleurModifierTournoiMain extends AbstractControleur{

    private Tournoi tournoiSpecifique = null;


    @FXML
    private TextField tfNomTournoi;
    @FXML
    private TextField tfLieuTournoi;
    @FXML
    private DatePicker dpDateTournoi;


    /**
     * Initialise le controleur
     * @param controleur controleur principal
     * @param tournoi tournoi à modifier
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(false);
    }

    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les informations du tournoi et les a
     * affiche dans les champs correspondant
     */
    @FXML
    private void initialize() {
        miseAJourChamps();
        dpDateTournoi.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                LocalDate today = LocalDate.now();
                setDisable(empty || date.compareTo(today) < 0 );
            }
        });
    }

    /**
     * Fonction qui permet de mettre à jour les champs avec les informations du tournoi
     */
    private void miseAJourChamps() {
        // Remplire les champs avec les valeurs du tournoi
        tfNomTournoi.setText(tournoiSpecifique.getNom());
        tfLieuTournoi.setText(tournoiSpecifique.getLieu());
        dpDateTournoi.setValue(tournoiSpecifique.getDate());
    }

    /**
     * Permet de vérifier si les champs sont correctement remplis et si c'est le cas, met à jour les informations du tournoi
     */
    @FXML
    private void onFieldChange() {
        // Valider les champs
        if (!Utils.correctInputTournoi(tfNomTournoi, tfLieuTournoi, dpDateTournoi)) {
            return;
        }
        // Met les modifications dans le tournoi
        tournoiSpecifique.setNom(tfNomTournoi.getText());
        tournoiSpecifique.setLieu(tfLieuTournoi.getText());
        tournoiSpecifique.setDate(dpDateTournoi.getValue());
        miseAJourChamps();
    }

    /**
     * Permet de retourner à la liste des tournois
     * @throws IOException
     */
    @FXML
    private void onbtnRetour() throws IOException {
        onFieldChange();
        getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI, new ListeTournoiControleur());
    }

    /**
     * Permet de charger la scene et le controleur pour modifier les joueurs
     * @throws IOException
     */
    @FXML
    private void onbtnModifierJoueurs() throws IOException {
        ControleurModifierTournoiJoueurs controleur = new ControleurModifierTournoiJoueurs();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_JOUEURS, controleur);
    }

    /**
     * Permet de charger la scene et le controleur pour modifier les terrains
     * @throws IOException
     */
    @FXML
    private void onbtnModifierTerrains() throws IOException {
        ControleurModifierTournoiTerrrains controleur = new ControleurModifierTournoiTerrrains();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_TERRAINS, controleur);
    }

    /**
     * Permet de charger la scene et le controleur pour modifier les arbitres
     * @throws IOException
     */
    @FXML
    private void onbtnModifierArbitres() throws IOException {
        ControleurModifierTournoiArbitres controleur = new ControleurModifierTournoiArbitres();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_ARBITRES, controleur);
    }

}
