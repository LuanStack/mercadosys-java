
package br.com.mercadosys.banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {

    private static final String URL_BANCO = "jdbc:sqlite:mercadosys.db";

    public static Connection obterConexao() throws SQLException {

        Connection conexao = DriverManager.getConnection(URL_BANCO);

        try (Statement comando = conexao.createStatement()) {
            comando.execute("PRAGMA foreign_keys = ON");
        }

        return conexao;
    }
}
