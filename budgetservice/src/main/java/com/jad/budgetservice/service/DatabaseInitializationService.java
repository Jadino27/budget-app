package com.jad.budgetservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Service
public class DatabaseInitializationService {

    private final JdbcTemplate jdbcTemplate;
    private DataSource dataSource;
    private final String databaseName="677609";
    private static final String CREATE_USERS_TABLE_SCRIPT =
            "CREATE TABLE IF NOT EXISTS `users` (" +
                    "`id` BIGINT NOT NULL AUTO_INCREMENT, " +
                    "`email` VARCHAR(255) NOT NULL UNIQUE, " +
                    "`password` VARCHAR(255) NOT NULL, " +
                    "PRIMARY KEY (`id`)) " +
                    "ENGINE=InnoDB DEFAULT CHARSET=utf8;";// Punto e virgola qui per terminare la prima istruzione
    private static final String CREATE_TRANSACTION_TABLE_SCRIPT =
            "CREATE TABLE IF NOT EXISTS `transactions` (" +
                    "`id` BIGINT NOT NULL AUTO_INCREMENT, " +
                    "`amount` VARCHAR(255) NULL, " +
                    "`description` VARCHAR(255) NOT NULL, " +
                    "`transaction_date` VARCHAR(255) NULL, " +
                    "`user_id` BIGINT NULL, " +
                    "PRIMARY KEY (`id`), " +
                    "FOREIGN KEY (`user_id`) REFERENCES `users`(`id`)) " +
                    "ENGINE=InnoDB DEFAULT CHARSET=utf8;";

    @Autowired
    public DatabaseInitializationService(DataSource dataSource) {
        this.dataSource = dataSource;
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    public void initializeDatabaseIfNeeded() throws SQLException {
        if (!databaseExists()) {
            createDatabase();
            createTables();
            loadInitialData();
        }
        else{
            System.out.println("Database già esistente");
            JdbcTemplate dbJdbcTemplate = new JdbcTemplate();
            dbJdbcTemplate.setDataSource(dataSource);
            dbJdbcTemplate.execute("USE `" + databaseName + "`");
        }
    }
    private boolean databaseExists() throws SQLException {
        try (Connection conn = dataSource.getConnection();
             ResultSet resultSet = conn.getMetaData().getCatalogs()) {
            while (resultSet.next()) {
                if (databaseName.equals(resultSet.getString(1))) {
                    return true;
                }
            }
            return false;
        }
    }
    private void createDatabase() throws SQLException {
        try (Connection conn = dataSource.getConnection();
             Statement statement = conn.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + databaseName + "`");
        }
    }
    private void createTables() throws SQLException {
        // Utilizza una nuova JdbcTemplate o connessione per il nuovo database
        JdbcTemplate dbJdbcTemplate = new JdbcTemplate();
        dbJdbcTemplate.setDataSource(dataSource);
        dbJdbcTemplate.execute("USE `" + databaseName + "`");
        dbJdbcTemplate.execute(CREATE_USERS_TABLE_SCRIPT);
        dbJdbcTemplate.execute(CREATE_TRANSACTION_TABLE_SCRIPT);
    }

    public void loadInitialData() {
        try {
            String filePath = "init-db.txt";
            List<String> lines = Files.readAllLines(Paths.get(ClassLoader.getSystemResource(filePath).toURI()));
            jdbcTemplate.execute("USE `" + this.databaseName + "`");
            // Processo di inserimento dell'utente
            String[] userFields = lines.get(0).split(",");
            jdbcTemplate.update("INSERT INTO users (email, password) VALUES (?, ?)", userFields[0], userFields[1]);

            // Ottieni l'ID dell'utente appena inserito
            Long userId = jdbcTemplate.queryForObject("SELECT id FROM users WHERE email = ?", Long.class, userFields[0]);

            // Processo di inserimento delle transazioni
            for (String line : lines.subList(1, lines.size())) {
                String[] transactionFields = line.split(",");
                jdbcTemplate.update("INSERT INTO transactions (amount, description, transaction_date, user_id) VALUES (?, ?, ?, ?)",
                        transactionFields[0], transactionFields[1], transactionFields[2], userId);
            }
        } catch (IOException e) {
            System.err.println("Errore durante la lettura del file init-db.txt: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Errore generico durante il caricamento dei dati iniziali: " + e.getMessage());
        }
    }
}



