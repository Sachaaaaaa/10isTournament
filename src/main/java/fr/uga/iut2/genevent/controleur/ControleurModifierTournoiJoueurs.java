package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

/**
 * Contrôleur de la vue ModifierTournoiJoueurs
 */
public class ControleurModifierTournoiJoueurs extends AbstractControleur {
    private Tournoi tournoiSpecifique = null;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private VBox vbConteneurJoueur;

    /**
     * Initialise le controleur
     *
     * @param controleur controleur principal
     * @param tournoi    tournoi à modifier
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        tournoiSpecifique = tournoi;
    }

    /**
     * Fonction s'executant au "chargement" de l'etape, elle récupère les joueurs contenu dans
     * l'application sous forme de checkbox non cochés et récupère les joueurs déjà inscrits au tournoi
     */
    @FXML
    private void initialize() {
        lancerAffichageJoueurs();
    }

    /**
     * Fonction s'executant lors du clic sur le bouton rechercher, elle récupère les en fonction des filtres du nom et du prenom
     *
     * @param e
     */
    @FXML
    private void onClickRechercher(Event e) {
        lancerAffichageJoueurs();
    }

    /**
     * Fonction qui permet l'affichage des joueurs
     */
    private void lancerAffichageJoueurs() {
        afficherJoueurs(getGenEvent().getJoueurs(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
    }

    /**
     * affiche les joueurs du tournoi de manières coché dans la liste des joueurs de l'application
     *
     * @param joueurs
     */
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
                    tournoiSpecifique.removeJoueur(joueur.getIdJoueur());
                }
            });

            vbConteneurJoueur.getChildren().add(checkBox);
        }
    }

    /**
     * Fonction s'executant lors du clic sur le bouton valider, elle permet de revenir à la page de modification du tournoi
     */
    @FXML
    private void onClickValider() {
        ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
        controleur.init(getControleurMenuBar(), tournoiSpecifique);
        getControleurMenuBar().loadContentAvecControleurPrecharge(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
    }

}
