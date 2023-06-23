package fr.uga.iut2.genevent.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class PropsUtils {

    public static int errorInt = 0;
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

    public static Alert createAlertInfo() {
        return createAlert(Alert.AlertType.INFORMATION, "Message", "Information", "Ajout effectué avec succès");
    }
    public static Alert createAlertErrorForm() {
        errorInt++;

        String message = "Veuillez remplir correctement tous les champs en rouge";
        if (errorInt > 5) {
            message = "Espèce d'autiste va remplie les champs";
        } else if (errorInt > 6) {
            message = "Oh sale fils de pute je a";
        }
        return createAlert(Alert.AlertType.ERROR, "Message", "Erreur dans le formulaire", message);
    }
    public static Alert createAlertConfirmModif() {
        return createAlert(Alert.AlertType.CONFIRMATION, "Message", "Confirmation de changement", "Voulez-vous vraiment procéder a cette modification ?");
    }
    public static Alert createSuppressionAlert() {
        return createAlert(Alert.AlertType.CONFIRMATION, "Message", "Confirmation de suppression", "Voulez-vous vraiment procéder a cette suppression ?");
    }

    public static Alert createAlert(Alert.AlertType type, String title, String headerText, String contentText) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        return alert;
    }

    

}
