$(document).ready(function() {

    const form = $("#form");
    form.submit(function(event) {
        event.preventDefault();

        const fornecedor = {
            nome: $("#nome").val(),
            email: $("#email").val(),
            telefone: $("#telefone").val(),
            endereco: $("#endereco").val(),
            rua: $("#rua").val(),
            bairro: $("#bairro").val(),
            estado: $("#estado").val(),
            CEP: $("#cep").val(),
            CNPJ: $("#cnpj").val(),
            historicoFornecimento: $("#historicoFornecimento").val(),
            ramoAtuacao: $("#ramoAtuacao").val()
        }

        $.ajax ({
            url: "/fornecedor",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(fornecedor),

            success: function() {
                alert("Fornecedor cadastrado com sucesso")
            },
            error: function() {
                alert("Erro ao cadastrar fornecedor! Valide os dados.")
            }
        });
    })
})