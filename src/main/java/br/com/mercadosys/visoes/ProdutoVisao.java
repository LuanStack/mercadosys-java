package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.CategoriaRepositorio;
import br.com.mercadosys.servicos.ProdutoServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ProdutoVisao {

    private Scanner entrada;
    private ProdutoServico servico;
    private CategoriaRepositorio categoriaRepositorio;

    public ProdutoVisao(Scanner entrada) {
        this.entrada = entrada;
        this.servico = new ProdutoServico();
        this.categoriaRepositorio = new CategoriaRepositorio();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=============================================");
            System.out.println("            GERENCIAMENTO DE PRODUTOS");
            System.out.println("=============================================");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Pesquisar produto");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarProduto();
                        break;
                    case 2:
                        listarProdutos();
                        break;
                    case 3:
                        pesquisarProduto();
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

    private void cadastrarProduto() throws SQLException {
        System.out.println("\n--- CADASTRAR PRODUTO ---");

        List<Categoria> categorias = categoriaRepositorio.listarTodas();

        if (categorias.isEmpty()) {
            System.out.println("Cadastre uma categoria antes de cadastrar produtos.");
            return;
        }

        System.out.println("\nCategorias disponíveis:");
        for (Categoria categoria : categorias) {
            System.out.println(categoria.getId() + " - " + categoria.getNome());
        }

        try {
            System.out.print("\nCódigo da categoria: ");
            int categoriaId = Integer.parseInt(entrada.nextLine());

            System.out.print("Nome do produto: ");
            String nome = entrada.nextLine();

            System.out.print("Código de barras (opcional): ");
            String codigoBarras = entrada.nextLine();

            System.out.print("Descrição (opcional): ");
            String descricao = entrada.nextLine();

            System.out.print("Preço de custo (ex.: 5,50): ");
            long precoCusto = converterValorMonetario(entrada.nextLine());

            System.out.print("Preço de venda (ex.: 8,90): ");
            long precoVenda = converterValorMonetario(entrada.nextLine());

            System.out.print("Quantidade inicial (ex.: 10 ou 1,500): ");
            long quantidade = converterQuantidade(entrada.nextLine());

            System.out.print("Estoque mínimo (ex.: 5 ou 0,500): ");
            long estoqueMinimo = converterQuantidade(entrada.nextLine());

            int id = servico.cadastrarProduto(
                    categoriaId,
                    nome,
                    codigoBarras,
                    descricao,
                    precoCusto,
                    precoVenda,
                    quantidade,
                    estoqueMinimo
            );

            System.out.println("\nProduto cadastrado com sucesso!");
            System.out.println("Código: " + id);

        } catch (NumberFormatException erro) {
            System.out.println("\nDigite um número válido.");
        } catch (IllegalArgumentException erro) {
            System.out.println("\n" + erro.getMessage());
        }
    }

    private void listarProdutos() throws SQLException {
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        List<Produto> produtos = servico.listarProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            exibirDadosProduto(produto);
        }
    }

    private void pesquisarProduto() throws SQLException {
        System.out.println("\n--- PESQUISAR PRODUTO ---");
        System.out.println("1 - Pesquisar por código");
        System.out.println("2 - Pesquisar por nome");
        System.out.print("\nEscolha uma opção: ");

        try {
            int opcao = Integer.parseInt(entrada.nextLine());
            Produto produto = null;

            if (opcao == 1) {
                System.out.print("Código do produto: ");
                int id = Integer.parseInt(entrada.nextLine());
                produto = servico.pesquisarProduto(id);
            } else if (opcao == 2) {
                System.out.print("Nome do produto: ");
                String nome = entrada.nextLine();
                produto = servico.pesquisarProdutoPorNome(nome);
            } else {
                System.out.println("Opção inválida.");
                return;
            }

            if (produto == null) {
                System.out.println("\nProduto não encontrado.");
                return;
            }

            System.out.println("\nProduto encontrado!");
            exibirDadosProduto(produto);

        } catch (NumberFormatException erro) {
            System.out.println("\nDigite um número válido.");
        } catch (IllegalArgumentException erro) {
            System.out.println("\n" + erro.getMessage());
        }
    }

    private void exibirDadosProduto(Produto produto) {
        System.out.println("\n---------------------------------------------");
        System.out.println("Código: " + produto.getId());
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Categoria: " + produto.getCategoriaId());

        if (produto.getCodigoBarras() == null) {
            System.out.println("Código de barras: Não informado");
        } else {
            System.out.println("Código de barras: " + produto.getCodigoBarras());
        }

        if (produto.getDescricao() == null) {
            System.out.println("Descrição: Sem descrição");
        } else {
            System.out.println("Descrição: " + produto.getDescricao());
        }

        System.out.println("Preço de custo: " + formatarValorMonetario(produto.getPrecoCustoCentavos()));
        System.out.println("Preço de venda: " + formatarValorMonetario(produto.getPrecoVendaCentavos()));
        System.out.println("Quantidade em estoque: " + formatarQuantidade(produto.getQuantidadeEstoqueMilesimos()));
        System.out.println("Estoque mínimo: " + formatarQuantidade(produto.getEstoqueMinimoMilesimos()));

        if (produto.isAtivo()) {
            System.out.println("Situação: Ativo");
        } else {
            System.out.println("Situação: Inativo");
        }

        System.out.println("---------------------------------------------");
    }

    private long converterValorMonetario(String valor) {
        String normalizado = valor.trim().replace(",", ".");

        try {
            double numero = Double.parseDouble(normalizado);
            if (numero < 0) {
                throw new IllegalArgumentException("Informe um valor monetário válido.");
            }
            return Math.round(numero * 100);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Informe um valor monetário válido.");
        }
    }

    private long converterQuantidade(String quantidade) {
        String normalizado = quantidade.trim().replace(",", ".");

        try {
            double numero = Double.parseDouble(normalizado);
            if (numero < 0) {
                throw new IllegalArgumentException("Informe uma quantidade válida.");
            }
            return Math.round(numero * 1000);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Informe uma quantidade válida.");
        }
    }

    private String formatarValorMonetario(long centavos) {
        return String.format(Locale.US, "R$ %.2f", centavos / 100.0).replace(".", ",");
    }

    private String formatarQuantidade(long milesimos) {
        return String.format(Locale.US, "%.3f", milesimos / 1000.0).replace(".", ",");
    }
}