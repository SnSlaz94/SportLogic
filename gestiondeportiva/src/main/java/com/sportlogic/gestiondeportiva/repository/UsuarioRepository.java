package com.sportlogic.gestiondeportiva.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sportlogic.gestiondeportiva.model.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);                                                                                                                                                                                                                                                                                                                                                      
}
