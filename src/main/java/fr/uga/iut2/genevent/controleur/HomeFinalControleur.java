package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeFinalControleur {


    @FXML private Button btnTournois;
    @FXML private Button btnPlanning;
    @FXML private Button btnJoueur;
    @FXML private Button btnArbitre;
    @FXML private Button btnTerrain;

    @FXML private Button creerTournois;
    private GenEvent genEvent;
    public void init(GenEvent genEvent){
        this.genEvent=genEvent;
        System.out.println(genEvent);
    }
    @FXML
    private VBox contenuPane;

    public VBox getHomeFinalPane() {
        return contenuPane;
    }

    @FXML
    private void BtnCreerTournois() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-1.fxml"));

        ControleurCréationTournoiEtape1et2 ctrl = new ControleurCréationTournoiEtape1et2();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genEvent);

        Stage stage = (Stage) btnTournois.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void BtnJoueur(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/liste-joueurs.fxml"));

        ControleurListeJoueurs ctrl = new ControleurListeJoueurs();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genEvent);

        Stage stage = (Stage) btnJoueur.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void BtnTournois(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-1.fxml"));

        ControleurCréationTournoiEtape1et2 ctrl = new ControleurCréationTournoiEtape1et2();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genEvent);

        Stage stage = (Stage) btnTournois.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void BtnArbitre(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/liste-arbitres.fxml"));

        ListeArbitresControleur ctrl = new ListeArbitresControleur();
        fxmlLoader.setController(ctrl);
        ctrl.init(this.genEvent);

        Stage stage = (Stage) btnArbitre.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void BtnTerrain(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/liste-terrains.fxml"));

        Stage stage = (Stage) btnTerrain.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void btnPlanning(ActionEvent event) throws IOException {
        ControleurPlanning ctrl = new ControleurPlanning();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/planning.fxml"));
        ctrl.init(this.genEvent);
        fxmlLoader.setController(ctrl);
        Stage stage = (Stage) btnPlanning.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
