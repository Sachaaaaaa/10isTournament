package fr.uga.iut2.genevent.util;

import fr.uga.iut2.genevent.modele.*;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import org.apache.commons.validator.routines.EmailValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.logging.Level;

/**
 * Classe utilitaire contenant des méthodes utiles
 */
public class Utils {
    //region Texte

    /**
     * Met une majuscule au début de la String donnée et met le reste en minuscule
     *
     * @param texte texte
     * @return Texte donné en format "Majuscule"
     */
    public static String toMajuscule(String texte) {
        if (texte == null || texte.isBlank() || texte.isEmpty()) {
            return "";
        }

        StringBuilder builder = new StringBuilder(texte.toLowerCase());
        // Met la première lettre en MAJUSCULE
        builder.setCharAt(0, Character.toUpperCase(texte.charAt(0)));


        for (int i = 1; i < texte.length() - 1; i++) {
            // S'il y a un tiret, met la lettre après en majuscule
            if (builder.charAt(i - 1) == '-') {
                builder.setCharAt(i, Character.toUpperCase(builder.charAt(i)));
            }
        }


        return builder.toString();
    }

    /**
     * Vérifie si les deux strings sont égales, sans tenir compte de la casse
     *
     * @param string   string
     * @param sequence sequence
     * @return true si les deux strings sont égales, false sinon
     */
    public static boolean containsIgnoreCase(String string, String sequence) {
        return string.toLowerCase().contains(sequence.toLowerCase());
    }
    //endregion

    //region Génération aléatoire
    /**
     * Liste de noms pour générer des joueurs, arbitres, etc
     */
    static ArrayList<String> noms = new ArrayList<>(Arrays.asList("Lucas", "Emma", "Liam", "Olivia", "Noah", "Ava", "Benjamin", "Sophia", "Ethan", "Isabella", "Jackson", "Mia", "Aiden", "Charlotte", "Mason", "Amelia", "Caden", "Harper", "Logan", "Evelyn", "Elijah", "Abigail", "Oliver", "Emily", "Jacob", "Elizabeth", "William", "Sofia", "Michael", "Avery", "Alexander", "Ella", "James", "Scarlett", "Benjamin", "Grace", "Victoria", "Jack", "Chloe", "Daniel", "Madison", "Henry", "Aria", "Joseph", "Lily", "Samuel", "Zoe", "David", "Penelope"));

    /**
     * Génère un joueur aléatoire
     *
     * @param genEvent genEvent
     * @return Joueur aléatoire
     */
    public static Joueur generateRandomJoueur(GenEvent genEvent) {
        return genEvent.creerJoueur(noms.get((int) (Math.random() * noms.size())), noms.get((int) (Math.random() * noms.size())), 0, "mail@mail.com"); // Pas très aléatoire pour l'instant
    }

    /**
     * Génère un arbitre aléatoire
     *
     * @param genEvent genEvent
     * @return Arbitre aléatoire
     */
    public static Arbitre generateRandomArbitre(GenEvent genEvent) {
        return genEvent.creerArbitre(noms.get((int) (Math.random() * noms.size())), noms.get((int) (Math.random() * noms.size())), "mail@mail.com"); // Pas très aléatoire pour l'instant
    }

    /**
     * Génère un terrain aléatoire
     *
     * @param genEvent genEvent
     * @return Terrain aléatoire
     */
    public static Terrain generateRandomTerrain(GenEvent genEvent) {
        return genEvent.creerTerrain(noms.get((int) (Math.random() * noms.size())), "adresse", 1500);
    }

    /**
     * Génère un tournoi aléatoire
     *
     * @param genEvent genEvent
     * @return Tournoi aléatoire
     */
    public static Tournoi generateRandomTournoi(GenEvent genEvent) {
        return genEvent.creerTournoi("Tournoi de " + noms.get((int) (Math.random() * noms.size())), "Grenoble", LocalDate.now());
    }

