package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.repositorios.ItemVendaRepositorio;
import br.com.mercadosys.repositorios.VendaRepositorio;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class HistoricoVendaVisao {

    private Scanner entrada;
    private VendaRepositorio vendaRepositorio;
    private ItemVendaRepositorio itemVendaRepositorio;

    public HistoricoVendaVisao(Scanner entrada) {
        this.entrada = entrada;
        this.vendaRepositorio = new VendaRepositorio();
        this.itemVendaRepositorio = new ItemVendaRepositorio();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=============================================");
            System.out.println("              HISTÓRICO DE VENDAS");
            System.out.println("=============================================");
            System.out.println("1 - Listar todas as vendas");
            System.out.println("2 - Consultar venda por ID");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        listarVendas();
                        break;
                    case 2:
                        consultarVenda();
                        break;
                    case 0:
                        System.out.println("\nVoltando ao menu principal...");
                        break;
                    default:
                        System.out.println("\nOpção inválida.");
                        break;
                }

            } catch (NumberFormatException erro) {
                System.out.println("\nDigite somente números.");
            }
        }
    }

    private void listarVendas() {
        try {
            List<Venda> vendas = vendaRepositorio.listarTodas();

            System.out.println("\n========== VENDAS REGISTRADAS ==========");

            if (vendas.isEmpty()) {
                System.out.println("Nenhuma venda registrada.");
                return;
            }

            for (Venda venda : vendas) {
                System.out.println(
                        "\nID: " + venda.getId()
                        + " | Total: " + formatarValorMonetario(venda.getTotalCentavos())
                        + " | Pagamento: " + venda.getFormaPagamento()
                        + " | Data: " + venda.getDataCriacao()
                );
            }

            System.out.println("\nTotal de vendas: " + vendas.size());

        } catch (SQLException erro) {
            System.out.println("\nErro ao consultar o histórico.");
            System.out.println("Detalhes: " + erro.getMessage());
        }
    }

    private void consultarVenda() {
        try {
            System.out.print("\nDigite o ID da venda: ");
            int vendaId = Integer.parseInt(entrada.nextLine());

            Venda venda = vendaRepositorio.buscarPorId(vendaId);
            if (venda == null) {
                System.out.println("\nVenda não encontrada.");
                return;
            }

            List<ItemVenda> itens = itemVendaRepositorio.listarPorVenda(vendaId);

            System.out.println("\n=============================================");
            System.out.println("              DETALHES DA VENDA");
            System.out.println("=============================================");
            System.out.println("Número da venda: " + venda.getId());
            System.out.println("Data: " + venda.getDataCriacao());
            System.out.println("Situação: " + venda.getSituacao());
            System.out.println("Pagamento: " + venda.getFormaPagamento());

            System.out.println("\n---------- PRODUTOS ----------");
            for (ItemVenda item : itens) {
                System.out.println("\nProduto: " + item.getNomeProduto());
                System.out.println("Quantidade: " + formatarQuantidade(item.getQuantidadeMilesimos()));
                System.out.println("Subtotal: " + formatarValorMonetario(item.getSubtotalCentavos()));
            }

            System.out.println("\n---------- PAGAMENTO ----------");
            System.out.println("Total: " + formatarValorMonetario(venda.getTotalCentavos()));
            System.out.println("Valor recebido: " + formatarValorMonetario(venda.getValorRecebidoCentavos()));
            System.out.println("Troco: " + formatarValorMonetario(venda.getTrocoCentavos()));
            System.out.println("=============================================");

        } catch (NumberFormatException erro) {
            System.out.println("\nDigite um ID numérico válido.");
        } catch (SQLException erro) {
            System.out.println("\nErro ao consultar a venda.");
            System.out.println("Detalhes: " + erro.getMessage());
        }
    }

    private String formatarValorMonetario(long centavos) {
        return String.format(Locale.US, "R$ %.2f", centavos / 100.0).replace(".", ",");
    }

    private String formatarQuantidade(long milesimos) {
        return String.format(Locale.US, "%.3f", milesimos / 1000.0).replace(".", ",");
    }
}