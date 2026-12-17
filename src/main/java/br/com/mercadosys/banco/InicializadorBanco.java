
package br.com.mercadosys.banco;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorBanco {

    public static void inicializar() throws SQLException, IOException {

        try (InputStream arquivo = InicializadorBanco.class
                .getResourceAsStream("/esquema.sql")) {

            if (arquivo == null) {
                throw new IOException("Arquivo esquema.sql não encontrado.");
            }

            String esquema = new String(
                    arquivo.readAllBytes(),
                    StandardCharsets.UTF_8
            );

            try (Connection conexao = Conexao.obterConexao();
                 Statement comando = conexao.createStatement()) {

                String[] comandosSQL = esquema.split(";");

                for (String sql : comandosSQL) {
                    if (!sql.isBlank()) {
                        comando.execute(sql);
                    }
                }
            }
        }

        System.out.println("Banco de dados inicializado com sucesso!");
    }
}
