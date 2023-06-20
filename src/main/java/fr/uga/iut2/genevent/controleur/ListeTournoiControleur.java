package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;


public class ListeTournoiControleur {
    private Controleur controleur;

    @FXML
    private VBox listeTournoi;

    public void init(Controleur controleur) {
        this.controleur = controleur;
    }

    @FXML
    private void initialize() {
        updateView();
    }



    private GridPane createTournoiElement(Tournoi tournoi) {
        GridPane root = new GridPane();
        final int numCols = 6 ;
        final int numRows = 2 ;
        for (int i = 0; i < numCols; i++) {
            ColumnConstraints colConst = new ColumnConstraints();
            if (i < numCols - 1) {
                colConst.setPercentWidth(95.0 / (numCols - 1));
            } else {
                colConst.setPercentWidth(95.0 / (numCols - 1) / 2);
            }
            colConst.halignmentProperty().set(javafx.geometry.HPos.CENTER);
            root.getColumnConstraints().add(colConst);
        }
        for (int i = 0; i < numRows; i++) {
            RowConstraints rowConst = new RowConstraints();
            rowConst.setPercentHeight(100.0 / numRows);
            root.getRowConstraints().add(rowConst);


        }

        Label nom = new Label(tournoi.getNom());
        Label nbJoueurs = new Label(String.valueOf(tournoi.getJoueurs().size()));
        Label nbArbitres = new Label(String.valueOf(tournoi.getArbitres().size()));
        Label nbTerrains = new Label(String.valueOf(tournoi.getTerrains().size()));
        Label date = new Label(tournoi.getDate().toString());

        Button btnVoirJoueurs = new Button("Voir Joueurs");
        Button btnVoirArbitres = new Button("Voir Arbitres");
        Button btnVoirTerrains = new Button("Voir Terrains");
        Button btnArborescence = new Button("Arborescence");
        Button btnE = new Button();
        Button btnS = new Button();
        ImageView edit = new ImageView();
        ImageView supprimer = new ImageView();

        btnE.setGraphic(edit);
        btnS.setGraphic(supprimer);

        root.add(nom, 0, 0);
        root.add(nbJoueurs, 1, 0);
        root.add(nbArbitres, 2, 0);
        root.add(nbTerrains, 3, 0);

        root.add(date, 0, 1);
        root.add(btnVoirJoueurs, 1, 1);
        root.add(btnVoirArbitres, 2, 1);
        root.add(btnVoirTerrains, 3, 1);
        root.add(btnArborescence, 4, 1);
        root.add(btnE, 5, 1);
        root.add(btnS, 6, 1);

        // Ajoute le style
        btnVoirJoueurs.getStyleClass().add("btn_voirJAT");
        btnVoirArbitres.getStyleClass().add("btn_voirJAT");
        btnVoirTerrains.getStyleClass().add("btn_voirJAT");
        btnArborescence.getStyleClass().add("btn_voirJAT");

        btnS.getStyleClass().add("btn_delete");
        btnE.getStyleClass().add("btn_edit");

        edit.getStyleClass().add("img_edit");
        supprimer.getStyleClass().add("img_delete");

        edit.fitWidthProperty().set(20);
        edit.fitHeightProperty().set(20);
        supprimer.fitWidthProperty().set(20);
        supprimer.fitHeightProperty().set(20);

        // TODO Mettre des bordures plus lisses sur les bords
        root.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.BLACK,
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        root.setPadding(new Insets(10, 10, 10, 10));


        return root;
    }

    private void updateView() {
        for (Tournoi tournoi : controleur.getGenevent().getTournois()) {
            GridPane pane = createTournoiElement(tournoi);
            listeTournoi.getChildren().add(pane);
        }
    }
}
