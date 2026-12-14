$(document).ready(function() {
    addTabela();
    function addTabela() {
    $.ajax({
        url: "/cliente",
        type: "GET",
        dataType: "json",
        success: function(lista) {
            const $tbody = $("#tabelaCorpo");
            $tbody.empty();

            $.each(lista, function(index, c) {
                const linha = `
                    <tr>
                        <td>${c.ID}</td>
                        <td>${c.nome}</td>
                        <td>${c.endereco}</td>
                        <td>${c.telefone}</td>
                        <td>${c.email}</td>
                        <td>${c.CPF}</td>
                        <td>
                            <a href="/web/cliente/editar/${c.ID}">Editar</a>
                            <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${c.ID}">Excluir</button>
                        </td>
                    </tr>
                `;
                $tbody.append(linha);
            });
        }
    });
}
    const botao = $("#limpar");
    const form = $("#form").submit(function(event) {
        event.preventDefault();
        const ID = $("#ID").val();

        $.ajax ({
            url: "/cliente/" + ID,
            type: "GET",
            dataType: 'json',

            success: function(c) {
                const $tbody = $("#tabelaCorpo");
                $tbody.empty();

                const linha = `
                    <tr id = "cliente-${c.ID}">
                        <td>${c.ID}</td>
                        <td>${c.nome}</td>
                        <td>${c.endereco}</td>
                        <td>${c.telefone}</td>
                        <td>${c.email}</td>
                        <td>${c.CPF}</td>
                        <td>
                            <a href="/web/cliente/editar/${c.ID}">Editar</a>

                            <button type="button" class="btn btn-danger btn-sm btnExcluir" data-id="${c.ID}">Excluir</button>
                        </td>
                    </tr>
                `;
                $tbody.append(linha);
            }
        });
    })
  botao.on("click", function() {
    $("#ID").val("");
    addTabela(); 
  })

  $(document).on("click", ".btnExcluir", function () {
      const id = $(this).data("id");

      if (confirm("Deseja realmente excluir este cliente?")) {
        $.ajax ({
            url: "/cliente/" + id,
            type: "DELETE",

            success: function() {
                alert("Cliente excluído")
                 $("#cliente-" + id).remove();
                 addTabela();
            },
            error: function() {
                alert("Não foi possível excluir este cliente, pois existem vendas associadas a ele.")
            }
        });
      }
  })
  addTabela();
})