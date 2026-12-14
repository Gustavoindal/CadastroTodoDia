
package com.etapa9.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.etapa9.repository.CaixaRepository;
import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.Caixa;

@Service
public class CaixaService {

    @Autowired
    private final CaixaRepository caixaRepository;

    public CaixaService(CaixaRepository caixaRepository) {
        this.caixaRepository = caixaRepository;
    }

    public Caixa validarCaixa(Caixa c) {

        validarCampos(c);
        return caixaRepository.save(c);
    }

    public List<Caixa> listarTodos() {
        return caixaRepository.findAll();
    }

    public Caixa buscarPorId(int id) {
        return caixaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Registro do caixa não encontrado com ID: " + id));
    }

    public Caixa atualizar(int id, Caixa c) {

        buscarPorId(id);

        c.setID(id);

        validarCampos(c);

        return caixaRepository.save(c);
    }

    public void excluir(int id) {

        Caixa caixa = buscarPorId(id);

        caixaRepository.delete(caixa);
    }

    private void validarCampos(Caixa c) {

        if (c.getCliente() == null) {
            throw new ResourceNotFoundException("O cliente é obrigatório");
        }

        if (c.getProduto() == null) {
            throw new ResourceNotFoundException("O produto é obrigatório");
        }

        if (c.getFormaPagamento() == null || c.getFormaPagamento().isEmpty()) {
            throw new ResourceNotFoundException("O campo forma de pagamento é obrigatório");
        }

        if (c.getQuantidadeVendida() < 0) {
            throw new ResourceNotFoundException("A quantidade vendida não pode ser negativa");
        }
    }
}
