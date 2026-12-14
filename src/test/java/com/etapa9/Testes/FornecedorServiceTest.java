package com.etapa9.Testes;

import com.etapa9.model.CadastrarFornecedores;
import com.etapa9.repository.FornecedorRepository;
import com.etapa9.service.FornecedorService;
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
public class FornecedorServiceTest {

    @Mock
    private FornecedorRepository fornecedorRepository;

    private FornecedorService fornecedorService;

    @BeforeEach
    public void setUp() {
        fornecedorService = new FornecedorService(fornecedorRepository);
    }

    private CadastrarFornecedores criarFornecedor(
            String nome, String email, String telefone, String endereco,
            String rua, String bairro, String estado, String cep,
            String cnpj, String historico, String ramo) {
        CadastrarFornecedores f = new CadastrarFornecedores();
        f.setNome(nome);
        f.setEmail(email);
        f.setTelefone(telefone);
        f.setEndereco(endereco);
        f.setRua(rua);
        f.setBairro(bairro);
        f.setEstado(estado);
        f.setCEP(cep);
        f.setCNPJ(cnpj);
        f.setHistoricoFornecimento(historico);
        f.setRamoAtuacao(ramo);
        return f;
    }

    private CadastrarFornecedores criarFornecedorPadrao() {
        return criarFornecedor(
                "Nome", "Email@email.com", "12312312312", "endereco",
                "rua", "bairro", "estado", "12345-123",
                "12.123.123/1234-12", "historico", "ramo"
        );
    }

    @Test
    public void deveCadastrarFornecedorValido() {
        CadastrarFornecedores f = criarFornecedorPadrao();
        when(fornecedorRepository.save(any(CadastrarFornecedores.class))).thenReturn(f);

        CadastrarFornecedores salvo = fornecedorService.validarFornecedor(f);

        assertNotNull(salvo);
        assertEquals("Nome", salvo.getNome());
        verify(fornecedorRepository).save(f);
    }

    @Test
    public void deveLancarExcecaoQuandoFornecedorInvalido() {
        CadastrarFornecedores f = criarFornecedor(
                "", "", "", "", "", "", "", "", "", "", ""
        );

        assertThrows(IllegalArgumentException.class, () -> {
            fornecedorService.validarFornecedor(f);
        });

        verifyNoInteractions(fornecedorRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoFornecedorNulo() {
        assertThrows(RuntimeException.class, () -> {
            fornecedorService.validarFornecedor(null);
        });

        verifyNoInteractions(fornecedorRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoEmailInvalido() {
        CadastrarFornecedores f = criarFornecedorPadrao();
        f.setEmail("Email");

        assertThrows(IllegalArgumentException.class, () -> {
            fornecedorService.validarFornecedor(f);
        });

        verifyNoInteractions(fornecedorRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoTelefoneInvalido() {
        CadastrarFornecedores f = criarFornecedorPadrao();
        f.setTelefone("123");

        assertThrows(IllegalArgumentException.class, () -> {
            fornecedorService.validarFornecedor(f);
        });

        verifyNoInteractions(fornecedorRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoCepInvalido() {
        CadastrarFornecedores f = criarFornecedorPadrao();
        f.setCEP("123");

        assertThrows(IllegalArgumentException.class, () -> {
            fornecedorService.validarFornecedor(f);
        });

        verifyNoInteractions(fornecedorRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoCnpjInvalido() {
        CadastrarFornecedores f = criarFornecedorPadrao();
        f.setCNPJ("123");

        assertThrows(IllegalArgumentException.class, () -> {
            fornecedorService.validarFornecedor(f);
        });

        verifyNoInteractions(fornecedorRepository);
    }
}