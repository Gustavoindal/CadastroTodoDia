package com.etapa9.Testes;

import com.etapa9.model.CadastrarFornecedores;
import com.etapa9.model.CadastrarProdutos;
import com.etapa9.repository.ProdutosRepository;
import com.etapa9.service.ProdutoService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {

    @Mock
    private ProdutosRepository produtoRepository;

    private ProdutoService produtoService;

    private CadastrarFornecedores fornecedorValido;

    @BeforeEach
    public void setUp() {
        produtoService = new ProdutoService(produtoRepository);

        fornecedorValido = new CadastrarFornecedores();
        fornecedorValido.setNome("Nome");
        fornecedorValido.setEmail("Email@email.com");
        fornecedorValido.setTelefone("12312312312");
        fornecedorValido.setEndereco("endereco");
        fornecedorValido.setRua("rua");
        fornecedorValido.setBairro("bairro");
        fornecedorValido.setEstado("estado");
        fornecedorValido.setCEP("12345-123");
        fornecedorValido.setCNPJ("12.123.123/1234-12");
        fornecedorValido.setHistoricoFornecimento("historico");
        fornecedorValido.setRamoAtuacao("ramo");
    }

    private CadastrarProdutos criarProduto(
            String nome, String tipo, int estoque, double precoCusto,
            double valorUnitario, double margemLucro, CadastrarFornecedores fornecedor) {
        CadastrarProdutos p = new CadastrarProdutos();
        p.setNome(nome);
        p.setTipo(tipo);
        p.setEstoque(estoque);
        p.setPrecoCusto(precoCusto);
        p.setValorUnitario(valorUnitario);
        p.setMargemLucro(margemLucro);
        p.setFornecedor(fornecedor);
        return p;
    }

    @Test
    public void deveCadastrarProdutoValido() {
        CadastrarProdutos p = criarProduto("nome", "tipo", 10, 20.0, 40.0, 20, fornecedorValido);
        when(produtoRepository.save(any(CadastrarProdutos.class))).thenReturn(p);

        CadastrarProdutos salvo = produtoService.validarProduto(p);

        assertNotNull(salvo);
        assertEquals("nome", salvo.getNome());
        verify(produtoRepository).save(p);
    }

    @Test
    public void deveLancarExcecaoQuandoProdutoInvalido() {
        CadastrarFornecedores fornecedorVazio = new CadastrarFornecedores();
        CadastrarProdutos p = criarProduto("", "", 0, 0.0, 0, 0, fornecedorVazio);

        assertThrows(IllegalArgumentException.class, () -> {
            produtoService.validarProduto(p);
        });

        verifyNoInteractions(produtoRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoProdutoNulo() {
        assertThrows(RuntimeException.class, () -> {
            produtoService.validarProduto(null);
        });

        verifyNoInteractions(produtoRepository);
    }
}