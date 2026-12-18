package br.com.mercadosys.servicos;

import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.CategoriaRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;

import java.sql.SQLException;
import java.util.List;

public class ProdutoServico extends Servico {

    private ProdutoRepositorio repositorio = new ProdutoRepositorio();
    private CategoriaRepositorio categoriaRepositorio = new CategoriaRepositorio();

    public int cadastrarProduto(Produto produto) throws SQLException {
        String nome = produto.getNome();

        validar(nome != null && !nome.isBlank(), "O nome do produto é obrigatório.");
        nome = nome.trim();

        validar(nome.length() <= 150, "O nome deve ter no máximo 150 caracteres.");
        validar(categoriaRepositorio.buscarPorId(produto.getCategoriaId()) != null,
                "A categoria informada não existe.");
        validar(repositorio.buscarPorNome(nome) == null, "Esse produto já está cadastrado.");
        validar(produto.getPrecoCustoCentavos() >= 0, "O preço de custo não pode ser negativo.");
        validar(produto.getPrecoVendaCentavos() > 0, "O preço de venda deve ser maior que zero.");
        validar(produto.getQuantidadeEstoqueMilesimos() >= 0, "A quantidade em estoque não pode ser negativa.");
        validar(produto.getEstoqueMinimoMilesimos() >= 0, "O estoque mínimo não pode ser negativo.");

        produto.setNome(nome);
        produto.setCodigoBarras(limparTexto(produto.getCodigoBarras()));
        produto.setDescricao(limparTexto(produto.getDescricao()));

        return repositorio.cadastrar(produto);
    }

    public List<Produto> listarProdutos() throws SQLException {
        return repositorio.listarTodos();
    }

    public Produto pesquisarProduto(int id) throws SQLException {
        validar(id > 0, "Informe um código de produto válido.");
        return repositorio.buscarPorId(id);
    }

    public Produto pesquisarProdutoPorNome(String nome) throws SQLException {
        validar(nome != null && !nome.isBlank(), "Informe o nome do produto.");
        return repositorio.buscarPorNome(nome.trim());
    }
}
