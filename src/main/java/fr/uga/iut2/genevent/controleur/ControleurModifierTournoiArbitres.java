package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class ControleurModifierTournoiArbitres extends AbstractControleur{
    private Tournoi tournoiSpecifique = null;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private VBox vbConteneurArbitre;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }

    @FXML
    private void initialize() {
        lancerAffichageArbitres();
    }
    @FXML
    private void onClickRechercher(Event e) {
        lancerAffichageArbitres();
    }
    private void lancerAffichageArbitres() {
        afficherArbitres(getGenEvent().getArbitres(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
    }
    private void afficherArbitres(ArrayList<Arbitre> arbitres) {
        vbConteneurArbitre.getChildren().clear();

        for (Arbitre arbitre : arbitres) {
            CheckBox checkBox = new CheckBox(arbitre.getPrenom() + " " + arbitre.getNom());

            // Coche la checkbox si le arbiter est déjà inscrit
            if (tournoiSpecifique.getArbitres().contains(arbitre)) {
                checkBox.setSelected(true);
            }

            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du arbiter dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    tournoiSpecifique.addArbitre(arbitre);
                } else {
                    tournoiSpecifique.removeArbitre(arbitre.getIdArbitre());
                }
            });

            vbConteneurArbitre.getChildren().add(checkBox);
        }
    }

    @FXML
    private void onClickValider(){
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }
}
