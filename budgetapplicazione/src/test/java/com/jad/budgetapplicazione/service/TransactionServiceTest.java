package com.jad.budgetapplicazione.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import com.jad.budgetapplicazione.model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TransactionServiceTest {

    @Mock
    private HttpClient httpClient;

    @InjectMocks
    private TransactionService transactionService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddTransaction() {
        // Creazione della transazione di test
        Transaction newTransaction = new Transaction("Acquisto", "1000", "Luglio");

        // Preparazione di una risposta HTTP fittizia
        HttpResponse<String> mockResponse = mock(HttpResponse.class);
        when(mockResponse.statusCode()).thenReturn(200);
        when(mockResponse.body()).thenReturn("{\"id\":1,\"description\":\"Acquisto\",\"amount\":\"1000\",\"Date\":\"Luglio\"}");


        // Configura il mock del client HTTP per restituire la risposta fittizia
        when(httpClient.sendAsync(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(CompletableFuture.completedFuture(mockResponse));

        // Chiamata al metodo da testare
        long userId = 1; // Assumiamo questo sia l'ID utente per il test
        CompletableFuture<HttpResponse<String>> result = transactionService.addTransaction(newTransaction, userId);

        // Verifica del risultato
        assertNotNull(result);
        result.thenAccept(response -> {
            assertEquals(200, response.statusCode());
            String responseBody = response.body();
            assertNotNull(responseBody);
            assertTrue(responseBody.contains("\"description\":\"Acquisto\""));
            assertTrue(responseBody.contains("\"amount\":\"1000\""));
            assertTrue(responseBody.contains("\"transactionDate\":\"Luglio\""));
        }).join(); // Usa join per attendere il completamento del future in un contesto di test
    }
}




