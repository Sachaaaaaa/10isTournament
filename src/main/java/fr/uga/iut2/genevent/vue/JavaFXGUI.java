package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.Main;
import fr.uga.iut2.genevent.controleur.AbstractControleur;
import fr.uga.iut2.genevent.controleur.Controleur;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

import fr.uga.iut2.genevent.controleur.ControleurMenuBar;
import fr.uga.iut2.genevent.controleur.HomeFinalControleur;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ComboBoxTreeCell;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import org.apache.commons.validator.routines.EmailValidator;

import static fr.uga.iut2.genevent.controleur.AbstractControleur.*;


/**
 * La classe JavaFXGUI est responsable des interactions avec
 * l'utilisa·teur/trice en mode graphique.
 * <p>
 * Attention, pour pouvoir faire le lien avec le
 * {@link fr.uga.iut2.genevent.controleur.Controleur}, JavaFXGUI n'est pas une
 * sous-classe de {@link javafx.application.Application} !
 * <p>
 * Le démarrage de l'application diffère des exemples classiques trouvés dans
 * la documentation de JavaFX : l'interface est démarrée à l'initiative du
 * {@link fr.uga.iut2.genevent.controleur.Controleur} via l'appel de la méthode
 * {@link #demarrerInteraction()}.
 */
public class JavaFXGUI extends IHM {

    private final Controleur controleur;
    private final CountDownLatch eolBarrier;  // /!\ ne pas supprimer /!\ : suivi de la durée de vie de l'interface

    // éléments vue nouvel·le utilisa·teur/trice
    @FXML private TextField newUserForenameTextField;
    @FXML private TextField newUserSurnameTextField;
    @FXML private TextField newUserEmailTextField;
    @FXML private Button newUserOkButton;
    @FXML private Button newUserCancelButton;

    public JavaFXGUI(Controleur controleur) {
        this.controleur = controleur;

        this.eolBarrier = new CountDownLatch(1);  // /!\ ne pas supprimer /!\
    }

    /**
     * Point d'entrée principal pour le code de l'interface JavaFX.
     *
     * @param primaryStage stage principale de l'interface JavaFX, sur laquelle
     *     définir des scenes.
     *
     * @throws IOException si le chargement de la vue FXML échoue.
     *
     * @see Application#start(Stage)
     */
    private void start(Stage primaryStage) throws IOException {
        // TODO : Désactiver les warnings de JavaFX


        System.out.println("JavaFX version: " + System.getProperties().get("javafx.version"));

        /**
        FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("menubar.fxml"));
        //mainViewLoader.setController(this);

        ControleurMenuBar ctrl = new ControleurMenuBar();
        mainViewLoader.setController(ctrl);
        ctrl.init(this.controleur.getGenevent());

        Scene mainScene = new Scene(mainViewLoader.load());
        primaryStage.setTitle("GenEvent");
        primaryStage.setScene(mainScene);
        primaryStage.show();
        */
        FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource(CHEMIN_MENU_BAR));
        ControleurMenuBar ctrl = new ControleurMenuBar();
        mainViewLoader.setController(ctrl);


        // Charger le fichier FXML inclus avec son contrôleur
        FXMLLoader homeFinalLoader = new FXMLLoader(getClass().getResource(CHEMIN_HOME_FINAL));
        HomeFinalControleur ctrlHomeFinal = new HomeFinalControleur();
        homeFinalLoader.setController(ctrlHomeFinal);
        ctrlHomeFinal.init(ctrl);
        Pane contenuPane = homeFinalLoader.load();
        ctrl.init(this.controleur.getGenevent(), contenuPane);


        HBox root = new HBox();
        root.getChildren().addAll(mainViewLoader.load(), contenuPane);

        Scene mainScene = new Scene(root);
        primaryStage.setTitle("10IS TOURNAMENT MAKER");
        primaryStage.setResizable(false);
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }

//-----  Éléments du dialogue  -------------------------------------------------

    private void exitAction() {
        // fermeture de l'interface JavaFX: on notifie sa fin de vie
        this.eolBarrier.countDown();
    }

    // menu principal  -----

//    @FXML
//    private void newUserMenuItemAction() {
//        this.controleur.saisirUtilisateur();
//    }

    @FXML
    private void exitMenuItemAction() {
        Platform.exit();
        this.exitAction();
    }

    // vue nouvel·le utilisa·teur/trice  -----

//    @FXML
//    private void createNewUserAction() {
//        IHM.InfosUtilisateur data = new IHM.InfosUtilisateur(
//                this.newUserEmailTextField.getText().strip().toLowerCase(),
//                this.newUserSurnameTextField.getText().strip(),
//                this.newUserForenameTextField.getText().strip()
//        );
//        this.controleur.creerUtilisateur(data);
//        this.newUserOkButton.getScene().getWindow().hide();
//    }

    @FXML
    private void cancelNewUserAction() {
        this.newUserCancelButton.getScene().getWindow().hide();
    }

    @FXML
    private void validateTextFields() {
        boolean isValid = true;

        isValid &= validateNonEmptyTextField(this.newUserForenameTextField);
        isValid &= validateNonEmptyTextField(this.newUserSurnameTextField);
        isValid &= validateEmailTextField(this.newUserEmailTextField);

        this.newUserOkButton.setDisable(!isValid);
    }

    private static void markTextFieldErrorStatus(TextField textField, boolean isValid) {
        if (isValid) {
            textField.setStyle(null);
        } else {
            textField.setStyle("-fx-control-inner-background: f8d7da");
        }
    }

    private static boolean validateNonEmptyTextField(TextField textField) {
        boolean isValid = textField.getText().strip().length() > 0;

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }

    private static boolean validateEmailTextField(TextField textField) {
        EmailValidator validator = EmailValidator.getInstance(false, false);
        boolean isValid = validator.isValid(textField.getText().strip().toLowerCase());

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }

//-----  Implémentation des méthodes abstraites  -------------------------------

    @Override
    public void demarrerInteraction() {
        // démarrage de l'interface JavaFX
        Platform.startup(() -> {
            Stage primaryStage = new Stage();
            primaryStage.setOnCloseRequest((WindowEvent t) -> this.exitAction());
            try {
                this.start(primaryStage);
            }
            catch (IOException exc) {
                throw new RuntimeException(exc);
            }
        });

        // attente de la fin de vie de l'interface JavaFX
        try {
            this.eolBarrier.await();
        }
        catch (InterruptedException exc) {
            System.err.println("Erreur d'exécution de l'interface.");
            System.err.flush();
        }
    }

    @Override
    public void informerUtilisateur(String msg, boolean succes) {
        final Alert alert = new Alert(
                succes ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING
        );
        alert.setTitle("GenEvent");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @Override
    public void saisirUtilisateur() {
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("new-user-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Créer un·e utilisa·teur/trice");
            newUserWindow.initModality(Modality.APPLICATION_MODAL);
            newUserWindow.setScene(newUserScene);
            newUserWindow.showAndWait();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    @Override
    public void saisirNouveauTournoi(Set<String> nomsExistants) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
