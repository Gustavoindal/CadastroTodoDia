package com.etapa9.controllerWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/caixa")
public class CaixaControllerWeb {

    @GetMapping("/cadastro")
    public String cadastrarCaixa() {
        return "CaixaHTML";
    }

    @GetMapping("/lista")
    public String listarCaixas() {
        return "CaixaListaHTML";
    }

    @GetMapping("/editar/{id}")
    public String editarCaixa(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "EditarCaixaHTML";
    }
}