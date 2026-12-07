package com.jad.budgetapplicazione.controller;

import com.jad.budgetapplicazione.MainApp;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class FirstPageController {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private MainApp mainApp; // Riferimento all'app principale

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    protected void initializeDatabase(ActionEvent event) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/db/init"))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(body -> {
                    System.out.println(body);
                    if (body.contains("Database inizializzato con successo")) {
                        Platform.runLater(() -> {
                            try {
                                mainApp.showLoginScreen(); // Questo metodo cambia la scena nel thread dell'UI
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        });
                    }
                });
    }

}
