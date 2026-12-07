package com.jad.budgetapplicazione.controller;

import com.jad.budgetapplicazione.MainApp;
import com.jad.budgetapplicazione.service.AuthenticationService;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label loginMessageLabel;


    private MainApp mainApp; // Riferimento all'app principale

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    protected void handleLoginButtonAction(ActionEvent event) {
        String email = usernameField.getText();
        String password = passwordField.getText();

        AuthenticationService authService = new AuthenticationService();
        authService.sendLoginDetails(email, password)
                .thenAccept(userId -> Platform.runLater(() -> {
                    try {
                        mainApp.showTransactionOverview(userId); // Passa l'ID utente al metodo
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }))
                .exceptionally(ex -> {
                    Platform.runLater(() -> {
                        // Mostra un Alert di errore anziché utilizzare il Label
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Errore di Login");
                        alert.setHeaderText(null); // Nessun header text
                        alert.setContentText("Username o password errati");
                        alert.showAndWait();
                    });
                    return null;
                });
    }

    @FXML
    private void handleCancelAction() {
        // Logica per annullare l'inserimento della transazione
        clearForm();
    }
    @FXML
    private void handleRegisterButtonAction(ActionEvent event) {
        mainApp.showRegistrationForm();
    }

    private void clearForm() {
        usernameField.clear();
        passwordField.clear();
    }



    }


