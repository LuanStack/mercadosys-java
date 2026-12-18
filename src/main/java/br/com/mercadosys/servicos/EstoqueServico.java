package br.com.mercadosys.servicos;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.MovimentacaoEstoque;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.repositorios.MovimentacaoEstoqueRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EstoqueServico extends Servico {

    private ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();
    private MovimentacaoEstoqueRepositorio movimentacaoRepositorio = new MovimentacaoEstoqueRepositorio();

    // tipo: "ENTRADA", "SAIDA" ou "AJUSTE" (no ajuste, a quantidade informada é o novo estoque).
    public void registrarMovimentacao(int produtoId, String tipo, long quantidade, String descricao)
            throws SQLException {

        validar(produtoId > 0, "Código de produto inválido.");
        validar(quantidade > 0, "A quantidade deve ser maior que zero.");

        Produto produto = produtoRepositorio.buscarPorId(produtoId);
        validar(produto != null, "Produto não encontrado.");

        long atual = produto.getQuantidadeEstoqueMilesimos();

        long nova = switch (tipo) {
            case "ENTRADA" -> atual + quantidade;
            case "SAIDA" -> {
                validar(quantidade <= atual, "Estoque insuficiente para realizar a saída.");
                yield atual - quantidade;
            }
            case "AJUSTE" -> {
                validar(quantidade != atual, "O estoque já possui essa quantidade.");
                yield quantidade;
            }
            default -> throw new IllegalArgumentException("Tipo de movimentação inválido.");
        };

        // O que fica registrado é sempre a diferença real: se subiu foi ENTRADA, se desceu foi SAIDA.
        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                produtoId,
                nova > atual ? "ENTRADA" : "SAIDA",
                Math.abs(nova - atual),
                limparTexto(descricao)
        );

        try (Connection conexao = Conexao.obterConexao()) {
            try {
                conexao.setAutoCommit(false);
                produtoRepositorio.atualizarEstoque(conexao, produtoId, nova);
                movimentacaoRepositorio.cadastrar(conexao, movimentacao);
                conexao.commit();
            } catch (SQLException | RuntimeException erro) {
                conexao.rollback();
                throw erro;
            }
        }
    }

    public List<MovimentacaoEstoque> listarMovimentacoes() throws SQLException {
        return movimentacaoRepositorio.listarTodas();
    }

    public List<MovimentacaoEstoque> listarPorProduto(int produtoId) throws SQLException {
        validar(produtoRepositorio.buscarPorId(produtoId) != null, "Produto não encontrado.");
        return movimentacaoRepositorio.listarPorProduto(produtoId);
    }
}
