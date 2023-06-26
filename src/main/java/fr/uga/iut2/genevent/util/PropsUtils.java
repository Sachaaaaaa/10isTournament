package fr.uga.iut2.genevent.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

/**
 * Classe utilitaire pour créer des composants graphiques
 */
public class PropsUtils {

    /**
     * Permet de créer un bouton d'édition
     *
     * @return le bouton d'édition
     */
    public static Button createEditBoutton() {
        Button btnE = new Button();
        ImageView edit = new ImageView();
        btnE.setGraphic(edit);

        btnE.getStyleClass().add("btn_edit");
        edit.getStyleClass().add("img_edit");

        edit.fitWidthProperty().set(20);
        edit.fitHeightProperty().set(20);

        return btnE;
    }

    /**
     * Permet de créer un bouton de suppression
     *
     * @return le bouton de suppression
     */
    public static Button createSupprimerBoutton() {
        Button btnS = new Button();
        ImageView supprimer = new ImageView();
        btnS.setGraphic(supprimer);

        btnS.getStyleClass().add("btn_delete");
        supprimer.getStyleClass().add("img_delete");

        supprimer.fitWidthProperty().set(20);
        supprimer.fitHeightProperty().set(20);

        return btnS;
    }

    /**
     * Permet de créer une alerte d'information
     *
     * @return l'alerte d'information
     */
    public static Alert createAlertInfo() {
        return createAlert(Alert.AlertType.INFORMATION, "Message", "Information", "Ajout effectué avec succès");
    }

    /**
     * Permet de créer une alerte d'erreur de formulaire
     *
     * @return l'alerte d'erreur de formulaire
     */
    public static Alert createAlertErreurFormulaire() {
        String message = "Veuillez remplir correctement tous les champs en rouge";
        return createAlert(Alert.AlertType.ERROR, "Message", "Erreur dans le formulaire", message);
    }

    /**
     * Permet de créer une alerte de demande de confirmation de modification
     *
     * @return l'alerte de demande de confirmation de modification
     */
    public static Alert createAlertConfirmModif() {
        return createAlert(Alert.AlertType.CONFIRMATION, "Message", "Confirmation de changement", "Voulez-vous vraiment procéder a cette modification ?");
    }

    /**
     * Permet de créer une alerte de demande de confirmation de suppression
     *
     * @return l'alerte de demande de confirmation de suppression
     */
    public static Alert createAlertSupression() {
        return createAlert(Alert.AlertType.CONFIRMATION, "Message", "Confirmation de suppression", "Voulez-vous vraiment procéder a cette suppression ?");
    }

    /**
     * Permet de créer une alerte
     *
     * @param type        type de l'alerte
     * @param title       titre de l'alerte
     * @param headerText  texte de l'entête de l'alerte
     * @param contentText texte du contenu de l'alerte
     * @return
     */
    public static Alert createAlert(Alert.AlertType type, String title, String headerText, String contentText) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        return alert;
    }


}
