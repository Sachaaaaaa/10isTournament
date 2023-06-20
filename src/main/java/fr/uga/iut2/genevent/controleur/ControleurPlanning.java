package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Match;
import fr.uga.iut2.genevent.modele.Terrain;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;

public class ControleurPlanning {

    @FXML
    private VBox boxPlanning;
    private GenEvent genevent;

    @FXML
    private StackPane conteneurPlanning;

    public void init(GenEvent genevent){
        this.genevent=genevent;
    }

    @FXML
    public void initialize(){
        Border border = new Border(new BorderStroke(Color.web("#e3e8ed"), BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT));
        int i=0;


        for (Terrain t:this.genevent.getTerrains()) {
            boxPlanning.getChildren().add(new HBox());
            for (Match m :t.getMatchsOrdonnes()) {
                HBox currentBox = (HBox) boxPlanning.getChildren().get(i);
                currentBox.setBorder(border);



                //currentBox.getChildren().add(new Text(String.valueOf(m.getIdMatch())));
                Rectangle r = new Rectangle(100, 40, Color.RED);
                if(m.getDate().isAfter(LocalDate.now())){
                    r.setFill(Color.web("#fae6d8"));
                    r.setStroke(Color.web("#f1b589"));
                } else if(m.getDate().isBefore(LocalDate.now())){
                    r.setFill(Color.web("#ced8e0"));
                    r.setStroke(Color.web("#788896"));
                } else {
                    r.setFill(Color.web("#d1efec"));
                    r.setStroke(Color.web("#76cfc5"));
                }
                //r.setStroke(Color.BLUE);
                r.setStrokeWidth(1.0);
                Text texte = new Text(m.getDate().toString());
                StackPane stackpane = new StackPane(r, texte);

                currentBox.getChildren().add(stackpane);


            }
            i++;
        }

        Line line = new Line();
        line.setStartX(0); // Définissez la position x de départ de la ligne
        line.setEndX(0); // Définissez la position x de fin de la ligne
        line.setStartY(0); // Définissez la position y de départ de la ligne
        line.setEndY(500); // Définissez la position y de fin de la ligne
        line.setStrokeWidth(2); // Définissez l'épaisseur de la ligne
        line.setStroke(Color.PURPLE); // Définissez la couleur de la ligne



        Text text = new Text(LocalDate.now().toString());

        VBox conteneurBarre = new VBox(text, line);

        conteneurBarre.setTranslateX(0);
        conteneurBarre.setTranslateY(-50);
        conteneurBarre.setAlignment(Pos.CENTER_LEFT);

        conteneurPlanning.getChildren().add(conteneurBarre);
    }
}
