package fr.uga.iut2.genevent.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class PropsUtils {
    public static Button createEditButton() {
        Button btnE = new Button();
        ImageView edit = new ImageView();
        btnE.setGraphic(edit);

        btnE.getStyleClass().add("btn_edit");
        edit.getStyleClass().add("img_edit");

        edit.fitWidthProperty().set(20);
        edit.fitHeightProperty().set(20);

        return btnE;
    }

    public static Button createSupprimerButton() {
        Button btnS = new Button();
        ImageView supprimer = new ImageView();
        btnS.setGraphic(supprimer);

        btnS.getStyleClass().add("btn_delete");
        supprimer.getStyleClass().add("img_delete");

        supprimer.fitWidthProperty().set(20);
        supprimer.fitHeightProperty().set(20);

        return btnS;
    }

    public static Alert createAlertInfo(String type, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(type + " ajouté");
        alert.setHeaderText(message);
        return alert;
    }
    public static Alert createAlertErrorForm() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Erreur dans le formulaire");
        alert.setContentText("Veuillez remplir correctement tous les champs en rouge");
        return alert;
    }
    public static Alert createAlertConfirmModif(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de changement");
        alert.setContentText(message);
        return alert;
    }

}
