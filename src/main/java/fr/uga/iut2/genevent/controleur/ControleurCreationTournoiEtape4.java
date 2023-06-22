package fr.uga.iut2.genevent.controleur;
import fr.uga.iut2.genevent.modele.Arbitre;
import fr.uga.iut2.genevent.util.Utils;
import fr.uga.iut2.genevent.utils.PropsUtils;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ControleurCreationTournoiEtape4 extends AbstractControleur {

    @FXML private TextField filtrePrenom;
    @FXML private TextField filtreNom;

    //region Arbitre
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfMail;
    //endregion

    @FXML private Button btnAjouterJoueurs;
    @FXML private Button btnAjouterTerrains;
    @FXML private Button btnAjouterArbitres;

    boolean validerEtape = false;

    @FXML
    private VBox conteneurJoueurEtape4;

    public boolean getValiderEtape4(){
        return this.validerEtape;
    }


    private ControleurCreationTournoiEtape1 etape1;
    public void init(ControleurMenuBar controleur, ControleurCreationTournoiEtape1 etape1){
        super.init(controleur);

        this.etape1 = etape1;
        etape1.enrengistrerControleur(this);

        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    @FXML
    private void initialize(){
        afficherArbitres(getGenEvent().getArbitres());
        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }
    @FXML
    private void OnClickRechercher(Event e) {
        afficherArbitres(getGenEvent().getArbitres(filtreNom.getText(), filtrePrenom.getText()));
    }
    private void afficherArbitres(ArrayList<Arbitre> arbitres) {
        conteneurJoueurEtape4.getChildren().clear();

        for (Arbitre arbitre : arbitres) {
            CheckBox checkBox = new CheckBox(arbitre.getNom() + " - " + arbitre.getPrenom());

            if (etape1.getInfoTournoi().arbitres.containsKey(arbitre.getIdArbitre())) {
                checkBox.setSelected(true);
            }
            //Assimile l'action du cochage/decochage de la checkbox a l'ajout/supression du joueur dans l'appli
            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    etape1.getInfoTournoi().arbitres.put(arbitre.getIdArbitre(), arbitre);
                } else {
                    etape1.getInfoTournoi().arbitres.remove(arbitre.getIdArbitre());
                }
            });

            conteneurJoueurEtape4.getChildren().add(checkBox);
        }
    }




    @FXML
    private void validerEtape4EtpageSuivanteEtape4(ActionEvent event) throws IOException {
        this.validerEtape =true;

        etape1.goToEtape5();

        etape1.getControleur(ControleurCreationTournoiEtape5.class).makeRecap();

        etape1.setButtonValidation(btnAjouterJoueurs, btnAjouterTerrains, btnAjouterArbitres);
    }

    @FXML
    private void pagePrecedenteEtape4(ActionEvent event) throws IOException {
        etape1.goToEtape3();
    }

    @FXML
    private void onButtonVoirAddJoueurs(ActionEvent event) throws IOException{
        etape1.goToEtape2();
    }
    @FXML
    private void onButtonVoirAddTerrains(ActionEvent event) throws IOException{
        etape1.goToEtape3();
    }
    @FXML
    private void onButtonVoirAddArbitres(ActionEvent event) throws IOException{
        etape1.goToEtape4();
    }
    @FXML
    private void btnAdd(){
        if (Utils.correctInputArbitre(tfNom, tfPrenom, tfMail)) {
            getGenEvent().creerArbitre(tfNom.getText(), tfPrenom.getText(), tfMail.getText());
            Utils.wipeTextField(tfNom, tfPrenom, tfMail);

            PropsUtils.createAlertInfo("Arbitre", "L'arbitre a bien été ajouté").showAndWait();
            afficherArbitres(getGenEvent().getArbitres(filtreNom.getText(), filtrePrenom.getText()));

        } else {
            PropsUtils.createAlertErrorForm().showAndWait();
        }
    }
}
