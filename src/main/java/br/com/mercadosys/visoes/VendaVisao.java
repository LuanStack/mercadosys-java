package br.com.mercadosys.visoes;

import br.com.mercadosys.modelos.ItemVenda;
import br.com.mercadosys.modelos.Produto;
import br.com.mercadosys.modelos.Venda;
import br.com.mercadosys.pagamentos.Cartao;
import br.com.mercadosys.pagamentos.Dinheiro;
import br.com.mercadosys.pagamentos.FormaPagamento;
import br.com.mercadosys.pagamentos.Pix;
import br.com.mercadosys.servicos.ProdutoServico;
import br.com.mercadosys.servicos.VendaServico;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VendaVisao extends MenuVisao {

    private VendaServico vendaServico = new VendaServico();
    private ProdutoServico produtoServico = new ProdutoServico();

    // Cada item é uma classe diferente, mas todas são tratadas como FormaPagamento.
    private FormaPagamento[] formas = {new Dinheiro(), new Pix(), new Cartao()};

    public VendaVisao(Scanner entrada) {
        super(entrada);
    }

    @Override
    protected String titulo() { return "FRENTE DE CAIXA"; }

    @Override
    protected String[] opcoes() { return new String[] {"Iniciar nova venda"}; }

    @Override
    protected void executar(int opcao) throws SQLException {
        iniciarVenda();
    }

    private void iniciarVenda() throws SQLException {
        List<ItemVenda> itens = new ArrayList<>();
        int opcao = -1;
        boolean encerrada = false;

        System.out.println("\n=============================================");
        System.out.println("                 NOVA VENDA");
        System.out.println("=============================================");

        while (opcao != 0 && !encerrada) {
            listarProdutosDisponiveis();

            System.out.println("\n1 - Adicionar produto");
            System.out.println("2 - Finalizar seleção");
            System.out.println("0 - Cancelar venda");

            // Os erros são tratados aqui para um engano não derrubar o carrinho.
            try {
                opcao = lerInteiro("\nEscolha uma opção: ");

                switch (opcao) {
                    case 1 -> adicionarProduto(itens);
                    case 2 -> {
                        exibirCarrinho(itens);
                        // Se o pagamento falhar, a venda continua aberta com o mesmo carrinho.
                        encerrada = itens.isEmpty() || realizarPagamento(itens);
                    }
                    case 0 -> System.out.println("\nVenda cancelada.");
                    default -> System.out.println("\nOpção inválida.");
                }

            } catch (NumberFormatException erro) {
                System.out.println("\nDigite somente números.");
            } catch (SQLException | IllegalArgumentException erro) {
                System.out.println("\nNão foi possível concluir a operação.");
                System.out.println("Motivo: " + erro.getMessage());
            }
        }
    }

    private void listarProdutosDisponiveis() throws SQLException {
        System.out.println("\n========== PRODUTOS DISPONÍVEIS ==========");

        boolean encontrou = false;

        for (Produto produto : produtoServico.listarProdutos()) {
            if (produto.getQuantidadeEstoqueMilesimos() > 0) {
                System.out.println("ID: " + produto.getId()
                        + " | Produto: " + produto.getNome()
                        + " | Preço: " + dinheiro(produto.getPrecoVendaCentavos())
                        + " | Estoque: " + quantidade(produto.getQuantidadeEstoqueMilesimos()));
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum produto com estoque disponível.");
        }
    }

    private void adicionarProduto(List<ItemVenda> itens) throws SQLException {
        int produtoId = lerInteiro("\nDigite o ID do produto: ");
        long quantidade = lerQuantidade("Digite a quantidade: ");

        vendaServico.adicionarProduto(itens, produtoId, quantidade);

        System.out.println("\nProduto adicionado ao carrinho!");
        exibirCarrinho(itens);
    }

    private void exibirCarrinho(List<ItemVenda> itens) {
        System.out.println("\n========== CARRINHO ==========");

        if (itens.isEmpty()) {
            System.out.println("Nenhum produto adicionado.");
            return;
        }

        for (ItemVenda item : itens) {
            System.out.println("\nProduto: " + item.getNomeProduto());
            System.out.println("Quantidade: " + quantidade(item.getQuantidadeMilesimos()));
            System.out.println("Preço unitário: " + dinheiro(item.getPrecoUnitarioCentavos()));
            System.out.println("Subtotal: " + dinheiro(item.getSubtotalCentavos()));
        }

        System.out.println("\n------------------------------");
        System.out.println("TOTAL: " + dinheiro(vendaServico.calcularTotal(itens)));
        System.out.println("==============================");
    }

    // Retorna true se a venda foi finalizada.
    private boolean realizarPagamento(List<ItemVenda> itens) throws SQLException {
        long total = vendaServico.calcularTotal(itens);

        System.out.println("\n=============================================");
        System.out.println("                 PAGAMENTO");
        System.out.println("=============================================");
        System.out.println("Total da compra: " + dinheiro(total) + "\n");

        for (int i = 0; i < formas.length; i++) {
            System.out.println((i + 1) + " - " + formas[i].getNome());
        }

        int opcao = lerInteiro("\nEscolha a forma de pagamento: ");
        if (opcao < 1 || opcao > formas.length) {
            System.out.println("\nForma de pagamento inválida.");
            return false;
        }

        // Aqui está o polimorfismo: o código não sabe qual é a forma escolhida,
        // cada uma responde do seu jeito às mesmas perguntas.
        FormaPagamento forma = formas[opcao - 1];
        long valorRecebido = forma.pedeValorRecebido() ? lerDinheiro("Valor recebido: R$ ") : total;

        Venda venda = vendaServico.prepararPagamento(itens, forma, valorRecebido);
        vendaServico.finalizarVenda(itens, venda);

        System.out.println("\n=============================================");
        System.out.println("              VENDA FINALIZADA");
        System.out.println("=============================================");
        System.out.println("Número da venda: " + venda.getId());
        System.out.println("Total: " + dinheiro(venda.getTotalCentavos()));
        System.out.println("Pagamento: " + venda.getFormaPagamento());
        System.out.println("Valor recebido: " + dinheiro(venda.getValorRecebidoCentavos()));
        System.out.println("Troco: " + dinheiro(venda.getTrocoCentavos()));
        System.out.println("=============================================");

        itens.clear();
        return true;
    }
}
