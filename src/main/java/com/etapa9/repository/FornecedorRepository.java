package com.etapa9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.etapa9.model.CadastrarFornecedores;

public interface FornecedorRepository extends JpaRepository<CadastrarFornecedores, Integer> {
    
}
