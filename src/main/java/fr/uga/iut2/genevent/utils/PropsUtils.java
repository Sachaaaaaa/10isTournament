package fr.uga.iut2.genevent.utils;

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
}
