package br.com.mercadosys.banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    // Configuração padrão do XAMPP: MySQL na porta 3306, usuário root e senha vazia.
    // Se você definiu uma senha para o root, altere a constante SENHA.
    private static final String URL_BANCO = "jdbc:mysql://localhost:3306/mercadosys"
            + "?useSSL=false&allowPublicKeyRetrieval=true"
            + "&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8";

    private static final String USUARIO = "root";
    private static final String SENHA = "";

    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(URL_BANCO, USUARIO, SENHA);
    }
}
