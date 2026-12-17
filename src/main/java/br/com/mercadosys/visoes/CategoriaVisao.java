package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.servicos.CategoriaServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class CategoriaVisao {

    private Scanner entrada;
    private CategoriaServico servico;

    public CategoriaVisao(Scanner entrada) {
        this.entrada = entrada;
        this.servico = new CategoriaServico();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=============================================");
            System.out.println("           GERENCIAMENTO DE CATEGORIAS");
            System.out.println("=============================================");
            System.out.println("1 - Cadastrar categoria");
            System.out.println("2 - Listar categorias");
            System.out.println("3 - Pesquisar categoria");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarCategoria();
                        break;
                    case 2:
                        listarCategorias();
                        break;
                    case 3:
                        pesquisarCategoria();
                        break;
                    case 0:
                        System.out.println("Voltando ao menu principal...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }

            } catch (NumberFormatException erro) {
                System.out.println("Digite somente números.");
            } catch (SQLException erro) {
                System.out.println("Erro ao acessar o banco de dados: " + erro.getMessage());
            }
        }
    }

    private void cadastrarCategoria() throws SQLException {
        System.out.println("\n--- CADASTRAR CATEGORIA ---");
        System.out.print("Nome da categoria: ");
        String nome = entrada.nextLine();

        System.out.print("Descrição: ");
        String descricao = entrada.nextLine();

        try {
            int id = servico.cadastrarCategoria(nome, descricao);
            System.out.println("\nCategoria cadastrada com sucesso!");
            System.out.println("Código: " + id);
        } catch (IllegalArgumentException erro) {
            System.out.println("\n" + erro.getMessage());
        }
    }

    private void listarCategorias() throws SQLException {
        System.out.println("\n--- LISTA DE CATEGORIAS ---");
        List<Categoria> categorias = servico.listarCategorias();

        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }

        for (Categoria categoria : categorias) {
            exibirCategoria(categoria);
        }
    }

    private void pesquisarCategoria() throws SQLException {
        System.out.println("\n--- PESQUISAR CATEGORIA ---");
        System.out.print("Digite o nome da categoria: ");
        String nome = entrada.nextLine();

        try {
            Categoria categoria = servico.pesquisarCategoria(nome);

            if (categoria == null) {
                System.out.println("\nCategoria não encontrada.");
                return;
            }

            System.out.println("\nCategoria encontrada!");
            exibirCategoria(categoria);
        } catch (IllegalArgumentException erro) {
            System.out.println("\n" + erro.getMessage());
        }
    }

    private void exibirCategoria(Categoria categoria) {
        System.out.println("\nCódigo: " + categoria.getId());
        System.out.println("Nome: " + categoria.getNome());

        if (categoria.getDescricao() == null) {
            System.out.println("Descrição: Sem descrição");
        } else {
            System.out.println("Descrição: " + categoria.getDescricao());
        }
    }
}