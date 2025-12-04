package com.sportlogic.gestiondeportiva.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sportlogic.gestiondeportiva.model.Usuario;
import com.sportlogic.gestiondeportiva.model.dto.RegistroRequest;
import com.sportlogic.gestiondeportiva.service.AuthService;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegistroRequest request) {
    if (request.getUsername() == null || request.getPassword() == null || request.getRol() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Faltan campos obligatorios (username, password, rol).");
        }

        try {
            Usuario nuevoUsuario = authService.registerNewUser(request);
            // Retorna 201 Created y un mensaje de éxito
            return ResponseEntity.status(HttpStatus.CREATED).body("Usuario '" + nuevoUsuario.getUsername() + "' registrado exitosamente con el rol: " + nuevoUsuario.getRol().name());
        } catch (IllegalStateException e) {
            // Maneja la excepción si el usuario ya existe (lanzada por AuthService)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            // Captura cualquier otro error del servidor
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error interno del servidor al registrar usuario: " + e.getMessage());
        }
    }
    
}
