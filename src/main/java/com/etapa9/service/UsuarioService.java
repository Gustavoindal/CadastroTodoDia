
package com.etapa9.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.etapa9.repository.UsuarioRepository;
import com.etapa9.exception.ResourceNotFoundException;
import com.etapa9.model.Usuario;

@Service
public class UsuarioService {

    @Autowired
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario validarUsuario(Usuario u) {

        validarCampos(u);
        return usuarioRepository.save(u);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(int id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuário não encontrado com ID: " + id));
    }

    public Usuario atualizar(int id, Usuario u) {

        buscarPorId(id);

        u.setID(id);

        validarCampos(u);

        return usuarioRepository.save(u);
    }

    public void excluir(int id) {

        Usuario usuario = buscarPorId(id);

        usuarioRepository.delete(usuario);
    }

    private void validarCampos(Usuario u) {

        if (u.getLogin() == null || u.getLogin().isEmpty()) {
            throw new ResourceNotFoundException("O campo Login é obrigatório");
        }

        if (u.getSenha() == null || u.getSenha().isEmpty()) {
            throw new ResourceNotFoundException("O campo senha é obrigatório");
        }

        if (u.getPerfil() == null || u.getPerfil().isEmpty()) {
            throw new ResourceNotFoundException("O campo perfil é obrigatório");
        }
    }
}
