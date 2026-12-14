$(document).ready(function () {

    function addTabela() {
        $.ajax({
            url: "/usuario",
            type: "GET",
            dataType: "json",

            success: function (lista) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                $.each(lista, function (index, u) {

                    const linha = `
                        <tr id="usuario-${u.ID}">
                            <td>${u.ID}</td>
                            <td>${u.login}</td>
                            <td>********</td>
                            <td>${u.perfil}</td>
                            <td>
                                <a href="/web/usuario/editar/${u.ID}">Editar</a>
                                <button type="button" class="btn btn-danger btn-sm btnExcluir"
                                        data-id="${u.ID}">
                                    Excluir
                                </button>
                            </td>
                        </tr>
                    `;

                    $tbody.append(linha);
                });
            },

            error: function () {
                console.error("Erro ao carregar usuários");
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
            url: "/usuario/" + id,
            type: "GET",
            dataType: "json",

            success: function (u) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                const linha = `
                    <tr id="usuario-${u.ID}">
                        <td>${u.ID}</td>
                        <td>${u.login}</td>
                        <td>********</td>
                        <td>${u.perfil}</td>
                        <td>
                            <a href="/web/usuario/editar/${u.ID}">Editar</a>
                            <button type="button" class="btn btn-danger btn-sm btnExcluir"
                                    data-id="${u.ID}">
                                Excluir
                            </button>
                        </td>
                    </tr>
                `;

                $tbody.append(linha);
            },

            error: function () {
                alert("Usuário não encontrado.");
            }
        });
    });

    $(document).on("click", ".btnExcluir", function () {
        const id = $(this).data("id");

        if (confirm("Deseja realmente excluir este usuário?")) {

            $.ajax({
                url: "/usuario/" + id,
                type: "DELETE",

                success: function () {
                    alert("Usuário excluído");
                    $("#usuario-" + id).remove();
                    addTabela();
                },

                error: function () {
                    alert("Erro ao excluir usuário!");
                }
            });
        }
    });

    addTabela();
});