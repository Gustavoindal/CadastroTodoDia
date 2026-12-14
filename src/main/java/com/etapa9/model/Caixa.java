
package com.etapa9.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
public class Caixa {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int ID;

    
    @ManyToOne
    @JoinColumn(name="Cliente")
    @NotNull(message = "O campo cliente é obrigatório")
    CadastrarClientes cliente;
    
    @ManyToOne
    @JoinColumn(name="Produto")
    @NotNull(message = "O campo produto é obrigatório")
    CadastrarProdutos produto;

    @NotBlank (message = "O campo forma de pagamento é obrigatório")
    private String formaPagamento;

    @Min(value = 0, message = "A quantidade vendida não pode ser negativa")
    @Max(value = 99999999, message = "A quantidade vendida ultrapassou o limite permitido")
    private int quantidadeVendida;
}
