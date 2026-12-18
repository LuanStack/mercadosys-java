package br.com.mercadosys.repositorios;

import br.com.mercadosys.modelos.Categoria;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CategoriaRepositorio extends Repositorio<Categoria> {

    public int cadastrar(Categoria categoria) throws SQLException {
        return inserir("INSERT INTO categorias (nome, descricao) VALUES (?, ?)",
                categoria.getNome(), categoria.getDescricao());
    }

    public List<Categoria> listarTodas() throws SQLException {
        return consultar("SELECT * FROM categorias ORDER BY nome");
    }

    public Categoria buscarPorNome(String nome) throws SQLException {
        return consultarUm("SELECT * FROM categorias WHERE nome = ? COLLATE NOCASE", nome);
    }

    public Categoria buscarPorId(int id) throws SQLException {
        return consultarUm("SELECT * FROM categorias WHERE id = ?", id);
    }

    @Override
    protected Categoria criar(ResultSet resultado) throws SQLException {
        Categoria categoria = new Categoria(resultado.getString("nome"), resultado.getString("descricao"));
        categoria.setId(resultado.getInt("id"));
        return categoria;
    }
}