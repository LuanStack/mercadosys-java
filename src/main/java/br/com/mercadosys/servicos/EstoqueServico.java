package br.com.mercadosys.servicos;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.MovimentacaoEstoque;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.MovimentacaoEstoqueRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class EstoqueServico {

    private ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();
    private MovimentacaoEstoqueRepositorio movimentacaoRepositorio = new MovimentacaoEstoqueRepositorio();

    public void registrarEntrada(int produtoId, long quantidadeMilesimos, String descricao)
            throws SQLException {
        registrarMovimentacao(produtoId, "ENTRADA", quantidadeMilesimos, descricao);
    }

    public void registrarSaida(int produtoId, long quantidadeMilesimos, String descricao)
            throws SQLException {
        registrarMovimentacao(produtoId, "SAIDA", quantidadeMilesimos, descricao);
    }

    public void registrarAjuste(int produtoId, long quantidadeMilesimos, String descricao)
            throws SQLException {
        registrarMovimentacao(produtoId, "AJUSTE", quantidadeMilesimos, descricao);
    }

    private void registrarMovimentacao(
            int produtoId,
            String tipo,
            long quantidadeMilesimos,
            String descricao
    ) throws SQLException {

        if (produtoId <= 0) {
            throw new IllegalArgumentException("Código de produto inválido.");
        }

        if (quantidadeMilesimos <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        Produto produto = produtoRepositorio.buscarPorId(produtoId);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        long quantidadeAtual = produto.getQuantidadeEstoqueMilesimos();
        long novaQuantidade = 0;

        switch (tipo) {
            case "ENTRADA":
                novaQuantidade = quantidadeAtual + quantidadeMilesimos;
                break;

            case "SAIDA":
                if (quantidadeMilesimos > quantidadeAtual) {
                    throw new IllegalArgumentException("Estoque insuficiente para realizar a saída.");
                }
                novaQuantidade = quantidadeAtual - quantidadeMilesimos;
                break;

            case "AJUSTE":
                long diferenca = Math.abs(quantidadeMilesimos - quantidadeAtual);
                if (diferenca == 0) {
                    throw new IllegalArgumentException("O estoque já possui essa quantidade.");
                }
                novaQuantidade = quantidadeMilesimos;
                quantidadeMilesimos = diferenca;
                break;

            default:
                throw new IllegalArgumentException("Tipo de movimentação inválido.");
        }

        descricao = limparDescricao(descricao);

        String tipoRegistrado = tipo;
        if (tipo.equals("AJUSTE")) {
            if (novaQuantidade > quantidadeAtual) {
                tipoRegistrado = "ENTRADA";
            } else {
                tipoRegistrado = "SAIDA";
            }
        }

        String sql = "UPDATE produtos SET quantidade_estoque_milesimos = ? WHERE id = ?";

        try (Connection conexao = Conexao.obterConexao()) {
            try {
                conexao.setAutoCommit(false);

                try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                    comando.setLong(1, novaQuantidade);
                    comando.setInt(2, produtoId);
                    comando.executeUpdate();
                }

                MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                        produtoId,
                        tipoRegistrado,
                        quantidadeMilesimos,
                        descricao
                );
                movimentacaoRepositorio.cadastrar(conexao, movimentacao);

                conexao.commit();
            } catch (SQLException | RuntimeException erro) {
                conexao.rollback();
                throw erro;
            } finally {
                conexao.setAutoCommit(true);
            }
        }
    }

    public List<MovimentacaoEstoque> listarMovimentacoes() throws SQLException {
        return movimentacaoRepositorio.listarTodas();
    }

    public List<MovimentacaoEstoque> listarPorProduto(int produtoId) throws SQLException {
        if (produtoRepositorio.buscarPorId(produtoId) == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        return movimentacaoRepositorio.listarPorProduto(produtoId);
    }

    private String limparDescricao(String descricao) {
        if (descricao == null) {
            return null;
        }

        String limpa = descricao.trim();
        if (limpa.isEmpty()) {
            return null;
        }

        return limpa;
    }
}