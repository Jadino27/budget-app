package com.jad.budgetapplicazione.controller;

import com.jad.budgetapplicazione.MainApp;
import com.jad.budgetapplicazione.model.Transaction;
import com.jad.budgetapplicazione.service.TransactionService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class TransactionsOverviewController {

    @FXML
    private ListView<Transaction> transactionListView;

    private MainApp mainApp;

    private Long userId;
    private TransactionService transactionService= new TransactionService();;
    private ObservableList<Transaction> transactionObservableList = FXCollections.observableArrayList();

    // Metodo per inizializzare la classe controller
    @FXML
    private void initialize() {
        // Imposta la ListView per utilizzare l'ObservableList
        transactionListView.setItems(transactionObservableList);
        transactionListView.setCellFactory(listView -> new ListCell<Transaction>() {
            @Override
            protected void updateItem(Transaction transaction, boolean empty) {
                super.updateItem(transaction, empty);
                if (empty || transaction == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    Button deleteButton = new Button("Elimina");
                    deleteButton.setOnAction(event -> confirmAndDeleteTransaction(transaction));
                    VBox vbox = new VBox(new Label("Descrizione: " + transaction.getDescription()),
                            new Label("Importo: " + transaction.getAmount()),
                            new Label("Data: " + transaction.getDate()),
                            deleteButton);
                    vbox.setSpacing(4); // Aggiungi spazio tra le etichette
                    setGraphic(vbox);
                }
            }
        });

    }
    private void confirmAndDeleteTransaction(Transaction transaction) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Conferma eliminazione");
        confirmAlert.setHeaderText("Eliminazione della transazione");
        confirmAlert.setContentText("Sei sicuro di voler eliminare questa transazione?");

        Optional<ButtonType> result = confirmAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Chiama il servizio per eliminare la transazione direttamente se l'utente conferma
            transactionService.deleteTransaction(userId, transaction.getId())
                    .thenAccept(httpResponse -> {
                        if (httpResponse.statusCode() == 200) {
                            Platform.runLater(() -> transactionObservableList.remove(transaction));
                        } else {
                            Platform.runLater(() -> {
                                Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Errore durante l'eliminazione della transazione.");
                                errorAlert.showAndWait();
                            });
                        }
                    });
        }
    }




    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    private void handleAddTransactionAction() {
        try {
            mainApp.showTransactionForm(userId); // Mostra la pagina per aggiungere una nuova transazione
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    public void setUserId(Long userId) {
        // Carica le transazioni dell'utente e aggiornale nella ListView
        this.userId = userId;
        loadUserTransactions(userId);
    }

    public void loadUserTransactions(Long userId) {
        transactionService.getTransactionsByUserId(userId)
                .thenAccept(transactions -> Platform.runLater(() -> {
                    transactionObservableList.clear();
                    transactionObservableList.addAll(transactions);
                }))
                .exceptionally(ex -> {
                    return null;
                });
    }



}