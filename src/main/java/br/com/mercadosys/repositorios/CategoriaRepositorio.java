package br.com.mercadosys.repositorios;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositorio {

    public int cadastrar(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO categorias (nome, descricao) VALUES (?, ?)";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(
                     sql,
                     PreparedStatement.RETURN_GENERATED_KEYS
             )) {

            comando.setString(1, categoria.getNome());
            comando.setString(2, categoria.getDescricao());
            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID da categoria.");
    }

    public List<Categoria> listarTodas() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT id, nome, descricao FROM categorias ORDER BY nome";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                categorias.add(criarCategoria(resultado));
            }
        }

        return categorias;
    }

    public Categoria buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT id, nome, descricao FROM categorias WHERE nome = ? COLLATE NOCASE";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, nome);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return criarCategoria(resultado);
                }
            }
        }

        return null;
    }

    public Categoria buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, descricao FROM categorias WHERE id = ?";

        try (Connection conexao = Conexao.obterConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return criarCategoria(resultado);
                }
            }
        }

        return null;
    }

    private Categoria criarCategoria(ResultSet resultado) throws SQLException {
        int id = resultado.getInt("id");
        String nome = resultado.getString("nome");
        String descricao = resultado.getString("descricao");

        return new Categoria(id, nome, descricao);
    }
}