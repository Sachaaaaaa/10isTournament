package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

import java.io.IOException;

public class ControleurCreationTournoiEtape5 extends AbstractControleur {
    @FXML private Button boutonvaliderEtape;
    @FXML private TextArea recap;

    private ControleurCreationTournoiEtape1 etape1;


    /**
     * Permet de vérifier si toutes les étapes sont validées pour valider la création du tournoi
     * @param event
     * @throws IOException
     */
    @FXML
    private void validerEtape(ActionEvent event) throws IOException {
        if (etape1.getControleur(ControleurCreationTournoiEtape4.class).getValiderEtape4() && etape1.getControleur(ControleurCreationTournoiEtape3.class).getValiderEtape() && etape1.getControleur(ControleurCreationTournoiEtape2.class).getValiderEtape()){
            // Créer le tournoi.
            getGenEvent().creerTournoi(etape1.getInfoTournoi());
            getControleurMenuBar().loadContent(CHEMIN_LISTE_TOURNOI,new ControleurListeTournois());
        } else {
            System.out.println("pas validay");
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("étapes non validées");
            alert.setHeaderText("Vous devez valider chacune des \nétapes pour valider la création du tournoi");
            alert.showAndWait();
        }

    }

    /**
     * Initialise le controleur
     * @param controleur controleur principal
     * @param etape1 controleur de l'étape 1
     */
    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1){
        super.init(controleur);
        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    /**
     * Permet de revenir à l'étape 4 par le bouton précédent
     * @param event
     * @throws IOException
     */
    @FXML
    private void pagePrecedenteEtape5(ActionEvent event) throws IOException {
        etape1.goToEtape4();
    }

    /**
     * Permet de créer et mettre à jour le récapitulatif du tournoi
     */
    public void makeRecap(){
        recap.setText("Recapitulatif du Tournois : \n \n"+"Nom : "+etape1.getInfoTournoi().nom+" \n"+ "Lieu : "+etape1.getInfoTournoi().lieu+" \n"+ "Date : "+etape1.getInfoTournoi().dateDebut+"" +
                "\n\nLes Joueurs : "+etape1.getInfoTournoi().joueurs.size()+"\n");
        for (Joueur joueur: etape1.getInfoTournoi().joueurs.values()
        ) {
            recap.setText(recap.getText()+"-"+joueur.getPrenom()+" "+joueur.getNom()+"\n");
        }

        recap.setText(recap.getText()+"\nLes arbitres : "+etape1.getInfoTournoi().arbitres.size()+"\n");
        for (Arbitre arbitre: etape1.getInfoTournoi().arbitres.values()) {
            recap.setText(recap.getText()+"-"+arbitre.getPrenom()+" "+arbitre.getNom()+"\n");
        }

        recap.setText(recap.getText()+"\nLes terrains : "+etape1.getInfoTournoi().terrains.size()+"\n");
        for (Terrain terrain: etape1.getInfoTournoi().terrains.values()) {
            recap.setText(recap.getText()+"-"+terrain.getNom()+" : "+terrain.getNbSpectateur()+" places\n");
        }

    }

}
