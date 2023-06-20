package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class PopUpModifierArbitreControlleur {

    @FXML private TextField tfPrenom;
    @FXML private TextField tfNom;
    @FXML private TextField tfDateInscription;
    @FXML private TextField tfMail;
    @FXML private Button btnAnnuler;
    @FXML private Button btnValider;

    private GenEvent genEvent;
    public void init(GenEvent genEvent){
        this.genEvent=genEvent;
        System.out.println(genEvent);
    }
    @FXML
    private void BtnAnnuler() throws IOException {
        Stage stage = (Stage) btnAnnuler.getScene().getWindow();
        stage.close();
    }

    //TODO faire le bouton valider (qui va envoyer les nouvelles infos de l'arbitre)

}
