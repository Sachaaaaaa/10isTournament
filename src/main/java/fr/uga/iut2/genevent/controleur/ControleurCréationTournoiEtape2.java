package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ControleurCréationTournoiEtape2 extends AbstractControleur {

    private Tournoi tournoi;
    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;

    private ControleurCréationTournoiEtape1et2 controlleurPrecedent;
    private Map<Node, Boolean> checkBoxStates = new HashMap<>();

    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();


    @FXML private Button recherchePrenomEtape2;

    boolean validerEtape2 = false;

    public boolean getValiderEtape2(){
        return validerEtape2;
    }


    @FXML
    private VBox conteneurJoueurEtape2;

    public void init(ControleurMenuBar controleur, ControleurCréationTournoiEtape1et2 ctrl) {
        super.init(controleur);
        this.controlleurPrecedent=ctrl;
        this.tournoi=ctrl.getTournoi();
    }

    @FXML
    private void initialize(){

        if(checkBoxes.isEmpty()) {
            GenEvent e = getGenEvent();
            for (Joueur j : getGenEvent().getJoueurs()) {
                CheckBox checkBox = new CheckBox(j.getNom());
                checkBoxes.add(checkBox);
                checkBox.setOnAction(event -> {
                    if (checkBox.isSelected()) {
                        System.out.println("La case est cochée");
                        tournoi.addJoueur(j);
                    } else {
                        System.out.println("La case est décochée");
                        tournoi.removeJoueur(j);
                    }
                });
                conteneurJoueurEtape2.getChildren().add(checkBox);
            }
        } else {
            for (CheckBox c:checkBoxes) {
                conteneurJoueurEtape2.getChildren().add(c);
            }
        }
        restaurerChecBox();

        for (Node currentNode:conteneurJoueurEtape2.getChildren()) {
            CheckBox c = (CheckBox) currentNode;
            System.out.println(c);

        }

    }

    @FXML
    private void pageSuivanteEtape2(ActionEvent event) throws IOException {
        System.out.println("ddd");
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-3.fxml"));

        ControleurCréationTournoiEtape3 ctrl = new ControleurCréationTournoiEtape3();
        fxmlLoader.setController(ctrl);
        ctrl.init(getControleurMenuBar(), this);

        getControleurMenuBar().setContent(fxmlLoader.load());

        sauvgarderCheckBox();
    }

    public void sauvgarderCheckBox(){
        for (Node currentNode:conteneurJoueurEtape2.getChildren()) {
            CheckBox c = (CheckBox) currentNode;
            checkBoxStates.put(c, c.isSelected());
        }
    }

    public void restaurerChecBox(){
        for (Node currentNode:conteneurJoueurEtape2.getChildren()) {
            CheckBox c = (CheckBox) currentNode;
            c.setSelected(checkBoxStates.getOrDefault(c, false));

        }
    }

    @FXML
    private void validerEtape2(ActionEvent event) throws IOException {
        System.out.println("etape2");
        this.validerEtape2=true;
    }
}
