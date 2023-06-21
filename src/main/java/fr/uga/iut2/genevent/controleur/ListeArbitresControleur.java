package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ListeArbitresControleur extends AbstractControleur {

    //region Ajout Arbitres Composants
    @FXML Button btnAddArbitre;

    //region contenu
    @FXML TextField tfMail;
    @FXML TextField tfNomArbitre;
    @FXML TextField tfPrenomArbitre;
    @FXML Button btnModifierArbitre;
    //endregion

    // Si on est dans le cadre d'un tournoi spécifique
    private Tournoi tournoiSpecifique = null;
    public void init(ControleurMenuBar controleur, Tournoi tournoi) {
        super.init(controleur);
        this.tournoiSpecifique = tournoi;
    }

    @FXML
    private void addArbitre(){
        if (!Objects.equals(tfNomArbitre.getText(), "") && !Objects.equals(tfPrenomArbitre.getText(), "") && !Objects.equals(tfMail.getText(), "")){
            getGenEvent().creerArbitre(tfNomArbitre.getText(), tfPrenomArbitre.getText(), tfMail.getText());
        }
    }

    @FXML
    private void modifierArbitre() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/Pop-up_modifier_Arbitre.fxml"));
        System.out.println("la");
        PopUpModifierArbitreControlleur ctrl = new PopUpModifierArbitreControlleur();
        fxmlLoader.setController(ctrl);
        ctrl.init(getControleurMenuBar());

        Stage stage = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }





}
