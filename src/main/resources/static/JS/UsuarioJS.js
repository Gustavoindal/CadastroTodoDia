$(document).ready(function () {

    const form = $("#form");

    form.submit(function (event) {
        event.preventDefault();

        const usuario = {
            login: $("#login").val(),
            senha: $("#senha").val(),
            perfil: $("#perfil").val()
        };

        $.ajax({
            url: "/usuario",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(usuario),

            success: function () {
                alert("Usuário cadastrado com sucesso");
            },

            error: function () {
                alert("Erro ao cadastrar usuário! Valide os dados!");
            }
        });
    });
});