package br.com.mercadosys.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.Venda;

public class VendaRepositorio {

    public int cadastrar(Connection conexao, Venda venda) throws SQLException {
        String sql = "INSERT INTO vendas ("
                + "total_centavos, forma_pagamento, valor_recebido_centavos, "
                + "troco_centavos, situacao"
                + ") VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
        )) {

            comando.setLong(1, venda.getTotalCentavos());
            comando.setString(2, venda.getFormaPagamento());
            comando.setLong(3, venda.getValorRecebidoCentavos());
            comando.setLong(4, venda.getTrocoCentavos());
            comando.setString(5, venda.getSituacao());
            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    int idVenda = resultado.getInt(1);
                    venda.setId(idVenda);
                    return idVenda;
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID da venda.");
    }

public List<Venda> listarTodas() throws SQLException {

    List<Venda> vendas = new ArrayList<>();

    String sql = """
            SELECT id, total_centavos, forma_pagamento,
                   valor_recebido_centavos, troco_centavos,
                   situacao, data_criacao
            FROM vendas
            ORDER BY id DESC
            """;

    try (Connection conexao = Conexao.obterConexao();
         PreparedStatement comando = conexao.prepareStatement(sql);
         ResultSet resultado = comando.executeQuery()) {

        while (resultado.next()) {

            Venda venda = new Venda(
                    resultado.getInt("id"),
                    resultado.getLong("total_centavos"),
                    resultado.getString("forma_pagamento"),
                    resultado.getLong("valor_recebido_centavos"),
                    resultado.getLong("troco_centavos"),
                    resultado.getString("situacao"),
                    resultado.getString("data_criacao")
            );

            vendas.add(venda);
        }
    }

    return vendas;
}


public Venda buscarPorId(int id) throws SQLException {

    String sql = """
            SELECT id, total_centavos, forma_pagamento,
                   valor_recebido_centavos, troco_centavos,
                   situacao, data_criacao
            FROM vendas
            WHERE id = ?
            """;

    try (Connection conexao = Conexao.obterConexao();
         PreparedStatement comando = conexao.prepareStatement(sql)) {

        comando.setInt(1, id);

        try (ResultSet resultado = comando.executeQuery()) {

            if (resultado.next()) {

                return new Venda(
                        resultado.getInt("id"),
                        resultado.getLong("total_centavos"),
                        resultado.getString("forma_pagamento"),
                        resultado.getLong("valor_recebido_centavos"),
                        resultado.getLong("troco_centavos"),
                        resultado.getString("situacao"),
                        resultado.getString("data_criacao")
                );
            }
        }
    }

    return null;
}


}