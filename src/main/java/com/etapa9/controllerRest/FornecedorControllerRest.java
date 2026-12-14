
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
import com.etapa9.model.CadastrarFornecedores;
import com.etapa9.service.FornecedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/fornecedor")
public class FornecedorControllerRest {

    @Autowired
    private final FornecedorService fornecedorService;

    public FornecedorControllerRest(FornecedorService fornecedorService) {
        this.fornecedorService = fornecedorService;
    }

    @PostMapping
    public ResponseEntity<CadastrarFornecedores> criarFornecedor(@Valid @RequestBody CadastrarFornecedores fornecedor) {

        CadastrarFornecedores f = fornecedorService.validarFornecedor(fornecedor);

        return new ResponseEntity<>(f, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CadastrarFornecedores>> listarFornecedores() {
        List<CadastrarFornecedores> f = fornecedorService.listarTodos();
        return new ResponseEntity<>(f, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CadastrarFornecedores> buscarFornecedor(@PathVariable int id) {
        CadastrarFornecedores f = fornecedorService.buscarPorId(id);
        return new ResponseEntity<>(f, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CadastrarFornecedores> atualizarFornecedor(@PathVariable int id, @Valid @RequestBody CadastrarFornecedores fornecedor) {
        CadastrarFornecedores f = fornecedorService.atualizar(id, fornecedor);
        return new ResponseEntity<>(f, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirFornecedor(@PathVariable int id) {
        fornecedorService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
