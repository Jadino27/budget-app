package com.jad.budgetapplicazione.controller;

import com.jad.budgetapplicazione.MainApp;
import com.jad.budgetapplicazione.service.AuthenticationService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

import java.io.IOException;

public class RegistrationController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    private AuthenticationService authService; // Assicurati che questo servizio possa comunicare con il backend
    private MainApp mainApp;

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    public RegistrationController() {
        authService = new AuthenticationService(); // Inizializza il servizio
    }

    @FXML
    private void handleRegisterAction() {
        String email = emailField.getText();
        String password = passwordField.getText();

        authService.registerUser(email, password)
                .thenAccept(user -> Platform.runLater(() -> {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setHeaderText(null);
                    alert.setContentText("Registrazione completata con successo!");
                    alert.showAndWait();
                    clearForm();
                    try {
                        mainApp.showLoginScreen();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }))
                .exceptionally(ex -> {
                    Platform.runLater(() -> {
                        String errorMessage = "Registrazione fallita: " + ex.getMessage();
                        // Controllo specifico per l'errore di duplicazione dell'email
                        if (ex.getMessage().contains("Duplicate entry")) {
                            errorMessage = "Email già registrata";
                        }
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setHeaderText(null);
                        alert.setContentText(errorMessage);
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
    private void clearForm() {
        emailField.clear();
        passwordField.clear();
    }

}

