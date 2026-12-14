package com.etapa9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.etapa9.model.CadastrarClientes;

public interface ClienteRepository extends JpaRepository<CadastrarClientes, Integer> {
    
}
