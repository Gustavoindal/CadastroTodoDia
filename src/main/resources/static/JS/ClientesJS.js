$(document).ready(function() {

    $("#form").submit(function(event) {
        event.preventDefault();
        

        const cliente = {
            nome: $("#nome").val(),
            endereco: $("#endereco").val(),
            telefone: $("#telefone").val(),
            email: $("#email").val(),
            CPF: $("#cpf").val()
        };

        $.ajax ({
            url: "/cliente",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify(cliente),

            success: function(resposta) {
                alert("Cliente cadastrado");
            },
            error: function(resposta) {
                alert("Erro ao cadastrar cliente! Valide os dados.");
            }
        })
    })
});