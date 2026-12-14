
package com.etapa9.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etapa9.repository.ProdutosRepository;
import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.CadastrarProdutos;

@Service
public class ProdutoService {

    private final ProdutosRepository produtoRepository;

    public ProdutoService(ProdutosRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public CadastrarProdutos validarProduto(CadastrarProdutos p) {

        validarCampos(p);

        return produtoRepository.save(p);
    }

    public List<CadastrarProdutos> listarTodos() {
        return produtoRepository.findAll();
    }

    public CadastrarProdutos buscarPorId(int id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Produto não encontrado com ID: " + id));
    }

    public CadastrarProdutos atualizar(int id, CadastrarProdutos p) {

        buscarPorId(id);

        p.setID(id);

        validarCampos(p);

        return produtoRepository.save(p);
    }

    public void excluir(int id) {

        CadastrarProdutos produto = buscarPorId(id);

        produtoRepository.delete(produto);
    }

    private void validarCampos(CadastrarProdutos p) {

        if (p == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }

        if (p.getNome() == null || p.getNome().isBlank()) {
            throw new IllegalArgumentException("O campo nome é obrigatório");
        }

        if (p.getTipo() == null || p.getTipo().isBlank()) {
            throw new IllegalArgumentException("O campo tipo é obrigatório");
        }

        if (p.getEstoque() < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo");
        }

        if (!Double.isFinite(p.getPrecoCusto()) || p.getPrecoCusto() < 0) {
            throw new IllegalArgumentException("Preço de custo inválido");
        }

        if (!Double.isFinite(p.getValorUnitario()) || p.getValorUnitario() < 0) {
            throw new IllegalArgumentException("Valor unitário inválido");
        }

        if (!Double.isFinite(p.getMargemLucro())
                || p.getMargemLucro() < 0
                || p.getMargemLucro() > 100) {
            throw new IllegalArgumentException("A margem de lucro deve estar entre 0 e 100");
        }

        if (p.getFornecedor() == null) {
            throw new IllegalArgumentException("O fornecedor é obrigatório");
        }
    }
}
