
package com.etapa9.controllerRest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etapa9.model.CadastrarProdutos;
import com.etapa9.service.ProdutoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
public class ProdutoControllerRest {

    @Autowired
    private final ProdutoService produtoService;

    public ProdutoControllerRest(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<CadastrarProdutos> criarProduto(@Valid @RequestBody CadastrarProdutos produto) {
        CadastrarProdutos p = produtoService.validarProduto(produto);
        return new ResponseEntity<>(p, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CadastrarProdutos>> listarProdutos() {
        List<CadastrarProdutos> p = produtoService.listarTodos();
        return new ResponseEntity<>(p, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CadastrarProdutos> buscarProduto(@PathVariable int id) {
        CadastrarProdutos p = produtoService.buscarPorId(id);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CadastrarProdutos> atualizarProduto(@PathVariable int id, @Valid @RequestBody CadastrarProdutos produto) {
        CadastrarProdutos p = produtoService.atualizar(id, produto);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirProduto(@PathVariable int id) {
        produtoService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
