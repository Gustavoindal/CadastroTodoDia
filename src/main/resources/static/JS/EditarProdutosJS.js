$(document).ready(function () {

    const id = $("#form").data("produto-id");

    $.ajax({
        url: "/produto/" + id,
        type: "GET",
        dataType: "json",

        success: function (p) {

            $("#nome").val(p.nome);
            $("#tipo").val(p.tipo);
            $("#estoque").val(p.estoque);
            $("#precoCusto").val(p.precoCusto);
            $("#valorUnitario").val(p.valorUnitario);
            $("#margemLucro").val(p.margemLucro);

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

                    if (p.fornecedor) {
                        $select.val(p.fornecedor.ID);
                    }
                },

                error: function () {
                    alert("Erro ao carregar fornecedores");
                }
            });
        },

        error: function () {
            alert("Erro ao procurar produto");
        }
    });

    const formulario = $("#form");

    formulario.submit(function (event) {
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
            url: "/produto/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(produto),

            success: function () {
                alert("Produto atualizado com sucesso");
            },

            error: function () {
                alert("Erro ao atualizar produto! Valide os dados.");
            }
        });
    });
});