    /**
     * Permet de peupler un tournoi avec des joueurs, arbitres et terrains aléatoires
     *
     * @param genEvent   genEvent
     * @param tournoi    tournoi
     * @param nbJoueurs  nbJoueurs
     * @param nbArbitres nbArbitres
     * @param nbTerrains nbTerrains
     */
    public static void populateTournoi(GenEvent genEvent, Tournoi tournoi, int nbJoueurs, int nbArbitres, int nbTerrains) {
        for (int i = 0; i < nbJoueurs; i++) {
            Joueur joueur = generateRandomJoueur(genEvent);
            tournoi.addJoueur(joueur);
        }

        for (int i = 0; i < nbArbitres; i++) {
            Arbitre arbitre = generateRandomArbitre(genEvent);
            tournoi.addArbitre(arbitre);
        }

        for (int i = 0; i < nbTerrains; i++) {
            Terrain terrain = generateRandomTerrain(genEvent);
            tournoi.addTerrain(terrain);
        }
    }

    /**
     * Remplis les matchs vides avec des scores aléatoires
     *
     * @param tournoi tournoi
     */
    public static void fillEmptyMatchs(Tournoi tournoi) {
        Random random = new Random();
        for (Match match : tournoi.getMatchs()) {
            if (match.getGagnant() != null) {
                continue;
            }


            int scoreA = random.nextInt(10);
            int scoreB = random.nextInt(10);
            if (scoreA == scoreB) { // Pas d'égalité.
                scoreA++;
            }

            match.setScore(scoreA, scoreB);
        }
    }
    //endregion

    //region Vérification

    /**
     * Vérifie si les textFields sont correctement remplis et change la couleur du texte en rouge si ce n'est pas le cas
     *
     * @param textFields textFields
     * @return true si les textFields sont correctement remplis, false sinon
     */
    public static boolean correctTextField(TextField... textFields) {
        boolean correct = true;
        for (TextField textField : textFields) {
            if (textField.getText().isEmpty()) {
                textField.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
                correct = false;
            } else {
                textField.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: grey");
            }
        }
        return correct;
    }

    /**
     * Vérifie si les textFields contenant des mails sont correctement remplis et change la couleur du texte en rouge si ce n'est pas le cas
     *
     * @param textFields textFields
     * @return true si les textFields sont correctement remplis, false sinon
     */
    public static boolean correctTextFieldEmail(TextField... textFields) {
        EmailValidator validator = EmailValidator.getInstance(false, false);
        boolean correct = true;
        for (TextField textField : textFields) {
            if (textField.getText().isEmpty() || !validator.isValid(textField.getText())) {
                textField.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
                correct = false;
            } else {
                textField.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: grey");
            }
        }
        return correct;
    }

    /**
     * Vérifie si un radioButton est sélectionné dans chaque toggleGroup et change la couleur du texte en rouge si ce n'est pas le cas
     *
     * @param toggleGroups toggleGroups
     * @return true si un radioButton est sélectionné dans chaque toggleGroup, false sinon
     */
    public static boolean correctToggleGroup(ToggleGroup... toggleGroups) {
        boolean correct = true;
        for (ToggleGroup toggleGroup : toggleGroups) {
            if (toggleGroup.getSelectedToggle() == null) {
                toggleGroup.getToggles().forEach(toggle -> {
                    RadioButton rb = (RadioButton) toggle;
                    rb.setStyle("-fx-color: red");
                });
                correct = false;
            } else {
                toggleGroup.getToggles().forEach(toggle -> {
                    RadioButton rb = (RadioButton) toggle;
                    rb.setStyle("-fx-color: white");
                });
            }
        }
        return correct;
    }

    /**
     * Vérifie si les textFields contenant des nombres sont correctement remplis et change la couleur du texte en rouge si ce n'est pas le cas
     *
     * @param textFields textFields
     * @return true si les textFields sont correctement remplis, false sinon
     */
    public static boolean correctTextFieldInt(TextField... textFields) {
        boolean correct = true;
        for (TextField textField : textFields) {
            if (textField.getText().isEmpty() || !textField.getText().matches("\\d+")) {
                textField.setStyle("-fx-text-box-border: red; -fx-prompt-text-fill: red");
                textField.clear();
                textField.setPromptText("entrer un nombre");
                correct = false;
            } else {
                textField.setStyle("-fx-text-box-border: gray; -fx-prompt-text-fill: grey");
            }
        }
        return correct;
    }

