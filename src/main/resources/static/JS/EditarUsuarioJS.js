$(document).ready(function () {

    const id = $("#form").data("usuario-id");

    $.ajax({
        url: "/usuario/" + id,
        type: "GET",
        dataType: "json",

        success: function (u) {
            $("#login").val(u.login);
            $("#perfil").val(u.perfil);
        },

        error: function () {
            alert("Erro ao procurar usuário");
        }
    });

    const formulario = $("#form");

    formulario.submit(function (event) {
        event.preventDefault();

        const usuario = {
            login: $("#login").val(),
            senha: $("#senha").val(),
            perfil: $("#perfil").val()
        };

        $.ajax({
            url: "/usuario/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(usuario),

            success: function () {
                alert("Usuário atualizado com sucesso");
            },

            error: function () {
                alert("Erro ao atualizar usuário! Valide os dados.");
            }
        });
    });
});