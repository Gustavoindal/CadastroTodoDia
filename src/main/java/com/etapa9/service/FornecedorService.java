
package com.etapa9.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etapa9.repository.FornecedorRepository;
import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.CadastrarFornecedores;

@Service
public class FornecedorService {

    private final FornecedorRepository fornecedorRepository;

    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public CadastrarFornecedores validarFornecedor(CadastrarFornecedores f) {

        validarCampos(f);

        return fornecedorRepository.save(f);
    }

    public List<CadastrarFornecedores> listarTodos() {
        return fornecedorRepository.findAll();
    }

    public CadastrarFornecedores buscarPorId(int id) {
        return fornecedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Fornecedor não encontrado com ID: " + id));
    }

    public CadastrarFornecedores atualizar(int id, CadastrarFornecedores f) {

        buscarPorId(id);

        f.setID(id);

        validarCampos(f);

        return fornecedorRepository.save(f);
    }

    public void excluir(int id) {

        CadastrarFornecedores fornecedor = buscarPorId(id);

        fornecedorRepository.delete(fornecedor);
    }

    private void validarCampos(CadastrarFornecedores f) {

        if (f == null) {
            throw new IllegalArgumentException("Fornecedor não pode ser nulo");
        }

        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new IllegalArgumentException("O campo nome é obrigatório");
        }

        if (f.getEmail() == null || !f.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (f.getTelefone() == null || !f.getTelefone().matches("\\d{11}")) {
            throw new IllegalArgumentException("Telefone inválido");
        }

        if (f.getEndereco() == null || f.getEndereco().isBlank()) {
            throw new IllegalArgumentException("O campo endereço é obrigatório");
        }

        if (f.getRua() == null || f.getRua().isBlank()) {
            throw new IllegalArgumentException("O campo rua é obrigatório");
        }

        if (f.getBairro() == null || f.getBairro().isBlank()) {
            throw new IllegalArgumentException("O campo bairro é obrigatório");
        }

        if (f.getEstado() == null || f.getEstado().isBlank()) {
            throw new IllegalArgumentException("O campo estado é obrigatório");
        }

        if (f.getCEP() == null || !f.getCEP().matches("\\d{5}-\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido");
        }

        if (f.getCNPJ() == null || !f.getCNPJ().matches("\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}")) {
            throw new IllegalArgumentException("CNPJ inválido");
        }

        if (f.getHistoricoFornecimento() == null || f.getHistoricoFornecimento().isBlank()) {
            throw new IllegalArgumentException("O campo Histórico de Fornecimento é obrigatório");
        }

        if (f.getRamoAtuacao() == null || f.getRamoAtuacao().isBlank()) {
            throw new IllegalArgumentException("O campo ramo de atuação é obrigatório");
        }
    }
}
