package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Tournoi;
import fr.uga.iut2.genevent.util.PropsUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.*;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;


public class ListeTournoiControleur extends AbstractControleur {

    @FXML
    private VBox listeTournoi;

    private boolean ancien=false;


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
            if (i < numCols - 2) {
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
        Button btnE = PropsUtils.createEditButton();
        Button btnS = PropsUtils.createSupprimerButton();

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


        // TODO Mettre des bordures plus lisses sur les bords
        root.setBorder(new Border(new BorderStroke(javafx.scene.paint.Color.BLACK,
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        root.setPadding(new Insets(10, 10, 10, 10));

        // Ajoute de evenements sur les boutons.
        btnVoirJoueurs.setOnAction(event -> {
            ControleurListeJoueurs controleur = new ControleurListeJoueurs();
            controleur.init(getControleurMenuBar(), tournoi);
            OnButtonVoir(CHEMIN_LISTE_JOUEURS, controleur);
        });
        btnVoirArbitres.setOnAction(event -> {
            ListeArbitresControleur controleur = new ListeArbitresControleur();
            controleur.init(getControleurMenuBar(), tournoi);
            OnButtonVoir(CHEMIN_LISTE_ARBITRES, controleur);
        });
        btnVoirTerrains.setOnAction(event -> {
            ListeTerrainsControleur controleur = new ListeTerrainsControleur();
            controleur.init(getControleurMenuBar(), tournoi);
            OnButtonVoir(CHEMIN_LISTE_TERRAINS, controleur);
        });
        btnE.setOnAction(event -> {
            ControleurModifierTournoiMain controleur = new ControleurModifierTournoiMain();
            controleur.init(getControleurMenuBar(), tournoi);
            OnButtonVoir(CHEMIN_MODIFIER_TOURNOI_MAIN, controleur);
        });

        btnArborescence.setOnAction(event -> {
            ControleurArborescence controleur = new ControleurArborescence();
            controleur.init(getControleurMenuBar(), tournoi);
            OnButtonVoir(CHEMIN_LISTE_ARBORESCENCE, controleur);
        });

        return root;

    }


    private void updateView() {
        for (Tournoi tournoi : getGenEvent().getTournois()) {
            if (LocalDate.now().compareTo(tournoi.getDate())<0){
                GridPane pane = createTournoiElement(tournoi);
                listeTournoi.getChildren().add(pane);
            }
        }
    }

    @FXML
    private void updateAncien(ActionEvent event) throws IOException {
        if (!ancien){
            ancien=true;
            for (Tournoi tournoi : getGenEvent().getTournois()) {
                if (LocalDate.now().compareTo(tournoi.getDate()) > 0) {
                    GridPane pane = createTournoiElement(tournoi);
                    listeTournoi.getChildren().add(pane);
                }
            }
        }



    }

    @FXML
    private void onButtonCreate(ActionEvent event) throws IOException {
        getControleurMenuBar().loadContent(CHEMIN_CREER_TOURNOI_ETAPE_1, new ControleurCreationTournoiEtape1());
    }


    private void OnButtonVoir(String scene, AbstractControleur controleur) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(scene));
        loader.setController(controleur);
        try {
            getControleurMenuBar().setContent(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
