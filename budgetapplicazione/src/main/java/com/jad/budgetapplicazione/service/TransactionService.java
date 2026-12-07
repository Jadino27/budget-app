package com.jad.budgetapplicazione.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jad.budgetapplicazione.model.Transaction;

import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class TransactionService {

    private final HttpClient httpClient;
    private final Gson gson;

    public TransactionService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new GsonBuilder().create();
    }
    public TransactionService(HttpClient httpClient) {
        this.httpClient = httpClient;
        this.gson = new GsonBuilder().create();
    }

    // Metodo per ottenere tutte le transazioni di un utente specifico
    public CompletableFuture<List<Transaction>> getTransactionsByUserId(Long userId) {
        String url = "http://localhost:8080/api/transactions/user/" + userId;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200) {
                        Type listType = new TypeToken<List<Transaction>>() {}.getType();
                        return gson.fromJson(response.body(), listType);
                    } else {
                        throw new RuntimeException("Failed to fetch transactions: " + response.body());
                    }
                });
    }

    public CompletableFuture<HttpResponse<String>> deleteTransaction(Long userId, Long transactionId) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/transactions/user/" + userId + "/transactions/" + transactionId))
                .DELETE()
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString());
    }


    // Metodo per inviare una nuova transazione al server
    public CompletableFuture<HttpResponse<String>> addTransaction(Transaction transaction, Long userId) {
        String json = gson.toJson(transaction);
        String url = "http://localhost:8080/api/transactions/user/" + userId;
        System.out.println("Invio della transazione: " + json + " a " + url);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString());
    }

    // Metodo ausiliario per deserializzare la lista di transazioni da JSON a oggetti Java
    private List<Transaction> parseTransactionsJson(String json) {
        Type listType = new TypeToken<List<Transaction>>() {}.getType();
        return gson.fromJson(json, listType);
    }
}


