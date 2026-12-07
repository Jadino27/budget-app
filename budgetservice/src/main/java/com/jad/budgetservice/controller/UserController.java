package com.jad.budgetservice.controller;

import com.jad.budgetservice.model.User;
import com.jad.budgetservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userService.registerUser(user.getEmail(), user.getPassword());
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginUser) {
        System.out.println("Tentativo di login per l'email: " + loginUser.getEmail());
        User user = userService.findByEmail(loginUser.getEmail());
        if (user == null) {
            System.out.println("Nessun utente trovato con questa email.");
            return ResponseEntity.badRequest().body("Email o password errati");
        }
        if ((user.getPassword()).equals(loginUser.getPassword())) {
            //logica di successo del login
            System.out.println("Utente trovato con email: " + user.getEmail());
            Map<String, Object> loginResponse = new HashMap<>();
            loginResponse.put("message", "Login riuscito");
            loginResponse.put("userId", user.getId());
            return ResponseEntity.ok(loginResponse);
        } else {
            //gestione di credenziali errate
            System.out.println("Nessun utente trovato con questa email.");
            return ResponseEntity.badRequest().body("Email o password errati");
        }
    }

}
