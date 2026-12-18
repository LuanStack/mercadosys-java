package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.MovimentacaoEstoque;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.servicos.EstoqueServico;
import br.com.mercadosys.servicos.ProdutoServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class EstoqueVisao extends MenuVisao {

    private EstoqueServico servico = new EstoqueServico();
    private ProdutoServico produtoServico = new ProdutoServico();

    public EstoqueVisao(Scanner entrada) {
        super(entrada);
    }

    @Override
    protected String titulo() { return "CONTROLE DE ESTOQUE"; }

    @Override
    protected String[] opcoes() {
        return new String[] {"Registrar entrada", "Registrar saída", "Ajustar estoque", "Consultar movimentações"};
    }

    @Override
    protected void executar(int opcao) throws SQLException {
        switch (opcao) {
            case 1 -> registrar("ENTRADA", "REGISTRAR ENTRADA", "Entrada registrada com sucesso!");
            case 2 -> registrar("SAIDA", "REGISTRAR SAÍDA", "Saída registrada com sucesso!");
            case 3 -> registrar("AJUSTE", "AJUSTAR ESTOQUE", "Estoque ajustado com sucesso!");
            case 4 -> consultarMovimentacoes();
        }
    }

    // Entrada, saída e ajuste têm o mesmo passo a passo; só mudam o tipo e os textos.
    private void registrar(String tipo, String titulo, String mensagemSucesso) throws SQLException {
        System.out.println("\n--- " + titulo + " ---");

        Produto produto = selecionarProduto();
        if (produto == null) {
            return;
        }

        long quantidade = lerQuantidade("Quantidade (ex.: 10 ou 1,500): ");
        String descricao = lerTexto("Descrição da movimentação: ");

        servico.registrarMovimentacao(produto.getId(), tipo, quantidade, descricao);
        System.out.println("\n" + mensagemSucesso);
    }

    private Produto selecionarProduto() throws SQLException {
        List<Produto> produtos = produtoServico.listarProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return null;
        }

        System.out.println("\nProdutos disponíveis:");
        for (Produto produto : produtos) {
            System.out.println(produto.getId() + " - " + produto.getNome()
                    + " | Estoque: " + quantidade(produto.getQuantidadeEstoqueMilesimos()));
        }

        Produto produto = produtoServico.pesquisarProduto(lerInteiro("\nCódigo do produto: "));
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        return produto;
    }

    private void consultarMovimentacoes() throws SQLException {
        System.out.println("\n--- HISTÓRICO DE MOVIMENTAÇÕES ---");
        System.out.println("1 - Todas as movimentações");
        System.out.println("2 - Movimentações por produto");

        int opcao = lerInteiro("\nEscolha uma opção: ");
        List<MovimentacaoEstoque> movimentacoes;

        if (opcao == 1) {
            movimentacoes = servico.listarMovimentacoes();
        } else if (opcao == 2) {
            movimentacoes = servico.listarPorProduto(lerInteiro("Código do produto: "));
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        if (movimentacoes.isEmpty()) {
            System.out.println("\nNenhuma movimentação encontrada.");
        }

        for (MovimentacaoEstoque movimentacao : movimentacoes) {
            exibirMovimentacao(movimentacao);
        }
    }

    private void exibirMovimentacao(MovimentacaoEstoque movimentacao) {
        System.out.println("\n" + LINHA);
        System.out.println("Código: " + movimentacao.getId());
        System.out.println("Produto: " + movimentacao.getProdutoId());
        System.out.println("Tipo: " + movimentacao.getTipo());
        System.out.println("Quantidade: " + quantidade(movimentacao.getQuantidadeMilesimos()));
        System.out.println("Descrição: " + Objects.requireNonNullElse(movimentacao.getDescricao(), "Sem descrição"));
        System.out.println("Data: " + movimentacao.getDataCriacao());
        System.out.println(LINHA);
    }
}
