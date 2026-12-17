
package br.com.mercadosys;

import br.com.mercadosys.banco.InicializadorBanco;
import br.com.mercadosys.visoes.CategoriaVisao;
import br.com.mercadosys.visoes.ProdutoVisao;
import br.com.mercadosys.visoes.EstoqueVisao;
import br.com.mercadosys.visoes.VendaVisao;
import br.com.mercadosys.visoes.HistoricoVendaVisao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class MercadoSys {

    private static final Scanner ENTRADA = new Scanner(System.in);

    private static final CategoriaVisao VISAO_CATEGORIAS =
            new CategoriaVisao(ENTRADA);

    private static final ProdutoVisao VISAO_PRODUTOS =
            new ProdutoVisao(ENTRADA);

    private static final EstoqueVisao VISAO_ESTOQUE =
            new EstoqueVisao(ENTRADA);

    private static final VendaVisao VISAO_VENDAS =
            new VendaVisao(ENTRADA);

    private static final HistoricoVendaVisao VISAO_HISTORICO =
            new HistoricoVendaVisao(ENTRADA);

    public static void main(String[] args) {

        try {
            InicializadorBanco.inicializar();
            executar();

        } catch (SQLException | IOException erro) {
            System.out.println("\nErro ao executar o MercadoSys.");
            System.out.println("Detalhes: " + erro.getMessage());
        }
    }

    private static void executar() {

        int opcao;

        do {
            System.out.println("\n=============================================");
            System.out.println("                 MERCADOSYS");
            System.out.println("=============================================");

            System.out.println("\n1 - Gerenciar categorias");
            System.out.println("2 - Gerenciar produtos");
            System.out.println("3 - Gerenciar estoque");
            System.out.println("4 - Frente de caixa");
            System.out.println("5 - Histórico de vendas");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(ENTRADA.nextLine());

                switch (opcao) {

                    case 1 -> VISAO_CATEGORIAS.exibirMenu();

                    case 2 -> VISAO_PRODUTOS.exibirMenu();

                    case 3 -> VISAO_ESTOQUE.exibirMenu();

                    case 4 -> VISAO_VENDAS.exibirMenu();

                    case 5 -> VISAO_HISTORICO.exibirMenu();

                    case 0 -> System.out.println(
                            "\nEncerrando o MercadoSys..."
                    );

                    default -> System.out.println(
                            "\nOpção inválida. Tente novamente."
                    );
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("\nDigite somente números.");
            }

        } while (opcao != 0);
    }
}
