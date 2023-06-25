package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.Utils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.*;

/**
 * Contrôleur de la vue Arborescence
 */
public class ControleurArborescence extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private HBox conteneur;


    /**
     * Initialise le contrôleur de la vue Arborescence
     * @param controleur contrôleur de la vue principale
     * @param tournoi tournoi
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoi=tournoi;
    }

    public void generateRound(TreeSet<Match> matchs, boolean fill,  int k) {
        VBox mainVBox = new VBox(); // VBox principale
        if(fill){
            mainVBox.setSpacing(400/k);
        } else {
            mainVBox.setSpacing(10);
        }
        for (Match m : matchs) {
            Rectangle rA = new Rectangle(100, 40);
            rA.setFill(Color.web("#cdd3d8"));
            rA.setStroke(Color.web("#76cfc5"));
            rA.setStrokeWidth(1.0);

            Rectangle rB = new Rectangle(100, 40);

            rB.setFill(Color.web("#cdd3d8"));
            rB.setStroke(Color.web("#76cfc5"));
            rB.setStrokeWidth(1.0);

            Label jA;
            Label jB;
            if(m.getScore()[0]<-1 && m.getScore()[1]<-1){
                jA = new Label(m.getJoueurA().getNom());
                jB = new Label(m.getJoueurB().getNom());
            } else{
                jA = new Label(m.getJoueurA().getNom()+" "+m.getScore()[0]);
                jB = new Label(m.getJoueurB().getNom()+" "+m.getScore()[1]);
                if(m.getScore()[0]<m.getScore()[1]){
                    rA.setFill(Color.web("#f6dade"));
                    rB.setFill(Color.web("#d1efec"));
                } else {
                    rA.setFill(Color.web("#d1efec"));
                    rB.setFill(Color.web("#f6dade"));
                }
            }

            StackPane stackA = new StackPane(rA, jA);
            StackPane stackB = new StackPane(rB, jB);


            stackA.setOnMouseClicked(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/pop-up_score_match.fxml"));
                ControleurPopupSetMatchScore ctrl = new ControleurPopupSetMatchScore();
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
            mainVBox.setAlignment(Pos.CENTER);
            mainVBox.getChildren().add(vbox);
        }

        conteneur.getChildren().add(mainVBox); // Ajout de la VBox principale au conteneur
    }




    /**
     * Affiche l'arborescence du tournoi
     */
    public void afficheMatch(){
        conteneur.getChildren().clear();

        HashMap<Integer, TreeSet<Match>> matchsParEtape = tournoi.getMatchsParEtape();
        Set<Integer> keys = matchsParEtape.keySet();

        // Conversion des clés en une liste
        ArrayList<Integer> keysList = new ArrayList<>(keys);

        // Ordonne les éléments de la liste
        Collections.sort(keysList);
        // Inversion de l'ordre des éléments dans la liste
        Collections.reverse(keysList);

        for (Integer key : keysList) {
            TreeSet<Match> matchs = matchsParEtape.get(key);
            if(key==keysList.get(0)) {
                generateRound(matchs, false, key);
            } else {
                generateRound(matchs, true, key);
            }
        }
    }

    @FXML
    public void initialize() {
        try {
            while(true) {
                Utils.fillEmptyMatchs(tournoi);
                tournoi.generateMatchs();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        afficheMatch();
    }


}
