package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.repositorios.ProdutoRepositorio;
import br.com.mercadosys.servicos.VendaServico;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class VendaVisao {

    private Scanner entrada;
    private VendaServico vendaServico;
    private ProdutoRepositorio produtoRepositorio;

    public VendaVisao(Scanner entrada) {
        this.entrada = entrada;
        this.vendaServico = new VendaServico();
        this.produtoRepositorio = new ProdutoRepositorio();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 2) {
            System.out.println("\n=============================================");
            System.out.println("                 FRENTE DE CAIXA");
            System.out.println("=============================================");
            System.out.println("1 - Iniciar nova venda");
            System.out.println("2 - Voltar ao menu principal");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        iniciarVenda();
                        break;
                    case 2:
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

    private void iniciarVenda() {
        List<ItemVenda> itens = new ArrayList<>();

        System.out.println("\n=============================================");
        System.out.println("                 NOVA VENDA");
        System.out.println("=============================================");

        try {
            int opcao = -1;

            while (opcao != 0 && opcao != 2) {
                listarProdutosDisponiveis();

                System.out.println("\n1 - Adicionar produto");
                System.out.println("2 - Finalizar seleção");
                System.out.println("0 - Cancelar venda");
                System.out.print("\nEscolha uma opção: ");

                try {
                    opcao = Integer.parseInt(entrada.nextLine());

                    switch (opcao) {
                        case 1:
                            adicionarProduto(itens);
                            break;
                        case 2:
                            System.out.println("\nSeleção encerrada.");
                            exibirCarrinho(itens);
                            if (!itens.isEmpty()) {
                                realizarPagamento(itens);
                            }
                            break;
                        case 0:
                            itens.clear();
                            System.out.println("\nVenda cancelada.");
                            break;
                        default:
                            System.out.println("\nOpção inválida.");
                            break;
                    }

                } catch (NumberFormatException erro) {
                    System.out.println("\nDigite somente números.");
                }
            }

        } catch (SQLException erro) {
            System.out.println("\nErro ao consultar produtos.");
            System.out.println("Detalhes: " + erro.getMessage());
        }
    }

    private void listarProdutosDisponiveis() throws SQLException {
        List<Produto> produtos = produtoRepositorio.listarTodos();

        System.out.println("\n========== PRODUTOS DISPONÍVEIS ==========");

        boolean encontrou = false;

        for (Produto produto : produtos) {
            if (produto.getQuantidadeEstoqueMilesimos() > 0) {
                System.out.println(
                        "ID: " + produto.getId()
                        + " | Produto: " + produto.getNome()
                        + " | Preço: " + formatarValorMonetario(produto.getPrecoVendaCentavos())
                        + " | Estoque: " + formatarQuantidade(produto.getQuantidadeEstoqueMilesimos())
                );
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum produto com estoque disponível.");
        }
    }

    private void adicionarProduto(List<ItemVenda> itens) {
        try {
            System.out.print("\nDigite o ID do produto: ");
            int produtoId = Integer.parseInt(entrada.nextLine());

            System.out.print("Digite a quantidade: ");
            String textoQuantidade = entrada.nextLine().trim().replace(",", ".");
            double quantidade = Double.parseDouble(textoQuantidade);

            if (Double.isNaN(quantidade) || Double.isInfinite(quantidade) || quantidade <= 0) {
                throw new IllegalArgumentException("Informe uma quantidade válida.");
            }

            long quantidadeMilesimos = Math.round(quantidade * 1000);
            if (quantidadeMilesimos <= 0) {
                throw new IllegalArgumentException("A quantidade informada é muito pequena.");
            }

            vendaServico.adicionarProduto(itens, produtoId, quantidadeMilesimos);

            System.out.println("\nProduto adicionado ao carrinho!");
            exibirCarrinho(itens);

        } catch (NumberFormatException erro) {
            System.out.println("\nDigite valores numéricos válidos.");
        } catch (SQLException | IllegalArgumentException erro) {
            System.out.println("\nNão foi possível adicionar o produto.");
            System.out.println("Motivo: " + erro.getMessage());
        }
    }

    private void exibirCarrinho(List<ItemVenda> itens) {
        System.out.println("\n========== CARRINHO ==========");

        if (itens.isEmpty()) {
            System.out.println("Nenhum produto adicionado.");
            return;
        }

        for (ItemVenda item : itens) {
            System.out.println("\nProduto: " + item.getNomeProduto());
            System.out.println("Quantidade: " + formatarQuantidade(item.getQuantidadeMilesimos()));
            System.out.println("Preço unitário: " + formatarValorMonetario(item.getPrecoUnitarioCentavos()));
            System.out.println("Subtotal: " + formatarValorMonetario(item.getSubtotalCentavos()));
        }

        long total = vendaServico.calcularTotal(itens);

        System.out.println("\n------------------------------");
        System.out.println("TOTAL: " + formatarValorMonetario(total));
        System.out.println("==============================");
    }

    private void realizarPagamento(List<ItemVenda> itens) {
        if (itens.isEmpty()) {
            System.out.println("\nO carrinho está vazio.");
            return;
        }

        long total = vendaServico.calcularTotal(itens);

        System.out.println("\n=============================================");
        System.out.println("                 PAGAMENTO");
        System.out.println("=============================================");
        System.out.println("Total da compra: " + formatarValorMonetario(total));
        System.out.println("\n1 - Dinheiro");
        System.out.println("2 - PIX");
        System.out.println("3 - Cartão");
        System.out.print("\nEscolha a forma de pagamento: ");

        try {
            int opcao = Integer.parseInt(entrada.nextLine());
            String formaPagamento;
            long valorRecebido;

            switch (opcao) {
                case 1:
                    formaPagamento = "DINHEIRO";
                    System.out.print("Valor recebido: R$ ");
                    String textoValor = entrada.nextLine().trim().replace(",", ".");
                    double valorInformado = Double.parseDouble(textoValor);
                    if (Double.isNaN(valorInformado) || Double.isInfinite(valorInformado)) {
                        throw new IllegalArgumentException("Informe um valor numérico válido.");
                    }
                    valorRecebido = Math.round(valorInformado * 100);
                    break;

                case 2:
                    formaPagamento = "PIX";
                    valorRecebido = total;
                    break;

                case 3:
                    formaPagamento = "CARTAO";
                    valorRecebido = total;
                    break;

                default:
                    System.out.println("\nForma de pagamento inválida.");
                    return;
            }

            Venda venda = vendaServico.prepararPagamento(itens, formaPagamento, valorRecebido);
            vendaServico.finalizarVenda(itens, venda);

            System.out.println("\n=============================================");
            System.out.println("              VENDA FINALIZADA");
            System.out.println("=============================================");
            System.out.println("Número da venda: " + venda.getId());
            System.out.println("Total: " + formatarValorMonetario(venda.getTotalCentavos()));
            System.out.println("Pagamento: " + venda.getFormaPagamento());
            System.out.println("Valor recebido: " + formatarValorMonetario(venda.getValorRecebidoCentavos()));
            System.out.println("Troco: " + formatarValorMonetario(venda.getTrocoCentavos()));
            System.out.println("=============================================");

            itens.clear();

        } catch (NumberFormatException erro) {
            System.out.println("\nDigite um valor numérico válido.");
        } catch (SQLException | IllegalArgumentException erro) {
            System.out.println("\nNão foi possível finalizar a venda.");
            System.out.println("Motivo: " + erro.getMessage());
        }
    }

    private String formatarValorMonetario(long centavos) {
        return String.format(Locale.US, "R$ %.2f", centavos / 100.0).replace(".", ",");
    }

    private String formatarQuantidade(long milesimos) {
        return String.format(Locale.US, "%.3f", milesimos / 1000.0).replace(".", ",");
    }
}