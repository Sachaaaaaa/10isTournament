package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

/**
 * Contrôleur de la vue ModifierTournoiArbitres
 */

public class ControleurModifierTournoiArbitres extends AbstractControleur {
    private Tournoi tournoiSpecifique = null;

    @FXML
    private TextField tfFiltreNom;
    @FXML
    private TextField tfFiltrePrenom;
    @FXML
    private VBox vbConteneurArbitre;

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
     * Fonction s'executant au "chargement" de l'etape, elle récupère les arbitres contenu dans
     * l'application sous forme de checkbox non cochés et récupère les arbitres déjà inscrits au tournoi
     */
    @FXML
    private void initialize() {
        lancerAffichageArbitres();
    }

    /**
     * Fonction s'executant lors du clic sur le bouton rechercher, elle récupère les en fonction des filtres du nom et du prenom
     *
     * @param e
     */
    @FXML
    private void onClickRechercher(Event e) {
        lancerAffichageArbitres();
    }

    /**
     * Fonction qui permet l'affichage des arbitres
     */
    private void lancerAffichageArbitres() {
        afficherArbitres(getGenEvent().getArbitres(tfFiltreNom.getText(), tfFiltrePrenom.getText()));
    }

    /**
     * Affiche les arbitres du tournoi de manières coché dans la liste des arbitres de l'application
     *
     * @param arbitres
     */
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
