$(document).ready(function () {

    const id = $("#form").data("cliente-id");

    $.ajax({
        url: "/cliente/" + id,
        type: "GET",
        dataType: 'json',

        success: function (c) {
            $("#nome").val(c.nome);
            $("#endereco").val(c.endereco);
            $("#telefone").val(c.telefone);
            $("$email").val(c.email);
            $("#cpf").val(c.CPF);
        },
        error: function () {
            alert("Erro ao procurar cliente");
        }

    });
        const formulario = $("#form");
        formulario.submit(function (event) {

        event.preventDefault();

        const cliente = {
            nome: $("#nome").val(),
            endereco: $("#endereco").val(),
            telefone: $("#telefone").val(),
            email: $("#email").val(),
            CPF: $("#cpf").val()
        };

        $.ajax({
            url: "/cliente/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(cliente),

            success: function (resposta) {
                alert("Cliente atualizado!");
            },

            error: function (erro) {
                alert("Erro ao atualizar Cliente! Valide os dados.");
            }
        });
    })

})
