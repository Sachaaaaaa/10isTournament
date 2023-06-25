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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;

public class ControleurPlanning extends AbstractControleur {

    @FXML
    private VBox boxPlanning;


    @FXML
    private StackPane conteneurPlanning;


    /**
     * Permet de charger la scene et de créer un planning pour chaque terrain
     */
    @FXML
    public void initialize(){

        Border border = new Border(new BorderStroke(Color.web("#e3e8ed"), BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT));
        int i=0;


        for (Terrain t:getGenEvent().getTerrains()) {
            boxPlanning.getChildren().add(new HBox());
            HBox currentBoxa = (HBox) boxPlanning.getChildren().get(i);
            currentBoxa.setPrefHeight(40);
            Label text = new Label(t.getNom());
            text.setFont(Font.font("Arial", 14));
            text.setPadding(new Insets(13, 0, 13, 0));
            text.setMinWidth(100);
            currentBoxa.getChildren().add(text);
            currentBoxa.setBorder(border);
            for (Match m :t.getMatchsOrdonnes()) {
                if(!m.getDate().isBefore(LocalDate.now())) {
                    HBox currentBox = (HBox) boxPlanning.getChildren().get(i);
                    currentBox.setBorder(border);


                    //currentBox.getChildren().add(new Text(String.valueOf(m.getIdMatch())));
                    Rectangle r = new Rectangle(100, 40);
                    if (m.getDate().isAfter(LocalDate.now())) {
                        r.setFill(Color.web("#fae6d8"));
                        r.setStroke(Color.web("#f1b589"));
                    } else if (m.getDate().isEqual(LocalDate.now())) {
                        r.setFill(Color.web("#d1efec"));
                        r.setStroke(Color.web("#76cfc5"));
                    }
                    //r.setStroke(Color.BLUE);
                    r.setStrokeWidth(1.0);
                    Text texte = new Text(m.getDate().toString());
                    StackPane stackpane = new StackPane(r, texte);
                    currentBox.getChildren().add(stackpane);
                }

            }
            i++;
        }

    }

}
