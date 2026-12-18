package br.com.mercadosys.repositorios;

import br.com.mercadosys.banco.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Classe-mãe dos repositórios: guarda o código JDBC que se repetia em todos.
// Cada repositório filho só diz como transformar uma linha do banco em objeto.
public abstract class Repositorio<T> {

    protected abstract T criar(ResultSet resultado) throws SQLException;

    protected List<T> consultar(String sql, Object... valores) throws SQLException {
        List<T> lista = new ArrayList<>();

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            preencher(comando, valores);

            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    lista.add(criar(resultado));
                }
            }
        }

        return lista;
    }

    protected T consultarUm(String sql, Object... valores) throws SQLException {
        List<T> lista = consultar(sql, valores);
        return lista.isEmpty() ? null : lista.get(0);
    }

    protected int inserir(String sql, Object... valores) throws SQLException {
        try (Connection conexao = Conexao.obterConexao()) {
            return inserir(conexao, sql, valores);
        }
    }

    // Versão para usar dentro de uma transação (recebe a conexão aberta).
    protected int inserir(Connection conexao, String sql, Object... valores) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(
                sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            preencher(comando, valores);
            comando.executeUpdate();

            try (ResultSet chaves = comando.getGeneratedKeys()) {
                if (chaves.next()) {
                    return chaves.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID do registro.");
    }

    protected int atualizar(Connection conexao, String sql, Object... valores) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, valores);
            return comando.executeUpdate();
        }
    }

    private void preencher(PreparedStatement comando, Object[] valores) throws SQLException {
        for (int i = 0; i < valores.length; i++) {
            comando.setObject(i + 1, valores[i]);
        }
    }
}
