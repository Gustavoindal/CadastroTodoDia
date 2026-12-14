$(document).ready(function () {
    function addTabela() {
        $.ajax({
            url: "/fornecedor",
            type: "GET",
            dataType: "json",
            success: function (lista) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                $.each(lista, function (index, f) {

                    const linha = `
                        <tr id="fornecedor-${f.ID}">
                            <td>${f.ID}</td>
                            <td>${f.nome}</td>
                            <td>${f.email}</td>
                            <td>${f.telefone}</td>
                            <td>${f.endereco}</td>
                            <td>${f.rua}</td>
                            <td>${f.bairro}</td>
                            <td>${f.estado}</td>
                            <td>${f.CEP}</td>
                            <td>${f.CNPJ}</td>
                            <td>${f.historicoFornecimento}</td>
                            <td>${f.ramoAtuacao}</td>
                            <td>
                                <a href="/web/fornecedor/editar/${f.ID}">Editar</a>
                                <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${f.ID}">Excluir</button>
                            </td>
                        </tr>
                    `;
                    $tbody.append(linha);
                });
            },
            error: function () {
                console.error("Erro ao carregar fornecedores");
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
            url: "/fornecedor/" + id,
            type: "GET",
            dataType: "json",
            success: function (f) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                const linha = `
                    <tr id="fornecedor-${f.ID}">
                        <td>${f.ID}</td>
                        <td>${f.nome}</td>
                        <td>${f.email}</td>
                        <td>${f.telefone}</td>
                        <td>${f.endereco}</td>
                        <td>${f.rua}</td>
                        <td>${f.bairro}</td>
                        <td>${f.estado}</td>
                        <td>${f.CEP}</td>
                        <td>${f.CNPJ}</td>
                        <td>${f.historicoFornecimento}</td>
                        <td>${f.ramoAtuacao}</td>
                        <td>
                            <a href="/web/fornecedor/editar/${f.ID}">Editar</a>
                            <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${f.ID}">Excluir</button>
                        </td>
                    </tr>
                `;
                $tbody.append(linha);
            },
            error: function () {
                alert("Fornecedor não encontrado.");
            }
        });
    });

    $(document).on("click", ".btnExcluir", function () {
        const id = $(this).data("id");

        if (confirm("Deseja realmente excluir este fornecedor?")) {
            $.ajax({
                url: "/fornecedor/" + id,
                type: "DELETE",
                success: function () {
                    alert("Fornecedor excluído");
                    $("#fornecedor-" + id).remove();
                    addTabela();
                },
                error: function () {
                    alert("Erro ao excluir fornecedor, pois existe um produto associado a ele.");
                }
            });
        }
    });

    addTabela();
});