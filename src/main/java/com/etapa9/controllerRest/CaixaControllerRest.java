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

import com.etapa9.model.Caixa;
import com.etapa9.service.CaixaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/caixa")
public class CaixaControllerRest {

    @Autowired
    private final CaixaService caixaService;

    public CaixaControllerRest(CaixaService caixaService) {
        this.caixaService = caixaService;
    }

    @PostMapping
    public ResponseEntity<Caixa> criarCaixa(@Valid @RequestBody Caixa caixa) {
        Caixa c = caixaService.validarCaixa(caixa);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Caixa>> listarCaixas() {
        List<Caixa> c = caixaService.listarTodos();
        return new ResponseEntity<>(c, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Caixa> buscarCaixa(@PathVariable int id) {
        Caixa c = caixaService.buscarPorId(id);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Caixa> atualizarCaixa(@PathVariable int id, @Valid @RequestBody Caixa caixa) {
        Caixa c = caixaService.atualizar(id, caixa);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirCaixa(@PathVariable int id) {
        caixaService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}