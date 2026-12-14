package com.etapa9.controllerWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/fornecedor")
public class FornecedorControllerWeb {

    @GetMapping("/cadastro")
    public String formularioFornecedor() {
        return "FornecedoresHTML";
    }
    @GetMapping("/lista")
    public String listaFornecedores() {
        return "FornecedoresLista";
    }
    @GetMapping("/editar/{id}")
    public String editarFornecedor(@PathVariable int id, Model model) {
        model.addAttribute("id",id);
        return "editarFornecedor";
    }

    
}
