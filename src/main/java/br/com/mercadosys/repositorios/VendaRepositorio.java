package br.com.mercadosys.repositorios;

import br.com.mercadosys.modelos.Venda;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VendaRepositorio extends Repositorio<Venda> {

    public int cadastrar(Connection conexao, Venda v) throws SQLException {
        int id = inserir(conexao, "INSERT INTO vendas (total_centavos, forma_pagamento, "
                        + "valor_recebido_centavos, troco_centavos, situacao) VALUES (?, ?, ?, ?, ?)",
                v.getTotalCentavos(), v.getFormaPagamento(), v.getValorRecebidoCentavos(),
                v.getTrocoCentavos(), v.getSituacao());

        v.setId(id);
        return id;
    }

    public List<Venda> listarTodas() throws SQLException {
        return consultar("SELECT * FROM vendas ORDER BY id DESC");
    }

    public Venda buscarPorId(int id) throws SQLException {
        return consultarUm("SELECT * FROM vendas WHERE id = ?", id);
    }

    @Override
    protected Venda criar(ResultSet resultado) throws SQLException {
        Venda venda = new Venda(
                resultado.getLong("total_centavos"),
                resultado.getString("forma_pagamento"),
                resultado.getLong("valor_recebido_centavos"),
                resultado.getLong("troco_centavos")
        );

        venda.setId(resultado.getInt("id"));
        venda.setSituacao(resultado.getString("situacao"));
        venda.setDataCriacao(resultado.getString("data_criacao"));
        return venda;
    }
}
