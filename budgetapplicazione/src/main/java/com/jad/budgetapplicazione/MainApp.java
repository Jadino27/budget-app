package com.jad.budgetapplicazione;

import com.jad.budgetapplicazione.controller.FirstPageController;
import com.jad.budgetapplicazione.controller.LoginController;
import com.jad.budgetapplicazione.controller.TransactionFormController;
import com.jad.budgetapplicazione.controller.TransactionsOverviewController;
import com.jad.budgetapplicazione.controller.RegistrationController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    private Stage primaryStage;


    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;
        showFirstPage();
    }


    public void showFirstPage() throws IOException {
        // Inizializza FXMLLoader e carica il file FXML
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("FirstPage.fxml"));
        Parent root = fxmlLoader.load();

        // Ottieni il controller e imposta il riferimento a MainApp
        FirstPageController firstPageController = fxmlLoader.getController();
        firstPageController.setMainApp(this);

        // Configura la scena e mostra il palcoscenico
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Benvenuto!");
        primaryStage.show();
    }

    public void showLoginScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Login.fxml"));
        Parent root = fxmlLoader.load();
        LoginController loginController = fxmlLoader.getController();
        loginController.setMainApp(this);
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    public void showTransactionOverview(Long userId) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("TransactionsOverview.fxml"));
        Parent root = loader.load();
        TransactionsOverviewController controller = loader.getController();
        controller.setMainApp(this); // Imposta il riferimento a MainApp
        controller.setUserId(userId); // Passa l'ID utente al controller
        controller.loadUserTransactions(userId); // Ricarica le transazioni
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Le tue transazioni");
        primaryStage.show();
    }

    public void showTransactionForm(Long userId) throws IOException {
        // Questo metodo usato per mostrare la UI per inserire una nuova transazione
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("TransactionForm.fxml"));
        Parent root = fxmlLoader.load();
        TransactionFormController controller = fxmlLoader.getController();
        controller.setUserId(userId);
        controller.setMainApp(this);
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        primaryStage.setTitle("Nuova Transazione");
        primaryStage.setScene(scene);

    }
    public void showRegistrationForm() {
        try {
            // Caricamento del layout di registrazione
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(MainApp.class.getResource("RegistrationForm.fxml"));
            AnchorPane registrationForm = (AnchorPane) loader.load();

            // Impostazione della scena
            Scene scene = new Scene(registrationForm);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            primaryStage.setScene(scene);

            // Impostazione del riferimento a MainApp
            // Dando al controller l'accesso a MainApp
            RegistrationController controller = loader.getController();
            controller.setMainApp(this);

            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        launch();
    }
}
