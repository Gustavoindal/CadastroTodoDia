
package com.etapa9.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;

import lombok.Data;

@Data
@Entity
public class CadastrarProdutos {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int ID;

    @NotBlank(message = "O campo nome é obrigatório")
    private String nome;

    @NotBlank(message = "O campo tipo é obrigatório")
    private String tipo;

    @Min(value = 0, message = "O estoque não pode ser negativo")
    @Max(value = 1000000, message = "O estoque não pode ultrapassar 1.000.000")
    private int estoque;

    @DecimalMin(value = "0.0", message = "O preço de custo não pode ser negativo")
    @DecimalMax(value = "99999999.99", message = "O preço de custo ultrapassou o limite permitido")
    private double precoCusto;

    @DecimalMin(value = "0.0", message = "O valor unitário não pode ser negativo")
    @DecimalMax(value = "99999999.99", message = "O valor unitário ultrapassou o limite permitido")
    private double valorUnitario;

    @DecimalMin(value = "0.0", message = "A margem de lucro não pode ser negativa")
    @DecimalMax(value = "100.0", message = "A margem de lucro não pode ultrapassar 100%")
    private double margemLucro;

    @ManyToOne
    @JoinColumn(name="ID_Fornecedor")
    @NotNull(message = "O fornecedor é obrigatório")
    private CadastrarFornecedores fornecedor;
}
