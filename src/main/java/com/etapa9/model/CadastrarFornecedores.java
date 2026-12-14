package com.etapa9.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class CadastrarFornecedores {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int ID;
    
    @NotBlank(message = "O campo nome é obrigatório")
    private String nome;
    
    @NotBlank(message = "O campo email é obrigatório")
    private String email;
    
    @NotBlank(message = "O campo telefone é obrigatório")
    private String telefone;
    
    @NotBlank(message = "O campo endereço é obrigatório")
    private String endereco;
    
    @NotBlank(message = "O campo rua é obrigatório")
    private String rua;

    @NotBlank(message = "O campo bairro é obrigatório")
    private String bairro;

    @NotBlank(message = "O campo estado é obrigatório")
    private String estado;

    @NotBlank(message = "O campo CEP é obrigatório")
    private String CEP;

    @NotBlank(message = "O campo CNPJ é obrigatório")
    private String CNPJ;

    @NotBlank(message = "O campo Histórico de Fornecimento é obrigatório")
    private String historicoFornecimento;

    @NotBlank(message = "O campo ramo de atuação é obrigatório")
    private String ramoAtuacao;
   
}
