package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.Categoria;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.servicos.CategoriaServico;
import br.com.mercadosys.servicos.ProdutoServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class ProdutoVisao extends MenuVisao {

    private ProdutoServico servico = new ProdutoServico();
    private CategoriaServico categoriaServico = new CategoriaServico();

    public ProdutoVisao(Scanner entrada) {
        super(entrada);
    }

    @Override
    protected String titulo() { return "GERENCIAMENTO DE PRODUTOS"; }

    @Override
    protected String[] opcoes() {
        return new String[] {"Cadastrar produto", "Listar produtos", "Pesquisar produto"};
    }

    @Override
    protected void executar(int opcao) throws SQLException {
        switch (opcao) {
            case 1 -> cadastrarProduto();
            case 2 -> listarProdutos();
            case 3 -> pesquisarProduto();
        }
    }

    private void cadastrarProduto() throws SQLException {
        System.out.println("\n--- CADASTRAR PRODUTO ---");

        List<Categoria> categorias = categoriaServico.listarCategorias();

        if (categorias.isEmpty()) {
            System.out.println("Cadastre uma categoria antes de cadastrar produtos.");
            return;
        }

        System.out.println("\nCategorias disponíveis:");
        for (Categoria categoria : categorias) {
            System.out.println(categoria.getId() + " - " + categoria.getNome());
        }

        Produto produto = new Produto();
        produto.setCategoriaId(lerInteiro("\nCódigo da categoria: "));
        produto.setNome(lerTexto("Nome do produto: "));
        produto.setCodigoBarras(lerTexto("Código de barras (opcional): "));
        produto.setDescricao(lerTexto("Descrição (opcional): "));
        produto.setPrecoCustoCentavos(lerDinheiro("Preço de custo (ex.: 5,50): "));
        produto.setPrecoVendaCentavos(lerDinheiro("Preço de venda (ex.: 8,90): "));
        produto.setQuantidadeEstoqueMilesimos(lerQuantidade("Quantidade inicial (ex.: 10 ou 1,500): "));
        produto.setEstoqueMinimoMilesimos(lerQuantidade("Estoque mínimo (ex.: 5 ou 0,500): "));

        int id = servico.cadastrarProduto(produto);
        System.out.println("\nProduto cadastrado com sucesso!\nCódigo: " + id);
    }

    private void listarProdutos() throws SQLException {
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        List<Produto> produtos = servico.listarProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        }

        for (Produto produto : produtos) {
            exibirDadosProduto(produto);
        }
    }

    private void pesquisarProduto() throws SQLException {
        System.out.println("\n--- PESQUISAR PRODUTO ---");
        System.out.println("1 - Pesquisar por código");
        System.out.println("2 - Pesquisar por nome");

        int opcao = lerInteiro("\nEscolha uma opção: ");
        Produto produto;

        if (opcao == 1) {
            produto = servico.pesquisarProduto(lerInteiro("Código do produto: "));
        } else if (opcao == 2) {
            produto = servico.pesquisarProdutoPorNome(lerTexto("Nome do produto: "));
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        if (produto == null) {
            System.out.println("\nProduto não encontrado.");
            return;
        }

        System.out.println("\nProduto encontrado!");
        exibirDadosProduto(produto);
    }

    private void exibirDadosProduto(Produto produto) {
        System.out.println("\n" + LINHA);
        System.out.println("Código: " + produto.getId());
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Categoria: " + produto.getCategoriaId());
        System.out.println("Código de barras: " + Objects.requireNonNullElse(produto.getCodigoBarras(), "Não informado"));
        System.out.println("Descrição: " + Objects.requireNonNullElse(produto.getDescricao(), "Sem descrição"));
        System.out.println("Preço de custo: " + dinheiro(produto.getPrecoCustoCentavos()));
        System.out.println("Preço de venda: " + dinheiro(produto.getPrecoVendaCentavos()));
        System.out.println("Quantidade em estoque: " + quantidade(produto.getQuantidadeEstoqueMilesimos()));
        System.out.println("Estoque mínimo: " + quantidade(produto.getEstoqueMinimoMilesimos()));
        System.out.println("Situação: " + (produto.isAtivo() ? "Ativo" : "Inativo"));
        System.out.println(LINHA);
    }
}
