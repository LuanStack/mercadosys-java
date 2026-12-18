package br.com.mercadosys.repositorios;

import br.com.mercadosys.modelos.Produto;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdutoRepositorio extends Repositorio<Produto> {

    public int cadastrar(Produto p) throws SQLException {
        return inserir("INSERT INTO produtos (categoria_id, nome, codigo_barras, descricao, "
                        + "preco_custo_centavos, preco_venda_centavos, "
                        + "quantidade_estoque_milesimos, estoque_minimo_milesimos) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                p.getCategoriaId(), p.getNome(), p.getCodigoBarras(), p.getDescricao(),
                p.getPrecoCustoCentavos(), p.getPrecoVendaCentavos(),
                p.getQuantidadeEstoqueMilesimos(), p.getEstoqueMinimoMilesimos());
    }

    public List<Produto> listarTodos() throws SQLException {
        return consultar("SELECT * FROM produtos ORDER BY nome");
    }

    public Produto buscarPorId(int id) throws SQLException {
        return consultarUm("SELECT * FROM produtos WHERE id = ?", id);
    }

    public Produto buscarPorNome(String nome) throws SQLException {
        return consultarUm("SELECT * FROM produtos WHERE nome = ? COLLATE NOCASE", nome);
    }

    // Define a nova quantidade em estoque (usado nas movimentações).
    public void atualizarEstoque(Connection conexao, int produtoId, long novaQuantidade) throws SQLException {
        atualizar(conexao, "UPDATE produtos SET quantidade_estoque_milesimos = ? WHERE id = ?",
                novaQuantidade, produtoId);
    }

    // Diminui o estoque (usado nas vendas). Retorna false se não havia estoque ou o produto está inativo.
    public boolean baixarEstoque(Connection conexao, int produtoId, long quantidade) throws SQLException {
        return atualizar(conexao, "UPDATE produtos SET quantidade_estoque_milesimos = "
                        + "quantidade_estoque_milesimos - ? "
                        + "WHERE id = ? AND ativo = 1 AND quantidade_estoque_milesimos >= ?",
                quantidade, produtoId, quantidade) > 0;
    }

    @Override
    protected Produto criar(ResultSet resultado) throws SQLException {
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