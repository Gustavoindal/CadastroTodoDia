package com.etapa9.controllerWeb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/cliente")
public class ClienteControllerWeb {
    
    @GetMapping("/cadastro")
    public String formularioCliente() {
        return "ClientesHTML";
    }
    @GetMapping("/lista")
    public String listaClientes() {
        return "ClientesLista";
    }
    @GetMapping("/editar/{id}")
    public String editarClientes(@PathVariable int id) {
        return "EditarClientes";
    }
}
