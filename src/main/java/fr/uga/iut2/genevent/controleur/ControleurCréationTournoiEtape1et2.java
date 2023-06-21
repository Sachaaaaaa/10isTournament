package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.exceptions.MatchPasFiniException;
import fr.uga.iut2.genevent.exceptions.NombreArbitresException;
import fr.uga.iut2.genevent.exceptions.NombreJoueursException;
import fr.uga.iut2.genevent.exceptions.NombreTerrainsException;
import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ControleurCréationTournoiEtape1et2 extends AbstractControleur {

    private Tournoi tournoi;
    @FXML private TextField dateTournoi;

    @FXML private TextField lieuTournoi;

    @FXML private TextField nomTournoi;


    public Tournoi getTournoi(){
        return this.tournoi;
    }

    @Override
    public void init(ControleurMenuBar controleur) {
        super.init(controleur);
        // Active la confirmation de changement de fenêtre
        controleur.setConfirmation(true);
    }

    @FXML
    public void initialize(){
        Tournoi t = getGenEvent().creerTournoi("1","gap", LocalDate.parse("2008-01-01"));

        t.addTerrain(getGenEvent().creerTerrain("1", 22));
        t.addTerrain(getGenEvent().creerTerrain("2", 22));
        t.addTerrain(getGenEvent().creerTerrain("3", 22));

        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));
        t.addJoueur(getGenEvent().creerJoueur("1","2",1, "2"));

        t.addArbitre(getGenEvent().creerArbitre("1","2", "2"));


        try {
            t.generateMatchs();
        } catch (NombreJoueursException e) {
            throw new RuntimeException(e);
        } catch (MatchPasFiniException e) {
            throw new RuntimeException(e);
        } catch (NombreTerrainsException e) {
            throw new RuntimeException(e);
        } catch (NombreArbitresException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void validerCreationTournoi(ActionEvent event) throws IOException {
        //DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        //this.tournoi=this.genevent.creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse(dateTournoi.getText(), dateTimeFormatter));

        this.tournoi = getGenEvent().creerTournoi(nomTournoi.getText(), lieuTournoi.getText(), LocalDate.parse("2001-01-01"));

        ControleurCréationTournoiEtape2 ctrl = new ControleurCréationTournoiEtape2();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/creer-tournoi-etape-2.fxml"));
        ctrl.init(getControleurMenuBar(), this);
        fxmlLoader.setController(ctrl);

        getControleurMenuBar().setContent(fxmlLoader.load());
    }


}
