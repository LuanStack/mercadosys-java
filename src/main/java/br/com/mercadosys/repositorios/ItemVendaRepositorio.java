
package br.com.mercadosys.repositorios;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.ItemVenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemVendaRepositorio {

    public void cadastrar(
            Connection conexao,
            int vendaId,
            ItemVenda item
    ) throws SQLException {

        String sql = """
                INSERT INTO itens_venda (
                    venda_id,
                    produto_id,
                    quantidade_milesimos,
                    preco_unitario_centavos,
                    subtotal_centavos
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement comando =
                     conexao.prepareStatement(sql)) {

            comando.setInt(1, vendaId);
            comando.setInt(2, item.getProdutoId());
            comando.setLong(3, item.getQuantidadeMilesimos());
            comando.setLong(4, item.getPrecoUnitarioCentavos());
            comando.setLong(5, item.getSubtotalCentavos());

            comando.executeUpdate();
        }
    }


public List<ItemVenda> listarPorVenda(int vendaId)
        throws SQLException {

    List<ItemVenda> itens = new ArrayList<>();

    String sql = """
            SELECT iv.id,
                   iv.venda_id,
                   iv.produto_id,
                   p.nome AS nome_produto,
                   iv.quantidade_milesimos,
                   iv.preco_unitario_centavos,
                   iv.subtotal_centavos
            FROM itens_venda iv
            INNER JOIN produtos p
                ON p.id = iv.produto_id
            WHERE iv.venda_id = ?
            ORDER BY iv.id
            """;

    try (Connection conexao = Conexao.obterConexao();
         PreparedStatement comando = conexao.prepareStatement(sql)) {

        comando.setInt(1, vendaId);

        try (ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                ItemVenda item = new ItemVenda(
                        resultado.getInt("id"),
                        resultado.getInt("venda_id"),
                        resultado.getInt("produto_id"),
                        resultado.getString("nome_produto"),
                        resultado.getLong("quantidade_milesimos"),
                        resultado.getLong("preco_unitario_centavos"),
                        resultado.getLong("subtotal_centavos")
                );

                itens.add(item);
            }
        }
    }

    return itens;
}

}
