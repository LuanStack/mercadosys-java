package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.servicos.VendaServico;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class HistoricoVendaVisao extends MenuVisao {

    private VendaServico servico = new VendaServico();

    public HistoricoVendaVisao(Scanner entrada) {
        super(entrada);
    }

    @Override
    protected String titulo() { return "HISTÓRICO DE VENDAS"; }

    @Override
    protected String[] opcoes() {
        return new String[] {"Listar todas as vendas", "Consultar venda por ID"};
    }

    @Override
    protected void executar(int opcao) throws SQLException {
        if (opcao == 1) {
            listarVendas();
        } else {
            consultarVenda();
        }
    }

    private void listarVendas() throws SQLException {
        List<Venda> vendas = servico.listarVendas();

        System.out.println("\n========== VENDAS REGISTRADAS ==========");

        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda registrada.");
            return;
        }

        for (Venda venda : vendas) {
            System.out.println("\nID: " + venda.getId()
                    + " | Total: " + dinheiro(venda.getTotalCentavos())
                    + " | Pagamento: " + venda.getFormaPagamento()
                    + " | Data: " + venda.getDataCriacao());
        }

        System.out.println("\nTotal de vendas: " + vendas.size());
    }

    private void consultarVenda() throws SQLException {
        int vendaId = lerInteiro("\nDigite o ID da venda: ");

        Venda venda = servico.buscarVenda(vendaId);
        if (venda == null) {
            System.out.println("\nVenda não encontrada.");
            return;
        }

        System.out.println("\n=============================================");
        System.out.println("              DETALHES DA VENDA");
        System.out.println("=============================================");
        System.out.println("Número da venda: " + venda.getId());
        System.out.println("Data: " + venda.getDataCriacao());
        System.out.println("Situação: " + venda.getSituacao());
        System.out.println("Pagamento: " + venda.getFormaPagamento());

        System.out.println("\n---------- PRODUTOS ----------");
        for (ItemVenda item : servico.listarItens(vendaId)) {
            System.out.println("\nProduto: " + item.getNomeProduto());
            System.out.println("Quantidade: " + quantidade(item.getQuantidadeMilesimos()));
            System.out.println("Subtotal: " + dinheiro(item.getSubtotalCentavos()));
        }

        System.out.println("\n---------- PAGAMENTO ----------");
        System.out.println("Total: " + dinheiro(venda.getTotalCentavos()));
        System.out.println("Valor recebido: " + dinheiro(venda.getValorRecebidoCentavos()));
        System.out.println("Troco: " + dinheiro(venda.getTrocoCentavos()));
        System.out.println("=============================================");
    }
}
