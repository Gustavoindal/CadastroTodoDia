package com.etapa9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.etapa9.model.CadastrarProdutos;

public interface ProdutosRepository extends JpaRepository<CadastrarProdutos, Integer> {
    
}
