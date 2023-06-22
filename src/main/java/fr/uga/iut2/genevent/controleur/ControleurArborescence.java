package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ControleurArborescence extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private HBox conteneur;



    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoi=tournoi;
    }

    @FXML
    public void initialize() {
        VBox mainVBox = new VBox(); // VBox principale

        for (Match m : tournoi.getMatchs()) {
            Rectangle rA = new Rectangle(100, 40);
            rA.setFill(Color.web("#d1efec"));
            rA.setStroke(Color.web("#76cfc5"));
            rA.setStrokeWidth(1.0);

            Rectangle rB = new Rectangle(100, 40);
            rB.setFill(Color.web("#d1efec"));
            rB.setStroke(Color.web("#76cfc5"));
            rB.setStrokeWidth(1.0);

            Label jA = new Label(m.getJoueurA().getNom());
            Label jB = new Label(m.getJoueurB().getNom());

            StackPane stackA = new StackPane(rA, jA);
            StackPane stackB = new StackPane(rB, jB);


            stackA.setOnMouseClicked(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_score_match.fxml"));
                PopUpScoreMatchControlleur ctrl = new PopUpScoreMatchControlleur();
                fxmlLoader.setController(ctrl);
                ctrl.init(getControleurMenuBar(), m);

                Stage stage = new Stage();
                Scene scene = null;
                try {
                    scene = new Scene(fxmlLoader.load());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                stage.setScene(scene);
                stage.show();
            });

            VBox vbox = new VBox(stackA, stackB); // VBox pour chaque paire de StackPanes
            vbox.setSpacing(10);
            mainVBox.getChildren().add(vbox);
        }

        conteneur.getChildren().add(mainVBox); // Ajout de la VBox principale au conteneur
    }


}
