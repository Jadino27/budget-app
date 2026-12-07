package com.jad.budgetservice.controller;

import com.jad.budgetservice.service.DatabaseInitializationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/db")
public class DatabaseController {

    private final DatabaseInitializationService databaseInitializationService;

    @Autowired
    public DatabaseController(DatabaseInitializationService databaseInitializationService) {
        this.databaseInitializationService = databaseInitializationService;
    }

    @PostMapping("/init")
    public ResponseEntity<String> initializeDatabase() {
        try {
            databaseInitializationService.initializeDatabaseIfNeeded();
            return ResponseEntity.ok("Database inizializzato con successo.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'inizializzazione del database: " + e.getMessage());
        }
    }
}

