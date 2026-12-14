package com.etapa9.Testes;

import com.etapa9.model.CadastrarClientes;
import com.etapa9.repository.ClienteRepository;
import com.etapa9.service.ClienteService;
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
public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    private ClienteService clienteService;

    @BeforeEach
    public void setUp() {
        clienteService = new ClienteService(clienteRepository);
    }

    private CadastrarClientes criarCliente(String nome, String endereco, String telefone, String email, String cpf) {
        CadastrarClientes cliente = new CadastrarClientes();
        cliente.setNome(nome);
        cliente.setEndereco(endereco);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);
        cliente.setCPF(cpf);
        return cliente;
    }

    @Test
    public void deveCadastrarClienteValido() {
        CadastrarClientes cliente = criarCliente(
                "Nome", "Endereco", "51999999999", "email@email.com", "123.123.123-12"
        );
        when(clienteRepository.save(any(CadastrarClientes.class))).thenReturn(cliente);

        CadastrarClientes salvo = clienteService.validarCliente(cliente);

        assertNotNull(salvo);
        assertEquals("Nome", salvo.getNome());
        verify(clienteRepository).save(cliente);
    }

    @Test
    public void deveLancarExcecaoQuandoCamposVazios() {
        CadastrarClientes cliente = criarCliente("", "", "", "", "");

        assertThrows(IllegalArgumentException.class, () -> {
            clienteService.validarCliente(cliente);
        });

        verifyNoInteractions(clienteRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoTelefoneInvalido() {
        CadastrarClientes cliente = criarCliente(
                "Nome", "Endereco", "123", "email@email.com", "123.123.123-12"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            clienteService.validarCliente(cliente);
        });

        verifyNoInteractions(clienteRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoCpfInvalido() {
        CadastrarClientes cliente = criarCliente(
                "Nome", "Endereco", "51999999999", "email@email.com", "123"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            clienteService.validarCliente(cliente);
        });

        verifyNoInteractions(clienteRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoEmailInvalido() {
        CadastrarClientes cliente = criarCliente(
                "Nome", "Endereco", "12312312312", "email", "123.123.123-12"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            clienteService.validarCliente(cliente);
        });

        verifyNoInteractions(clienteRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoCamposNulos() {
        CadastrarClientes cliente = criarCliente(null, null, null, null, null);

        assertThrows(IllegalArgumentException.class, () -> {
            clienteService.validarCliente(cliente);
        });

        verifyNoInteractions(clienteRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoClienteNulo() {
        assertThrows(RuntimeException.class, () -> {
            clienteService.validarCliente(null);
        });

        verifyNoInteractions(clienteRepository);
    }
}