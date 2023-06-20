package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class PopUpModifierTerrainControlleur {


    @FXML private TextField tfNom;
    @FXML private TextField tfLieu;
    @FXML private TextField tfNbPlace;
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

    //TODO faire le bouton valider (qui va envoyer les nouvelles infos du Terrain)
}
