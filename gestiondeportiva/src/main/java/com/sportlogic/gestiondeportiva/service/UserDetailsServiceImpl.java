package com.sportlogic.gestiondeportiva.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority; 
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sportlogic.gestiondeportiva.repository.UsuarioRepository;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UserDetailsServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.sportlogic.gestiondeportiva.model.Usuario usuario = usuarioRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        
        // Mapea el usuario de tu base de datos al UserDetails de Spring Security.
        return new User(
            usuario.getUsername(),
            usuario.getPassword(), // Contraseña hasheada
            usuario.getHabilitado(), // Habilitado (enabled)
            true, // account non-expired
            true, // credentials non-expired
            true, // account non-locked
            Collections.singletonList(
                // Se debe usar el prefijo "ROLE_" para la autorización basada en roles
                new SimpleGrantedAuthority("ROLE_" + usuario.getRol().name())
            )
        );
    }
}