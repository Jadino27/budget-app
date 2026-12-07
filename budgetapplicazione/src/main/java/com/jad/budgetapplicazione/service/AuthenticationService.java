package com.jad.budgetapplicazione.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jad.budgetapplicazione.model.User;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class AuthenticationService {

    private final HttpClient httpClient;
    private final Gson gson;

    public AuthenticationService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new GsonBuilder().create();
    }

    public CompletableFuture<Long> sendLoginDetails(String email, String password) {
        var loginDetails = new LoginDetails(email, password);
        String json = gson.toJson(loginDetails);
        System.out.println(json);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/users/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200) {
                        // Deserializza la risposta per ottenere l'ID utente
                        Map<String,Object> responseMap = gson.fromJson(response.body(), Map.class);
                        return ((Double) responseMap.get("userId")).longValue(); // Gson converte numeri in Double
                    } else {
                        throw new RuntimeException("Login fallito");
                    }
                });
    }

    private class LoginDetails {
        String email;
        String password;

        public LoginDetails(String email, String password) {
            this.email = email;
            this.password = password;
        }

    }
    public CompletableFuture<User> registerUser(String email, String password) {
        var userDetails = new LoginDetails(email, password);
        String json = gson.toJson(userDetails);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/users/register"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200) {
                        // Deserializza la risposta per ottenere l'utente
                        return gson.fromJson(response.body(), User.class);
                    } else {
                        throw new RuntimeException("Registrazione fallita: " + response.body());
                    }
                });
    }


}

