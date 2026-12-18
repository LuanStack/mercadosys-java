package br.com.mercadosys.servicos;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.repositorios.CategoriaRepositorio;

import java.sql.SQLException;
import java.util.List;

public class CategoriaServico extends Servico {

    private CategoriaRepositorio repositorio = new CategoriaRepositorio();

    public int cadastrarCategoria(String nome, String descricao) throws SQLException {
        validar(nome != null && !nome.isBlank(), "O nome da categoria é obrigatório.");
        nome = nome.trim();

        validar(nome.length() <= 100, "O nome deve ter no máximo 100 caracteres.");
        validar(repositorio.buscarPorNome(nome) == null, "Essa categoria já está cadastrada.");

        return repositorio.cadastrar(new Categoria(nome, limparTexto(descricao)));
    }

    public List<Categoria> listarCategorias() throws SQLException {
        return repositorio.listarTodas();
    }

    public Categoria pesquisarCategoria(String nome) throws SQLException {
        validar(nome != null && !nome.isBlank(), "Informe o nome da categoria.");
        return repositorio.buscarPorNome(nome.trim());
    }
}
