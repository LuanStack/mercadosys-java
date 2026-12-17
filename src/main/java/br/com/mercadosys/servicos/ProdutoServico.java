package br.com.mercadosys.servicos;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.CategoriaRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;

import java.sql.SQLException;
import java.util.List;

public class ProdutoServico {

    private ProdutoRepositorio repositorio = new ProdutoRepositorio();
    private CategoriaRepositorio categoriaRepositorio = new CategoriaRepositorio();

    public int cadastrarProduto(
            int categoriaId,
            String nome,
            String codigoBarras,
            String descricao,
            long precoCustoCentavos,
            long precoVendaCentavos,
            long quantidadeEstoqueMilesimos,
            long estoqueMinimoMilesimos
    ) throws SQLException {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }

        nome = nome.trim();

        if (nome.length() > 150) {
            throw new IllegalArgumentException("O nome deve ter no máximo 150 caracteres.");
        }

        Categoria categoria = categoriaRepositorio.buscarPorId(categoriaId);
        if (categoria == null) {
            throw new IllegalArgumentException("A categoria informada não existe.");
        }

        if (repositorio.buscarPorNome(nome) != null) {
            throw new IllegalArgumentException("Esse produto já está cadastrado.");
        }

        if (precoCustoCentavos < 0) {
            throw new IllegalArgumentException("O preço de custo não pode ser negativo.");
        }

        if (precoVendaCentavos <= 0) {
            throw new IllegalArgumentException("O preço de venda deve ser maior que zero.");
        }

        if (quantidadeEstoqueMilesimos < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }

        if (estoqueMinimoMilesimos < 0) {
            throw new IllegalArgumentException("O estoque mínimo não pode ser negativo.");
        }

        codigoBarras = limparTexto(codigoBarras);
        descricao = limparTexto(descricao);

        Produto produto = new Produto();
        produto.setCategoriaId(categoriaId);
        produto.setNome(nome);
        produto.setCodigoBarras(codigoBarras);
        produto.setDescricao(descricao);
        produto.setPrecoCustoCentavos(precoCustoCentavos);
        produto.setPrecoVendaCentavos(precoVendaCentavos);
        produto.setQuantidadeEstoqueMilesimos(quantidadeEstoqueMilesimos);
        produto.setEstoqueMinimoMilesimos(estoqueMinimoMilesimos);
        produto.setAtivo(true);

        return repositorio.cadastrar(produto);
    }

    public List<Produto> listarProdutos() throws SQLException {
        return repositorio.listarTodos();
    }

    public Produto pesquisarProduto(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Informe um código de produto válido.");
        }

        return repositorio.buscarPorId(id);
    }

    public Produto pesquisarProdutoPorNome(String nome) throws SQLException {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do produto.");
        }

        return repositorio.buscarPorNome(nome.trim());
    }

    private String limparTexto(String texto) {
        if (texto == null) {
            return null;
        }

        String limpo = texto.trim();
        if (limpo.isEmpty()) {
            return null;
        }

        return limpo;
    }
}