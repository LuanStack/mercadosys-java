package br.com.mercadosys.servicos;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.repositorios.ItemVendaRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;
import br.com.mercadosys.repositorios.VendaRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class VendaServico {

    private VendaRepositorio vendaRepositorio = new VendaRepositorio();
    private ItemVendaRepositorio itemVendaRepositorio = new ItemVendaRepositorio();
    private ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();

    public void adicionarProduto(List<ItemVenda> itens, int produtoId, long quantidadeMilesimos)
            throws SQLException {

        if (quantidadeMilesimos <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        Produto produto = produtoRepositorio.buscarPorId(produtoId);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        long quantidadeNoCarrinho = 0;
        for (ItemVenda item : itens) {
            if (item.getProdutoId() == produtoId) {
                quantidadeNoCarrinho = quantidadeNoCarrinho + item.getQuantidadeMilesimos();
            }
        }

        long quantidadeTotal = quantidadeNoCarrinho + quantidadeMilesimos;
        if (quantidadeTotal > produto.getQuantidadeEstoqueMilesimos()) {
            throw new IllegalArgumentException("Estoque insuficiente para esse produto.");
        }

        long subtotal = Math.round((produto.getPrecoVendaCentavos() * quantidadeMilesimos) / 1000.0);

        ItemVenda item = new ItemVenda(
                produto.getId(),
                produto.getNome(),
                quantidadeMilesimos,
                produto.getPrecoVendaCentavos(),
                subtotal
        );

        itens.add(item);
    }

    public long calcularTotal(List<ItemVenda> itens) {
        long total = 0;

        for (ItemVenda item : itens) {
            total = total + item.getSubtotalCentavos();
        }

        return total;
    }

    public Venda prepararPagamento(
            List<ItemVenda> itens,
            String formaPagamento,
            long valorRecebidoCentavos
    ) {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Adicione pelo menos um produto à venda.");
        }

        if (formaPagamento == null) {
            throw new IllegalArgumentException("Informe a forma de pagamento.");
        }

        formaPagamento = formaPagamento.trim().toUpperCase();

        if (!formaPagamento.equals("DINHEIRO")
                && !formaPagamento.equals("PIX")
                && !formaPagamento.equals("CARTAO")) {
            throw new IllegalArgumentException("Forma de pagamento inválida.");
        }

        long total = calcularTotal(itens);
        if (total <= 0) {
            throw new IllegalArgumentException("O valor total da venda deve ser maior que zero.");
        }

        if (valorRecebidoCentavos < 0) {
            throw new IllegalArgumentException("O valor recebido não pode ser negativo.");
        }

        long troco = 0;

        if (formaPagamento.equals("DINHEIRO")) {
            if (valorRecebidoCentavos < total) {
                throw new IllegalArgumentException("O valor recebido é insuficiente.");
            }
            troco = valorRecebidoCentavos - total;
        } else {
            if (valorRecebidoCentavos != total) {
                throw new IllegalArgumentException("Para PIX ou cartão, informe o valor exato da venda.");
            }
        }

        return new Venda(total, formaPagamento, valorRecebidoCentavos, troco);
    }

    public void finalizarVenda(List<ItemVenda> itens, Venda venda) throws SQLException {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Não existem produtos na venda.");
        }

        if (venda == null) {
            throw new IllegalArgumentException("Os dados do pagamento não foram informados.");
        }

        long totalCalculado = calcularTotal(itens);
        if (totalCalculado != venda.getTotalCentavos()) {
            throw new IllegalArgumentException("O total da venda não corresponde aos itens.");
        }

        String sql = "UPDATE produtos SET quantidade_estoque_milesimos = "
                + "quantidade_estoque_milesimos - ? "
                + "WHERE id = ? AND ativo = 1 AND quantidade_estoque_milesimos >= ?";

        try (Connection conexao = Conexao.obterConexao()) {
            try {
                conexao.setAutoCommit(false);

                int vendaId = vendaRepositorio.cadastrar(conexao, venda);

                for (ItemVenda item : itens) {
                    if (item.getQuantidadeMilesimos() <= 0) {
                        throw new IllegalArgumentException("Quantidade inválida em um dos produtos.");
                    }

                    try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                        comando.setLong(1, item.getQuantidadeMilesimos());
                        comando.setInt(2, item.getProdutoId());
                        comando.setLong(3, item.getQuantidadeMilesimos());

                        int linhasAlteradas = comando.executeUpdate();
                        if (linhasAlteradas == 0) {
                            throw new IllegalArgumentException(
                                    "Estoque insuficiente ou produto inativo. Produto ID: "
                                            + item.getProdutoId()
                            );
                        }
                    }

                    itemVendaRepositorio.cadastrar(conexao, vendaId, item);
                }

                conexao.commit();
            } catch (SQLException | RuntimeException erro) {
                conexao.rollback();
                throw erro;
            } finally {
                conexao.setAutoCommit(true);
            }
        }
    }
}