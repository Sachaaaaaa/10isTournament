package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.vue.JavaFXGUI;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeFinalControleur {


    @FXML private Button Btn_tournois;
    @FXML private Button Btn_planning;
    @FXML private Button Btn_joueur;
    @FXML private Button Btn_arbitre;
    @FXML private Button Btn_terrain;

    @FXML
    private void BtnJoueur(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/joueurs.fxml"));

        Stage stage = (Stage) Btn_joueur.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }
}
