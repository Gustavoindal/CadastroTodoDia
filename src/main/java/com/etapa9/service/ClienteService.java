
package com.etapa9.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etapa9.model.CadastrarClientes;
import com.etapa9.repository.ClienteRepository;
import com.etapa9.exception.ResourceNotFoundException;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public CadastrarClientes validarCliente(CadastrarClientes c) {

        if (c == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        }

        if (c.getNome() == null || c.getNome().isBlank()) {
            throw new IllegalArgumentException("O campo nome é obrigatório");
        }

        if (c.getEndereco() == null || c.getEndereco().isBlank()) {
            throw new IllegalArgumentException("O campo endereço é obrigatório");
        }

        if (c.getTelefone() == null || !c.getTelefone().matches("\\d{11}")) {
            throw new IllegalArgumentException("Telefone inválido");
        }

        if (c.getEmail() == null || !c.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (c.getCPF() == null || !c.getCPF().matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
            throw new IllegalArgumentException("CPF inválido");
        }

        return clienteRepository.save(c);
    }

    public List<CadastrarClientes> listarTodos() {
        return clienteRepository.findAll();
    }

    public CadastrarClientes buscarPorId(int id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado com ID: " + id));
    }

    public CadastrarClientes atualizar(int id, CadastrarClientes c) {

        if (c == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        }

        buscarPorId(id);

        c.setID(id);

        return validarCliente(c);
    }

    public void excluir(int id) {
        CadastrarClientes cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }
}
