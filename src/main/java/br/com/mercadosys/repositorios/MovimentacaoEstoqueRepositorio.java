package br.com.mercadosys.repositorios;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.MovimentacaoEstoque;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoEstoqueRepositorio {

    public int cadastrar(Connection conexao, MovimentacaoEstoque movimentacao) throws SQLException {
        String sql = "INSERT INTO movimentacoes_estoque ("
                + "produto_id, tipo, quantidade_milesimos, descricao"
                + ") VALUES (?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
        )) {

            comando.setInt(1, movimentacao.getProdutoId());
            comando.setString(2, movimentacao.getTipo());
            comando.setLong(3, movimentacao.getQuantidadeMilesimos());
            comando.setString(4, movimentacao.getDescricao());
            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID da movimentação.");
    }

    public List<MovimentacaoEstoque> listarTodas() throws SQLException {
        List<MovimentacaoEstoque> movimentacoes = new ArrayList<>();
        String sql = "SELECT id, produto_id, tipo, quantidade_milesimos, "
                + "descricao, data_criacao "
                + "FROM movimentacoes_estoque "
                + "ORDER BY id DESC";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                movimentacoes.add(criarMovimentacao(resultado));
            }
        }

        return movimentacoes;
    }

    public List<MovimentacaoEstoque> listarPorProduto(int produtoId) throws SQLException {
        List<MovimentacaoEstoque> movimentacoes = new ArrayList<>();
        String sql = "SELECT id, produto_id, tipo, quantidade_milesimos, "
                + "descricao, data_criacao "
                + "FROM movimentacoes_estoque "
                + "WHERE produto_id = ? "
                + "ORDER BY id DESC";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, produtoId);

            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    movimentacoes.add(criarMovimentacao(resultado));
                }
            }
        }

        return movimentacoes;
    }

    private MovimentacaoEstoque criarMovimentacao(ResultSet resultado) throws SQLException {
        int id = resultado.getInt("id");
        int produtoId = resultado.getInt("produto_id");
        String tipo = resultado.getString("tipo");
        long quantidadeMilesimos = resultado.getLong("quantidade_milesimos");
        String descricao = resultado.getString("descricao");
        String dataCriacao = resultado.getString("data_criacao");

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
        movimentacao.setId(id);
        movimentacao.setProdutoId(produtoId);
        movimentacao.setTipo(tipo);
        movimentacao.setQuantidadeMilesimos(quantidadeMilesimos);
        movimentacao.setDescricao(descricao);
        movimentacao.setDataCriacao(dataCriacao);

        return movimentacao;
    }
}