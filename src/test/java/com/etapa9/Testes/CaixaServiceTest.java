package com.etapa9.Testes;

import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.CadastrarClientes;
import com.etapa9.model.CadastrarFornecedores;
import com.etapa9.model.CadastrarProdutos;
import com.etapa9.model.Caixa;
import com.etapa9.repository.CaixaRepository;
import com.etapa9.service.CaixaService;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CaixaServiceTest {

    @Mock
    private CaixaRepository caixaRepository;

    private CaixaService caixaService;

    private CadastrarClientes cliente;
    private CadastrarProdutos produto;

    @BeforeEach
    public void setUp() {
        caixaService = new CaixaService(caixaRepository);

        cliente = new CadastrarClientes();
        cliente.setNome("Nome");
        cliente.setEndereco("Endereco");
        cliente.setTelefone("51999999999");
        cliente.setEmail("email@email.com");
        cliente.setCPF("123.123.123-12");

        CadastrarFornecedores fornecedor = new CadastrarFornecedores();
        fornecedor.setNome("Nome");
        fornecedor.setEmail("Email@email.com");
        fornecedor.setTelefone("12312312312");
        fornecedor.setEndereco("endereco");
        fornecedor.setRua("rua");
        fornecedor.setBairro("bairro");
        fornecedor.setEstado("estado");
        fornecedor.setCEP("12345-123");
        fornecedor.setCNPJ("12.123.123/1234-12");
        fornecedor.setHistoricoFornecimento("historico");
        fornecedor.setRamoAtuacao("ramo");

        produto = new CadastrarProdutos();
        produto.setNome("nome");
        produto.setTipo("tipo");
        produto.setFornecedor(fornecedor);
    }

    private Caixa criarCaixa(CadastrarClientes cli, CadastrarProdutos prod, String formaPagamento, int quantidade) {
        Caixa caixa = new Caixa();
        caixa.setCliente(cli);
        caixa.setProduto(prod);
        caixa.setFormaPagamento(formaPagamento);
        caixa.setQuantidadeVendida(quantidade);
        return caixa;
    }

    @Test
    public void deveCadastrarCaixaValido() {
        Caixa caixa = criarCaixa(cliente, produto, "PIX", 1);
        when(caixaRepository.save(any(Caixa.class))).thenReturn(caixa);

        Caixa resultado = caixaService.validarCaixa(caixa);

        assertNotNull(resultado);
        assertEquals("PIX", resultado.getFormaPagamento());
        verify(caixaRepository).save(caixa);
    }

    @Test
    public void deveLancarExcecaoQuandoClienteNulo() {
        Caixa caixa = criarCaixa(null, produto, "PIX", 1);

        assertThrows(ResourceNotFoundException.class, () -> {
            caixaService.validarCaixa(caixa);
        });

        verifyNoInteractions(caixaRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoProdutoNulo() {
        Caixa caixa = criarCaixa(cliente, null, "PIX", 1);

        assertThrows(ResourceNotFoundException.class, () -> {
            caixaService.validarCaixa(caixa);
        });

        verifyNoInteractions(caixaRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoFormaPagamentoVazia() {
        Caixa caixa = criarCaixa(cliente, produto, "", 1);

        assertThrows(ResourceNotFoundException.class, () -> {
            caixaService.validarCaixa(caixa);
        });

        verifyNoInteractions(caixaRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoQuantidadeNegativa() {
        Caixa caixa = criarCaixa(cliente, produto, "PIX", -1);

        assertThrows(ResourceNotFoundException.class, () -> {
            caixaService.validarCaixa(caixa);
        });

        verifyNoInteractions(caixaRepository);
    }

    @Test
    public void deveBuscarPorIdQuandoExistir() {
        Caixa caixa = criarCaixa(cliente, produto, "PIX", 2);
        when(caixaRepository.findById(1)).thenReturn(Optional.of(caixa));

        Caixa encontrada = caixaService.buscarPorId(1);

        assertNotNull(encontrada);
        verify(caixaRepository).findById(1);
    }

    @Test
    public void deveLancarExcecaoAoBuscarIdInexistente() {
        when(caixaRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            caixaService.buscarPorId(99);
        });

        verify(caixaRepository).findById(99);
        verify(caixaRepository, never()).delete(any());
    }
}