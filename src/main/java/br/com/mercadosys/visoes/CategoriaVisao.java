package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.servicos.CategoriaServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class CategoriaVisao extends MenuVisao {

    private CategoriaServico servico = new CategoriaServico();

    public CategoriaVisao(Scanner entrada) {
        super(entrada);
    }

    @Override
    protected String titulo() { return "GERENCIAMENTO DE CATEGORIAS"; }

    @Override
    protected String[] opcoes() {
        return new String[] {"Cadastrar categoria", "Listar categorias", "Pesquisar categoria"};
    }

    @Override
    protected void executar(int opcao) throws SQLException {
        switch (opcao) {
            case 1 -> cadastrarCategoria();
            case 2 -> listarCategorias();
            case 3 -> pesquisarCategoria();
        }
    }

    private void cadastrarCategoria() throws SQLException {
        System.out.println("\n--- CADASTRAR CATEGORIA ---");
        String nome = lerTexto("Nome da categoria: ");
        String descricao = lerTexto("Descrição: ");

        int id = servico.cadastrarCategoria(nome, descricao);
        System.out.println("\nCategoria cadastrada com sucesso!\nCódigo: " + id);
    }

    private void listarCategorias() throws SQLException {
        System.out.println("\n--- LISTA DE CATEGORIAS ---");
        List<Categoria> categorias = servico.listarCategorias();

        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
        }

        for (Categoria categoria : categorias) {
            exibirCategoria(categoria);
        }
    }

    private void pesquisarCategoria() throws SQLException {
        System.out.println("\n--- PESQUISAR CATEGORIA ---");
        Categoria categoria = servico.pesquisarCategoria(lerTexto("Digite o nome da categoria: "));

        if (categoria == null) {
            System.out.println("\nCategoria não encontrada.");
            return;
        }

        System.out.println("\nCategoria encontrada!");
        exibirCategoria(categoria);
    }

    private void exibirCategoria(Categoria categoria) {
        System.out.println("\nCódigo: " + categoria.getId());
        System.out.println("Nome: " + categoria.getNome());
        System.out.println("Descrição: " + Objects.requireNonNullElse(categoria.getDescricao(), "Sem descrição"));
    }
}
