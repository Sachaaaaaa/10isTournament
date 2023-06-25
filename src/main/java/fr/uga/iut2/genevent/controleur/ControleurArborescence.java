package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.PropsUtils;
import fr.uga.iut2.genevent.util.Utils;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.io.IOException;
import java.util.*;

/**
 * Contrôleur de la vue Arborescence
 */
public class ControleurArborescence extends AbstractControleur {

    private Tournoi tournoi;

    @FXML private HBox conteneur;

    private void actualise() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(CHEMIN_LISTE_ARBORESCENCE));
        ControleurArborescence ctrl = new ControleurArborescence();
        ctrl.init(getControleurMenuBar(), tournoi);
        loader.setController(ctrl);
        try {
            getControleurMenuBar().setContent(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Initialise le contrôleur de la vue Arborescence
     * @param controleur contrôleur de la vue principale
     * @param tournoi tournoi
     */
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoi=tournoi;
    }

    @FXML
    public void removeMatchs(ActionEvent event) throws IOException {
            tournoi.removeAllMatchs();
            actualise();
    }

    @FXML
    public void generateMatchs(ActionEvent event) throws IOException {

        try {
                tournoi.generateMatchs();
                //ControleurArborescence ctrl = new ControleurArborescence();
                //ctrl.init(getControleurMenuBar(), tournoi);
                actualise();
        } catch (Exception e) {
            PropsUtils.createAlert(Alert.AlertType.WARNING , "Attention", "Attentionheader",  e.getMessage()).showAndWait();
            System.out.println(e.getMessage());
        }
    }

    public void generateRound(TreeSet<Match> matchs, boolean fill,  int k) {
        VBox mainVBox = new VBox(); // VBox principale

            mainVBox.setSpacing(10);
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
            if(m.getScore()[0]<0 && m.getScore()[1]<0){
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

            VBox vbox = new VBox(stackA, stackB); // VBox pour chaque paire de StackPanes

            vbox.setOnMouseClicked(event -> {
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
                stage.setOnHidden(hiddenEvent -> {
                    actualise();
                });
                stage.show();
            });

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
    public void initialize() {/*
        for (int i=0; i<11; i++) {
            Utils.generateRandomJoueur(getGenEvent());
        }
        /*
        try {
            while(true) {
                Utils.fillEmptyMatchs(tournoi);
                tournoi.generateMatchs();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }*/

        afficheMatch();
    }


}
