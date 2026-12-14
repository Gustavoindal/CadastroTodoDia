$(document).ready(function () {

    $.ajax({
        url: "/fornecedor",
        type: "GET",
        dataType: "json",

        success: function (lista) {
            const $select = $("#fornecedor");

            $.each(lista, function (index, f) {
                $select.append(
                    `<option value="${f.ID}">${f.nome}</option>`
                );
            });
        },
        error: function () {
            alert("Erro ao carregar fornecedores");
        }
    });

    const form = $("#form");

    form.submit(function (event) {
        event.preventDefault();

        const produto = {
            nome: $("#nome").val(),
            tipo: $("#tipo").val(),
            estoque: parseInt($("#estoque").val()),
            precoCusto: parseFloat($("#precoCusto").val()),
            valorUnitario: parseFloat($("#valorUnitario").val()),
            margemLucro: parseFloat($("#margemLucro").val()),
            fornecedor: {
                ID: parseInt($("#fornecedor").val())
            }
        };

        $.ajax({
            url: "/produto",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(produto),

            success: function () {
                alert("Produto cadastrado com sucesso");
            },
            error: function () {
                alert("Erro ao cadastrar produto! Valide os dados.");
            }
        });
    });
});