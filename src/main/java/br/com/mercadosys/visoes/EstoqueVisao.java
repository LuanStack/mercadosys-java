package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.MovimentacaoEstoque;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.ProdutoRepositorio;
import br.com.mercadosys.servicos.EstoqueServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class EstoqueVisao {

    private Scanner entrada;
    private EstoqueServico servico;
    private ProdutoRepositorio produtoRepositorio;

    public EstoqueVisao(Scanner entrada) {
        this.entrada = entrada;
        this.servico = new EstoqueServico();
        this.produtoRepositorio = new ProdutoRepositorio();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=============================================");
            System.out.println("             CONTROLE DE ESTOQUE");
            System.out.println("=============================================");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Ajustar estoque");
            System.out.println("4 - Consultar movimentações");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        registrarEntrada();
                        break;
                    case 2:
                        registrarSaida();
                        break;
                    case 3:
                        registrarAjuste();
                        break;
                    case 4:
                        consultarMovimentacoes();
                        break;
                    case 0:
                        System.out.println("Voltando ao menu principal...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }

            } catch (NumberFormatException erro) {
                System.out.println("Digite somente números.");
            } catch (SQLException erro) {
                System.out.println("Erro ao acessar o banco: " + erro.getMessage());
            } catch (IllegalArgumentException erro) {
                System.out.println("Erro: " + erro.getMessage());
            }
        }
    }

    private void registrarEntrada() throws SQLException {
        System.out.println("\n--- REGISTRAR ENTRADA ---");

        Produto produto = selecionarProduto();
        if (produto == null) {
            return;
        }

        long quantidade = lerQuantidade();

        System.out.print("Descrição da movimentação: ");
        String descricao = entrada.nextLine();

        servico.registrarEntrada(produto.getId(), quantidade, descricao);
        System.out.println("\nEntrada registrada com sucesso!");
    }

    private void registrarSaida() throws SQLException {
        System.out.println("\n--- REGISTRAR SAÍDA ---");

        Produto produto = selecionarProduto();
        if (produto == null) {
            return;
        }

        long quantidade = lerQuantidade();

        System.out.print("Descrição da movimentação: ");
        String descricao = entrada.nextLine();

        servico.registrarSaida(produto.getId(), quantidade, descricao);
        System.out.println("\nSaída registrada com sucesso!");
    }

    private void registrarAjuste() throws SQLException {
        System.out.println("\n--- AJUSTAR ESTOQUE ---");

        Produto produto = selecionarProduto();
        if (produto == null) {
            return;
        }

        long quantidade = lerQuantidade();

        System.out.print("Descrição do ajuste: ");
        String descricao = entrada.nextLine();

        servico.registrarAjuste(produto.getId(), quantidade, descricao);
        System.out.println("\nEstoque ajustado com sucesso!");
    }

    private Produto selecionarProduto() throws SQLException {
        List<Produto> produtos = produtoRepositorio.listarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return null;
        }

        System.out.println("\nProdutos disponíveis:");
        for (Produto produto : produtos) {
            System.out.println(
                    produto.getId() + " - "
                    + produto.getNome() + " | Estoque: "
                    + formatarQuantidade(produto.getQuantidadeEstoqueMilesimos())
            );
        }

        System.out.print("\nCódigo do produto: ");
        int id = Integer.parseInt(entrada.nextLine());

        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }

        throw new IllegalArgumentException("Produto não encontrado.");
    }

    private long lerQuantidade() {
        System.out.print("Quantidade (ex.: 10 ou 1,500): ");
        String texto = entrada.nextLine().trim().replace(",", ".");

        try {
            double numero = Double.parseDouble(texto);
            long quantidade = Math.round(numero * 1000);

            if (quantidade <= 0) {
                throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
            }

            return quantidade;
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }
    }

    private void consultarMovimentacoes() throws SQLException {
        System.out.println("\n--- HISTÓRICO DE MOVIMENTAÇÕES ---");
        System.out.println("1 - Todas as movimentações");
        System.out.println("2 - Movimentações por produto");
        System.out.print("\nEscolha uma opção: ");

        int opcao = Integer.parseInt(entrada.nextLine());
        List<MovimentacaoEstoque> movimentacoes;

        if (opcao == 1) {
            movimentacoes = servico.listarMovimentacoes();
        } else if (opcao == 2) {
            System.out.print("Código do produto: ");
            int produtoId = Integer.parseInt(entrada.nextLine());
            movimentacoes = servico.listarPorProduto(produtoId);
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        if (movimentacoes.isEmpty()) {
            System.out.println("\nNenhuma movimentação encontrada.");
            return;
        }

        for (MovimentacaoEstoque movimentacao : movimentacoes) {
            exibirMovimentacao(movimentacao);
        }
    }

    private void exibirMovimentacao(MovimentacaoEstoque movimentacao) {
        System.out.println("\n---------------------------------------------");
        System.out.println("Código: " + movimentacao.getId());
        System.out.println("Produto: " + movimentacao.getProdutoId());
        System.out.println("Tipo: " + movimentacao.getTipo());
        System.out.println("Quantidade: " + formatarQuantidade(movimentacao.getQuantidadeMilesimos()));

        if (movimentacao.getDescricao() == null) {
            System.out.println("Descrição: Sem descrição");
        } else {
            System.out.println("Descrição: " + movimentacao.getDescricao());
        }

        System.out.println("Data: " + movimentacao.getDataCriacao());
        System.out.println("---------------------------------------------");
    }

    private String formatarQuantidade(long milesimos) {
        return String.format(Locale.US, "%.3f", milesimos / 1000.0).replace(".", ",");
    }
}