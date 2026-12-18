package br.com.mercadosys.repositorios;

import br.com.mercadosys.modelos.MovimentacaoEstoque;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MovimentacaoEstoqueRepositorio extends Repositorio<MovimentacaoEstoque> {

    public int cadastrar(Connection conexao, MovimentacaoEstoque m) throws SQLException {
        return inserir(conexao, "INSERT INTO movimentacoes_estoque "
                        + "(produto_id, tipo, quantidade_milesimos, descricao) VALUES (?, ?, ?, ?)",
                m.getProdutoId(), m.getTipo(), m.getQuantidadeMilesimos(), m.getDescricao());
    }

    public List<MovimentacaoEstoque> listarTodas() throws SQLException {
        return consultar("SELECT * FROM movimentacoes_estoque ORDER BY id DESC");
    }

    public List<MovimentacaoEstoque> listarPorProduto(int produtoId) throws SQLException {
        return consultar("SELECT * FROM movimentacoes_estoque WHERE produto_id = ? ORDER BY id DESC", produtoId);
    }

    @Override
    protected MovimentacaoEstoque criar(ResultSet resultado) throws SQLException {
        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                resultado.getInt("produto_id"),
                resultado.getString("tipo"),
                resultado.getLong("quantidade_milesimos"),
                resultado.getString("descricao")
        );

        movimentacao.setId(resultado.getInt("id"));
        movimentacao.setDataCriacao(resultado.getString("data_criacao"));
        return movimentacao;
    }
}
