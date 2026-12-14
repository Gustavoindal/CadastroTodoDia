package com.etapa9.controllerWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/usuario")
public class UsuarioControllerWeb {

    @GetMapping("/cadastro")
    public String cadastrarUsuario() {
        return "UsuariosHTML";
    }

    @GetMapping("/lista")
    public String listarUsuarios() {
        return "UsuarioListaHTML";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "EditarUsuarioHTML";
    }
}