package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurModifierTournoiMain extends AbstractControleur{

    private Tournoi tournoiSpecifique = null;

    @FXML
    private TextField tfNomTournoi;
    @FXML
    private TextField tfLieuTournoi;
    @FXML
    private DatePicker dpDateTournoi;



    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    @FXML
    private void initialize() {
        miseAJourChamps();
    }

    private void miseAJourChamps() {
        // Remplire les champs avec les valeurs du tournoi
        tfNomTournoi.setText(tournoiSpecifique.getNom());
        tfLieuTournoi.setText(tournoiSpecifique.getLieu());
        dpDateTournoi.setValue(tournoiSpecifique.getDate());

    }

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

    @FXML
    private void onbtnRetour() throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI, new ListeTournoiControleur());
    }
    @FXML
    private void onbtnModifierJoueurs() throws IOException {
        ControleurModifierTournoiJoueurs controleur = new ControleurModifierTournoiJoueurs();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_JOUEURS, controleur);
    }
    @FXML
    private void onbtnModifierTerrains() throws IOException {
        ControleurModifierTournoiTerrrains controleur = new ControleurModifierTournoiTerrrains();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_TERRAINS, new ControleurModifierTournoiTerrrains());
    }
    @FXML
    private void onbtnModifierArbitres() throws IOException {
        ControleurModifierTournoiArbitres controleur = new ControleurModifierTournoiArbitres();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContent(CHEMIN_MODIFIER_TOURNOI_ARBITRES, new ControleurModifierTournoiArbitres());
    }

}
