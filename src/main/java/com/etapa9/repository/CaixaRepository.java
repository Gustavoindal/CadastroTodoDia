package com.etapa9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.etapa9.model.Caixa;

public interface CaixaRepository extends JpaRepository<Caixa, Integer> {
    
}
