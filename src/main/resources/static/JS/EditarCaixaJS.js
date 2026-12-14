$(document).ready(function () {

    const id = $("#form").data("caixa-id");

    $.ajax({
        url: "/caixa/" + id,
        type: "GET",
        dataType: "json",

        success: function (c) {

            $("#formaPagamento").val(c.formaPagamento);
            $("#quantidadeVendida").val(c.quantidadeVendida);

            // Carrega os clientes
            $.ajax({
                url: "/cliente",
                type: "GET",
                dataType: "json",

                success: function (lista) {
                    const $select = $("#cliente");

                    $.each(lista, function (index, cliente) {
                        $select.append(
                            `<option value="${cliente.ID}">${cliente.nome}</option>`
                        );
                    });

                    if (c.cliente) {
                        $select.val(c.cliente.ID);
                    }
                },

                error: function () {
                    alert("Erro ao carregar clientes");
                }
            });

            // Carrega os produtos
            $.ajax({
                url: "/produto",
                type: "GET",
                dataType: "json",

                success: function (lista) {
                    const $select = $("#produto");

                    $.each(lista, function (index, produto) {
                        $select.append(
                            `<option value="${produto.ID}">${produto.nome}</option>`
                        );
                    });

                    if (c.produto) {
                        $select.val(c.produto.ID);
                    }
                },

                error: function () {
                    alert("Erro ao carregar produtos");
                }
            });
        },

        error: function () {
            alert("Erro ao procurar venda");
        }
    });

    const formulario = $("#form");

    formulario.submit(function (event) {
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
            url: "/caixa/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(caixa),

            success: function () {
                alert("Venda atualizada com sucesso");
            },

            error: function () {
                alert("Erro ao atualizar venda! Valide os dados.");
            }
        });
    });
});