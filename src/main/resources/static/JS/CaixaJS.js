$(document).ready(function () {

    $.ajax({
        url: "/cliente",
        type: "GET",
        dataType: "json",

        success: function (lista) {
            const $select = $("#cliente");

            $.each(lista, function (index, c) {
                $select.append(
                    `<option value="${c.ID}">${c.nome}</option>`
                );
            });
        },

        error: function () {
            alert("Erro ao carregar clientes");
        }
    });

    $.ajax({
        url: "/produto",
        type: "GET",
        dataType: "json",

        success: function (lista) {
            const $select = $("#produto");

            $.each(lista, function (index, p) {
                $select.append(
                    `<option value="${p.ID}">${p.nome}</option>`
                );
            });
        },

        error: function () {
            alert("Erro ao carregar produtos");
        }
    });

    const form = $("#form");

    form.submit(function (event) {
        event.preventDefault();

        const caixa = {
            cliente: {
                ID: parseInt($("#cliente").val())
            },
            produto: {
                ID: parseInt($("#produto").val())
            },
            formaPagamento: $("#formaPagamento").val(),
            quantidadeVendida: parseInt($("#quantidadeVendida").val())
        };

        $.ajax({
            url: "/caixa",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(caixa),

            success: function () {
                alert("Venda registrada com sucesso");
                form[0].reset();
            },

            error: function () {
                alert("Erro ao registrar venda! Valide os dados.");
            }
        });
    });
});