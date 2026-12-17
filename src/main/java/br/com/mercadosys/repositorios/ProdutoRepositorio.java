package br.com.mercadosys.repositorios;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepositorio {

    public int cadastrar(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos ("
                + "categoria_id, nome, codigo_barras, descricao, "
                + "preco_custo_centavos, preco_venda_centavos, "
                + "quantidade_estoque_milesimos, estoque_minimo_milesimos"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(
                     sql,
                     PreparedStatement.RETURN_GENERATED_KEYS
             )) {

            comando.setInt(1, produto.getCategoriaId());
            comando.setString(2, produto.getNome());
            comando.setString(3, produto.getCodigoBarras());
            comando.setString(4, produto.getDescricao());
            comando.setLong(5, produto.getPrecoCustoCentavos());
            comando.setLong(6, produto.getPrecoVendaCentavos());
            comando.setLong(7, produto.getQuantidadeEstoqueMilesimos());
            comando.setLong(8, produto.getEstoqueMinimoMilesimos());
            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID do produto.");
    }

    public List<Produto> listarTodos() throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos ORDER BY nome";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                produtos.add(criarProduto(resultado));
            }
        }

        return produtos;
    }

    public Produto buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM produtos WHERE id = ?";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return criarProduto(resultado);
                }
            }
        }

        return null;
    }

    public Produto buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM produtos WHERE nome = ? COLLATE NOCASE";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, nome);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return criarProduto(resultado);
                }
            }
        }

        return null;
    }

private Produto criarProduto(ResultSet resultado) throws SQLException {
    Produto produto = new Produto();

    produto.setId(resultado.getInt("id"));
    produto.setCategoriaId(resultado.getInt("categoria_id"));
    produto.setNome(resultado.getString("nome"));
    produto.setCodigoBarras(resultado.getString("codigo_barras"));
    produto.setDescricao(resultado.getString("descricao"));
    produto.setPrecoCustoCentavos(resultado.getLong("preco_custo_centavos"));
    produto.setPrecoVendaCentavos(resultado.getLong("preco_venda_centavos"));
    produto.setQuantidadeEstoqueMilesimos(resultado.getLong("quantidade_estoque_milesimos"));
    produto.setEstoqueMinimoMilesimos(resultado.getLong("estoque_minimo_milesimos"));
    produto.setAtivo(resultado.getInt("ativo") == 1);

    return produto;
}
}