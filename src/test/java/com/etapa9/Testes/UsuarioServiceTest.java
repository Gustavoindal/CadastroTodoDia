package com.etapa9.Testes;

import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.Usuario;
import com.etapa9.repository.UsuarioRepository;
import com.etapa9.service.UsuarioService;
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
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    private UsuarioService usuarioService;

    @BeforeEach
    public void setUp() {
        usuarioService = new UsuarioService(usuarioRepository);
    }

    private Usuario criarUsuario(String login, String senha, String perfil) {
        Usuario u = new Usuario();
        u.setLogin(login);
        u.setSenha(senha);
        u.setPerfil(perfil);
        return u;
    }

    @Test
    public void deveCadastrarUsuarioValido() {
        Usuario u = criarUsuario("Login123", "senha123", "perfil123");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(u);

        Usuario salvo = usuarioService.validarUsuario(u);

        assertNotNull(salvo);
        assertEquals("Login123", salvo.getLogin());
        verify(usuarioRepository).save(u);
    }

    @Test
    public void deveLancarExcecaoQuandoUsuarioInvalido() {
        Usuario u = criarUsuario("", "", "");

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.validarUsuario(u);
        });

        verifyNoInteractions(usuarioRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoLoginVazio() {
        Usuario u = criarUsuario("", "senha123", "perfil123");

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.validarUsuario(u);
        });

        verifyNoInteractions(usuarioRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoSenhaVazia() {
        Usuario u = criarUsuario("Login123", "", "perfil123");

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.validarUsuario(u);
        });

        verifyNoInteractions(usuarioRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoPerfilVazio() {
        Usuario u = criarUsuario("Login123", "senha123", "");

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.validarUsuario(u);
        });

        verifyNoInteractions(usuarioRepository);
    }

    @Test
    public void deveLancarExcecaoQuandoUsuarioNulo() {
        assertThrows(RuntimeException.class, () -> {
            usuarioService.validarUsuario(null);
        });

        verifyNoInteractions(usuarioRepository);
    }

    @Test
    public void deveBuscarPorIdQuandoExistir() {
        Usuario u = criarUsuario("Login123", "senha123", "perfil123");
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(u));

        Usuario encontrado = usuarioService.buscarPorId(1);

        assertNotNull(encontrado);
        verify(usuarioRepository).findById(1);
    }

    @Test
    public void deveLancarExcecaoAoBuscarIdInexistente() {
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.buscarPorId(99);
        });

        verify(usuarioRepository).findById(99);
        verify(usuarioRepository, never()).delete(any());
    }
}