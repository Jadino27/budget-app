package com.jad.budgetapplicazione.controller;

import com.jad.budgetapplicazione.MainApp;
import com.jad.budgetapplicazione.model.Transaction;
import com.jad.budgetapplicazione.service.TransactionService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class TransactionFormController {

    @FXML
    private TextField descriptionTextField;

    @FXML
    private TextField amountTextField;

    @FXML
    private  TextField dateTextField;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    private TransactionService transactionService;
    private Long userId;
    private MainApp mainApp;
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public TransactionFormController() {
        this.transactionService = new TransactionService();
    }

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }



    @FXML
    private void handleSaveAction() {
        String description = descriptionTextField.getText();
        String amountText = amountTextField.getText();
        String transactionDate = dateTextField.getText();

        if (validateInput(description, amountText, transactionDate)) {
            Transaction transaction = new Transaction(description, amountText, transactionDate);
            System.out.println("Salvataggio della transazione: " + transaction);
            transaction.setUserId(userId);
            CompletableFuture<HttpResponse<String>> responseFuture = transactionService.addTransaction(transaction, userId);

            responseFuture.thenAccept(response -> {
                Platform.runLater(() -> {
                    if (response.statusCode() == 200) {
                        showSuccessMessage();
                        clearForm();
                        try {
                            mainApp.showTransactionOverview(userId);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        showErrorMessage("Errore durante il salvataggio della transazione.");
                    }
                });
            }).exceptionally(e -> {
                Platform.runLater(() -> showErrorMessage("Errore di comunicazione con il server."));
                return null;
            });
        } else {
            showErrorMessage("Input non valido.");
        }
    }

    @FXML
    private void handleCancelAction() {
        clearForm();
    }

    private boolean validateInput(String description, String amountText, String transactionDate) {
        return !description.isEmpty() && !amountText.isEmpty() && !transactionDate.isEmpty();
    }

    private void showSuccessMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Successo");
        alert.setHeaderText(null);
        alert.setContentText("Transazione salvata con successo!");

        alert.showAndWait();
    }

    private void showErrorMessage(String errorMsg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText(null);
        alert.setContentText("Si è verificato un errore: " + errorMsg);

        alert.showAndWait();
    }

    private void clearForm() {
        descriptionTextField.clear();
        amountTextField.clear();
        dateTextField.clear();
    }
}

