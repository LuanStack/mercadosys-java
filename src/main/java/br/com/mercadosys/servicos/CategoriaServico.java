package br.com.mercadosys.servicos;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.repositorios.CategoriaRepositorio;

import java.sql.SQLException;
import java.util.List;

public class CategoriaServico {

    private CategoriaRepositorio repositorio = new CategoriaRepositorio();

    public int cadastrarCategoria(String nome, String descricao) throws SQLException {
        // 1. Verifica se o nome foi preenchido
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da categoria é obrigatório.");
        }

        nome = nome.trim();

        if (nome.length() > 100) {
            throw new IllegalArgumentException("O nome deve ter no máximo 100 caracteres.");
        }

        // 2. Limpa a descrição se vier vazia
        if (descricao != null) {
            descricao = descricao.trim();
            if (descricao.isEmpty()) {
                descricao = null;
            }
        }

        // 3. Evita cadastrar nome repetido
        if (repositorio.buscarPorNome(nome) != null) {
            throw new IllegalArgumentException("Essa categoria já está cadastrada.");
        }

        // 4. Cria e salva no banco
        Categoria categoria = new Categoria(nome, descricao);
        return repositorio.cadastrar(categoria);
    }

    public List<Categoria> listarCategorias() throws SQLException {
        return repositorio.listarTodas();
    }

    public Categoria pesquisarCategoria(String nome) throws SQLException {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome da categoria.");
        }

        return repositorio.buscarPorNome(nome.trim());
    }
}