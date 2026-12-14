package com.etapa9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.etapa9.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
}
