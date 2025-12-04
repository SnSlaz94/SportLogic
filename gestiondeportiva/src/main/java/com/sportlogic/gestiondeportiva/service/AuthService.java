package com.sportlogic.gestiondeportiva.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sportlogic.gestiondeportiva.model.Usuario;
import com.sportlogic.gestiondeportiva.model.dto.RegistroRequest;
import com.sportlogic.gestiondeportiva.repository.UsuarioRepository;

import java.util.Optional;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registerNewUser(RegistroRequest request) {
        
        Optional<Usuario> existingUser = usuarioRepository.findByUsername(request.getUsername());
        if (existingUser.isPresent()) {
            throw new IllegalStateException("El nombre de usuario " + request.getUsername() + " ya está en uso. Por favor, elija otro.");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(request.getUsername());
        
        nuevoUsuario.setPassword(passwordEncoder.encode(request.getPassword()));
        

        nuevoUsuario.setRol(request.getRol());
        nuevoUsuario.setHabilitado(true);

        return usuarioRepository.save(nuevoUsuario);
    }
    
}
