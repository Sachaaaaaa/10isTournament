package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class ControleurMenuBar {
    @FXML private Button btnTournoi;
    private GenEvent genEvent;
    private Pane contenuPane;

    public void init(GenEvent genEvent, Pane contenuPane){
        this.genEvent=genEvent;
        this.contenuPane = contenuPane;
    }

    public GenEvent getGenEvent() {
        return genEvent;
    }

    @FXML
    private void onTournoiButtonClicked(ActionEvent event) throws IOException {
        loadContent("/fr/uga/iut2/genevent/vue/liste-tournoi.fxml", new ListeTournoiControleur());
       /*
        FXMLLoader menubarLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/menubar.fxml"));
        menubarLoader.setController(this);

        FXMLLoader ListeTournoiLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/liste-tournoi.fxml"));
        ListeTournoiControleur ctrlListeTournoi = new ListeTournoiControleur();
        ListeTournoiLoader.setController(ctrlListeTournoi);
        VBox contenuPane = ListeTournoiLoader.load();

        ctrl.init(genEvent);

        HBox root = new HBox();
        root.getChildren().addAll(menubarLoader.load(), contenuPane);
        */

    }
    public void loadContent(String chemin, AbstractControleur controleur) throws IOException {
        // Charger le fichier FXML inclus avec son contrôleur
        FXMLLoader content = new FXMLLoader(getClass().getResource(chemin));
        content.setController(controleur);
        controleur.init(this);

        setContent(content.load());
    }

    public void setContent(Pane pane) {
        contenuPane.getChildren().clear();
        contenuPane.getChildren().add(pane);
    }

}
