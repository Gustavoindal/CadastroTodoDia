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
import com.etapa9.model.CadastrarClientes;
import com.etapa9.service.ClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/cliente")
public class ClienteControllerRest {

    @Autowired
    private final ClienteService clienteService;

    public ClienteControllerRest(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<CadastrarClientes> criarCliente(@Valid @RequestBody CadastrarClientes cliente) {
        CadastrarClientes c = clienteService.validarCliente(cliente);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<CadastrarClientes>> listarClientes() {
        List<CadastrarClientes> c = clienteService.listarTodos();
        return new ResponseEntity<>(c, HttpStatus.OK);
    }
    @GetMapping("/{id}") 
    public ResponseEntity<CadastrarClientes> buscarPorID (@PathVariable int id) {
        CadastrarClientes c = clienteService.buscarPorId(id);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CadastrarClientes> atualizarCliente (@PathVariable int id, @Valid @RequestBody CadastrarClientes cliente){
        CadastrarClientes c = clienteService.atualizar(id, cliente);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<CadastrarClientes> excluirCliente (@PathVariable int id) {
        clienteService.excluir(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    
}
