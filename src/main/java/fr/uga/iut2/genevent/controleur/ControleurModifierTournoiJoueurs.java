package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurModifierTournoiJoueurs extends AbstractControleur{
    private Tournoi tournoiSpecifique = null;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private VBox vbConteneurJoueur;

    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }

    @FXML
    private void initialize() {
        lancerAffichageJoueurs();
    }
    @FXML
    private void onClickRechercher(Event e) {
        afficherJoueurs(getGenEvent().getJoueurs(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
    }
    private void lancerAffichageJoueurs() {
        afficherJoueurs(getGenEvent().getJoueurs());
    }
    private void afficherJoueurs(ArrayList<Joueur> joueurs) {
        vbConteneurJoueur.getChildren().clear();

        for (Joueur joueur : joueurs) {
            CheckBox checkBox = new CheckBox(joueur.getPrenom() + " " + joueur.getNom());

            // Coche la checkbox si le joueur est déjà inscrit
            if (tournoiSpecifique.getJoueurs().contains(joueur)) {
                checkBox.setSelected(true);
            }

            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    tournoiSpecifique.addJoueur(joueur);
                } else {
                    tournoiSpecifique.removeJoueur(joueur);
                }
            });

            vbConteneurJoueur.getChildren().add(checkBox);
        }
    }

    @FXML
    private void onClickValider(){
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }

}
