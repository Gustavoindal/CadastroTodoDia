package com.etapa9.controllerWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/produto")
public class ProdutoControllerWeb {

    @GetMapping("/cadastro")
    public String cadastrarProduto() {
        return "ProdutosHTML";
    }

    @GetMapping("/lista")
    public String listarProdutos() {
        return "ProdutosListaHTML";
    }

    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "EditarProdutosHTML";
    }
}