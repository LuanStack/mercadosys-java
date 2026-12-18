package br.com.mercadosys.repositorios;

import br.com.mercadosys.modelos.ItemVenda;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemVendaRepositorio extends Repositorio<ItemVenda> {

    public void cadastrar(Connection conexao, int vendaId, ItemVenda item) throws SQLException {
        inserir(conexao, "INSERT INTO itens_venda (venda_id, produto_id, quantidade_milesimos, "
                        + "preco_unitario_centavos, subtotal_centavos) VALUES (?, ?, ?, ?, ?)",
                vendaId, item.getProdutoId(), item.getQuantidadeMilesimos(),
                item.getPrecoUnitarioCentavos(), item.getSubtotalCentavos());
    }

    public List<ItemVenda> listarPorVenda(int vendaId) throws SQLException {
        return consultar("SELECT iv.*, p.nome AS nome_produto FROM itens_venda iv "
                + "INNER JOIN produtos p ON p.id = iv.produto_id "
                + "WHERE iv.venda_id = ? ORDER BY iv.id", vendaId);
    }

    @Override
    protected ItemVenda criar(ResultSet resultado) throws SQLException {
        ItemVenda item = new ItemVenda(
                resultado.getInt("produto_id"),
                resultado.getString("nome_produto"),
                resultado.getLong("quantidade_milesimos"),
                resultado.getLong("preco_unitario_centavos")
        );

        item.setId(resultado.getInt("id"));
        return item;
    }
}
