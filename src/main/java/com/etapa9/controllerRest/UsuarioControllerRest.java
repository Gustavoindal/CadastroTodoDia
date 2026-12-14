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
import com.etapa9.model.Usuario;
import com.etapa9.service.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuario")
public class UsuarioControllerRest {
    
    @Autowired
    private final UsuarioService usuarioService;

    public UsuarioControllerRest(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> criarUsuario (@Valid @RequestBody Usuario usuario) {
        Usuario u = usuarioService.validarUsuario(usuario);
        return new ResponseEntity<>(u, HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios () {
        List<Usuario> usuarios = usuarioService.listarTodos();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuario(@PathVariable int id) {
        Usuario usuario = usuarioService.buscarPorId(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizarUsuario(@PathVariable int id, @Valid @RequestBody Usuario usuario) {
        Usuario u = usuarioService.atualizar(id, usuario);
        return new ResponseEntity<>(u, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Usuario> excluirUsuario(@PathVariable int id) {
        usuarioService.excluir(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
