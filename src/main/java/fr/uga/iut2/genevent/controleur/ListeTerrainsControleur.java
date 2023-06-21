package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ListeTerrainsControleur extends AbstractControleur {

    // Si on est dans le cadre d'un tournoi spécifique
    private Tournoi tournoiSpecifique = null;
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoiSpecifique = tournoi;
    }

    @FXML
    public void BtnAddJoueur(ActionEvent e) {

    }
}
