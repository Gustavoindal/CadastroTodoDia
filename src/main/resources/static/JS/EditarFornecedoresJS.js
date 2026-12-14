$(document).ready(function () {
    const id = $("#form").data("fornecedor-id");

    $.ajax({
        url: "/fornecedor/" + id,
        type: "GET",
        dataType: 'json',

        success: function (f) {

                $("#nome").val(f.nome),
                $("#email").val(f.email);
                $("#telefone").val(f.telefone);
                $("#endereco").val(f.endereco);
                $("#rua").val(f.rua);
                $("#bairro").val(f.bairro);
                $("#estado").val(f.estado);
                $("#cep").val(f.CEP);
                $("#cnpj").val(f.CNPJ);
                $("#historicoFornecimento").val(f.historicoFornecimento);
                $("#ramoAtuacao").val(f.ramoAtuacao);
        },
        error: function () {
            alert("Erro ao procurar funcionário");
        }
    });

    const formulario = $("#form");
    formulario.submit(function (event) {

        event.preventDefault();

            const fornecedor = {
                nome: $("#nome").val(),
                email: $("#email").val(),
                telefone: $("#telefone").val(),
                endereco: $("#endereco").val(),
                rua: $("#rua").val(),
                bairro: $("#bairro").val(),
                estado: $("#estado").val(),
                CEP: $("#cep").val(),
                CNPJ: $("#cnpj").val(),
                historicoFornecimento: $("#historicoFornecimento").val(),
                ramoAtuacao: $("#ramoAtuacao").val()
        }

        $.ajax ({
            url: "/fornecedor/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(fornecedor),

            success: function() {
                alert("Fornecedor atualizado com sucesso")
            },
            error: function () {
                alert("Erro ao atualizar fornecedor! Valide os dados.");
            }
        })
    })


})