$(document).ready(function () {

    function addTabela() {
        $.ajax({
            url: "/produto",
            type: "GET",
            dataType: "json",

            success: function (lista) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                $.each(lista, function (index, p) {

                    const linha = `
                        <tr id="produto-${p.ID}">
                            <td>${p.ID}</td>
                            <td>${p.nome}</td>
                            <td>${p.tipo}</td>
                            <td>${p.estoque}</td>
                            <td>${p.precoCusto}</td>
                            <td>${p.valorUnitario}</td>
                            <td>${p.margemLucro}%</td>
                            <td>${p.fornecedor ? p.fornecedor.nome : ""}</td>
                            <td>
                                <a href="/web/produto/editar/${p.ID}">Editar</a>
                                <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${p.ID}">
                                    Excluir
                                </button>
                            </td>
                        </tr>
                    `;

                    $tbody.append(linha);
                });
            },

            error: function () {
                console.error("Erro ao carregar produtos");
            }
        });
    }

    $("#limpar").on("click", function () {
        $("#ID").val("");
        addTabela();
    });

    $("#form").on("submit", function (event) {
        event.preventDefault();

        const id = $("#ID").val();

        $.ajax({
            url: "/produto/" + id,
            type: "GET",
            dataType: "json",

            success: function (p) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                const linha = `
                    <tr id="produto-${p.ID}">
                        <td>${p.ID}</td>
                        <td>${p.nome}</td>
                        <td>${p.tipo}</td>
                        <td>${p.estoque}</td>
                        <td>${p.precoCusto}</td>
                        <td>${p.valorUnitario}</td>
                        <td>${p.margemLucro}%</td>
                        <td>${p.fornecedor ? p.fornecedor.nome : ""}</td>
                        <td>
                            <a href="/web/produto/editar/${p.ID}">Editar</a>
                            <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${p.ID}">
                                Excluir
                            </button>
                        </td>
                    </tr>
                `;

                $tbody.append(linha);
            },

            error: function () {
                alert("Produto não encontrado.");
            }
        });
    });

    $(document).on("click", ".btnExcluir", function () {
        const id = $(this).data("id");

        if (confirm("Deseja realmente excluir este produto?")) {

            $.ajax({
                url: "/produto/" + id,
                type: "DELETE",

                success: function () {
                    alert("Produto excluído");
                    $("#produto-" + id).remove();
                    addTabela();
                },

                error: function () {
                    alert("Não foi possível excluir este produto, pois existem vendas associadas a ele.");
                }
            });
        }
    });

    addTabela();
});