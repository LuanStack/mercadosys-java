package br.com.mercadosys.servicos;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.pagamentos.FormaPagamento;
import br.com.mercadosys.repositorios.ItemVendaRepositorio;
import br.com.mercadosys.repositorios.ProdutoRepositorio;
import br.com.mercadosys.repositorios.VendaRepositorio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class VendaServico extends Servico {

    private VendaRepositorio vendaRepositorio = new VendaRepositorio();
    private ItemVendaRepositorio itemVendaRepositorio = new ItemVendaRepositorio();
    private ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();

    public void adicionarProduto(List<ItemVenda> itens, int produtoId, long quantidade) throws SQLException {
        validar(quantidade > 0, "A quantidade deve ser maior que zero.");

        Produto produto = produtoRepositorio.buscarPorId(produtoId);
        validar(produto != null, "Produto não encontrado.");

        long noCarrinho = 0;
        for (ItemVenda item : itens) {
            if (item.getProdutoId() == produtoId) {
                noCarrinho += item.getQuantidadeMilesimos();
            }
        }

        validar(noCarrinho + quantidade <= produto.getQuantidadeEstoqueMilesimos(),
                "Estoque insuficiente para esse produto.");

        itens.add(new ItemVenda(produto.getId(), produto.getNome(), quantidade, produto.getPrecoVendaCentavos()));
    }

    public long calcularTotal(List<ItemVenda> itens) {
        long total = 0;

        for (ItemVenda item : itens) {
            total += item.getSubtotalCentavos();
        }

        return total;
    }

    // Quem calcula o troco (ou recusa o valor) é a própria forma de pagamento.
    public Venda prepararPagamento(List<ItemVenda> itens, FormaPagamento forma, long valorRecebido) {
        validar(itens != null && !itens.isEmpty(), "Adicione pelo menos um produto à venda.");

        long total = calcularTotal(itens);
        validar(total > 0, "O valor total da venda deve ser maior que zero.");

        long troco = forma.calcularTroco(total, valorRecebido);
        return new Venda(total, forma.getNome(), valorRecebido, troco);
    }

    public void finalizarVenda(List<ItemVenda> itens, Venda venda) throws SQLException {
        validar(itens != null && !itens.isEmpty(), "Não existem produtos na venda.");
        validar(venda != null, "Os dados do pagamento não foram informados.");
        validar(calcularTotal(itens) == venda.getTotalCentavos(), "O total da venda não corresponde aos itens.");

        try (Connection conexao = Conexao.obterConexao()) {
            try {
                conexao.setAutoCommit(false);

                int vendaId = vendaRepositorio.cadastrar(conexao, venda);

                for (ItemVenda item : itens) {
                    validar(item.getQuantidadeMilesimos() > 0, "Quantidade inválida em um dos produtos.");

                    boolean baixou = produtoRepositorio.baixarEstoque(
                            conexao, item.getProdutoId(), item.getQuantidadeMilesimos());
                    validar(baixou, "Estoque insuficiente ou produto inativo. Produto ID: " + item.getProdutoId());

                    itemVendaRepositorio.cadastrar(conexao, vendaId, item);
                }

                conexao.commit();
            } catch (SQLException | RuntimeException erro) {
                conexao.rollback();
                throw erro;
            }
        }
    }

    public List<Venda> listarVendas() throws SQLException {
        return vendaRepositorio.listarTodas();
    }

    public Venda buscarVenda(int id) throws SQLException {
        return vendaRepositorio.buscarPorId(id);
    }

    public List<ItemVenda> listarItens(int vendaId) throws SQLException {
        return itemVendaRepositorio.listarPorVenda(vendaId);
    }
}