    /**
     * Vérifie si une date est sélectionnée dans chaque datePicker et change la couleur du texte en rouge si ce n'est pas le cas
     *
     * @param datePickers datePickers
     * @return true si une date est sélectionnée dans chaque datePicker, false sinon
     */
    public static boolean correctDatePicker(DatePicker... datePickers) {
        boolean correct = true;
        for (DatePicker datePicker : datePickers) {
            if (datePicker.getValue() == null) {
                datePicker.setStyle("-fx-color: red;");
                correct = false;
            } else {
                datePicker.setStyle("-fx-color: gray");
            }
        }
        return correct;
    }

    /**
     * Vérifie si les champs pour ajouter un joueur sont correctement remplis
     *
     * @return true si les champs sont correctement remplis, false sinon
     */
    public static boolean correctInputJoueur(ToggleGroup toggleGroup, TextField tfNomJoueur, TextField tfPrenomJoueur, TextField tfMail) {
        boolean correct;
        correct = correctTextField(tfNomJoueur, tfPrenomJoueur);
        correct = correctToggleGroup(toggleGroup) && correct;
        correct = correctTextFieldEmail(tfMail) && correct;
        if (!correct) {
            Log.log(Level.WARNING, "Les champs pour ajouter un joueur ne sont pas correctement remplis");
        }
        return correct;
    }

    /**
     * Vérifie si les champs pour ajouter un arbitre sont correctement remplis
     *
     * @param tfNomArbitre    textfield nom arbitre
     * @param tfPrenomArbitre textfield prenom arbitre
     * @param tfMail          textfield mail arbitre
     * @return true si les champs sont correctement remplis, false sinon
     */
    public static boolean correctInputArbitre(TextField tfNomArbitre, TextField tfPrenomArbitre, TextField tfMail) {
        boolean correct;
        correct = correctTextField(tfNomArbitre, tfPrenomArbitre);
        correct = correctTextFieldEmail(tfMail) && correct;
        if (!correct) {
            Log.log(Level.WARNING, "Les champs pour ajouter un arbitre ne sont pas correctement remplis");
        }
        return correct;
    }

    /**
     * Vérifie si les champs pour ajouter un terrain sont correctement remplis
     *
     * @param tfNomTerrain     textfield nom terrain
     * @param tfAdresseTerrain textfield adresse terrain
     * @param tfNbPlaces       textfield nombre de places
     * @return true si les champs sont correctement remplis, false sinon
     */
    public static boolean correctInputTerrain(TextField tfNomTerrain, TextField tfAdresseTerrain, TextField tfNbPlaces) {
        boolean correct;
        correct = correctTextField(tfNomTerrain, tfAdresseTerrain);
        correct = correctTextFieldInt(tfNbPlaces) && correct;
        if (!correct) {
            Log.log(Level.WARNING, "Les champs pour ajouter un terrain ne sont pas correctement remplis");
        }
        return correct;
    }

    /**
     * Vérifie si les champs pour ajouter un tournoi sont correctement remplis
     *
     * @param tfNomTournoi  textfield nom tournoi
     * @param tfLieuTournoi textfield lieu tournoi
     * @param dpDateTournoi datepicker date tournoi
     * @return true si les champs sont correctement remplis, false sinon
     */
    public static boolean correctInputTournoi(TextField tfNomTournoi, TextField tfLieuTournoi, DatePicker dpDateTournoi) {
        boolean correct;
        correct = correctTextField(tfNomTournoi, tfLieuTournoi);
        correct = correctDatePicker(dpDateTournoi) && correct;
        if (!correct) {
            Log.log(Level.WARNING, "Les champs pour ajouter un tournoi ne sont pas correctement remplis");
        }
        return correct;
    }
    //endregion

    //region Wipe

    /**
     * Permet de vider les champs de texte
     *
     * @param textFields textFields
     */
    public static void wipeTextField(TextField... textFields) {
        for (TextField textField : textFields) {
            textField.setText("");
        }
    }

    /**
     * Permet de désélectionner les radioButtons
     *
     * @param toggleGroups toggleGroups
     */
    public static void wipeToggleGroup(ToggleGroup... toggleGroups) {
        for (ToggleGroup toggleGroup : toggleGroups) {
            toggleGroup.selectToggle(null);
        }
    }
    //endregion
}