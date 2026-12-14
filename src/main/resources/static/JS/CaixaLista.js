$(document).ready(function () {

    function addTabela() {
        $.ajax({
            url: "/caixa",
            type: "GET",
            dataType: "json",

            success: function (lista) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                $.each(lista, function (index, c) {

                    const linha = `
                        <tr id="caixa-${c.ID}">
                            <td>${c.ID}</td>
                            <td>${c.cliente ? c.cliente.nome : ""}</td>
                            <td>${c.produto ? c.produto.nome : ""}</td>
                            <td>${c.formaPagamento}</td>
                            <td>${c.quantidadeVendida}</td>
                            <td>
                                <a href="/web/caixa/editar/${c.ID}">Editar</a>
                                <button type="button" class="btn btn-danger btn-sm btnExcluir"
                                        data-id="${c.ID}">
                                    Excluir
                                </button>
                            </td>
                        </tr>
                    `;

                    $tbody.append(linha);
                });
            },

            error: function () {
                console.error("Erro ao carregar vendas");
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
            url: "/caixa/" + id,
            type: "GET",
            dataType: "json",

            success: function (c) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                const linha = `
                    <tr id="caixa-${c.ID}">
                        <td>${c.ID}</td>
                        <td>${c.cliente ? c.cliente.nome : ""}</td>
                        <td>${c.produto ? c.produto.nome : ""}</td>
                        <td>${c.formaPagamento}</td>
                        <td>${c.quantidadeVendida}</td>
                        <td>
                            <a href="/web/caixa/editar/${c.ID}">Editar</a>
                            <button type="button" class="btn btn-danger btn-sm btnExcluir"
                                    data-id="${c.ID}">
                                Excluir
                            </button>
                        </td>
                    </tr>
                `;

                $tbody.append(linha);
            },

            error: function () {
                alert("Venda não encontrada.");
            }
        });
    });

    $(document).on("click", ".btnExcluir", function () {
        const id = $(this).data("id");

        if (confirm("Deseja realmente excluir esta venda?")) {

            $.ajax({
                url: "/caixa/" + id,
                type: "DELETE",

                success: function () {
                    alert("Venda excluída");
                    $("#caixa-" + id).remove();
                    addTabela();
                },

                error: function () {
                    alert("Erro ao excluir venda");
                }
            });
        }
    });

    addTabela();
});