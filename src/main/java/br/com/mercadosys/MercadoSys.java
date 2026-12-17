
package br.com.mercadosys;

import br.com.mercadosys.banco.InicializadorBanco;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class MercadoSys {

    private static final Scanner ENTRADA = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            InicializadorBanco.inicializar();
            executar();

        } catch (SQLException | IOException erro) {
            System.out.println("\nErro ao inicializar o MercadoSys.");
            System.out.println("Detalhes: " + erro.getMessage());
        }
    }

    private static void executar() {

        int opcao;

        do {
            System.out.println("\n=============================================");
            System.out.println("                 MERCADOSYS");
            System.out.println("          SISTEMA DE GERENCIAMENTO");
            System.out.println("=============================================");

            System.out.println("\n1 - Gerenciar categorias");
            System.out.println("2 - Gerenciar produtos");
            System.out.println("3 - Controle de estoque");
            System.out.println("4 - Frente de caixa");
            System.out.println("5 - Histórico de vendas");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(ENTRADA.nextLine());

                switch (opcao) {
                    case 1 ->
                        System.out.println("Módulo de categorias em desenvolvimento.");

                    case 2 ->
                        System.out.println("Módulo de produtos em desenvolvimento.");

                    case 3 ->
                        System.out.println("Módulo de estoque em desenvolvimento.");

                    case 4 ->
                        System.out.println("Frente de caixa em desenvolvimento.");

                    case 5 ->
                        System.out.println("Histórico de vendas em desenvolvimento.");

                    case 0 ->
                        System.out.println("Encerrando o MercadoSys. Até logo!");

                    default ->
                        System.out.println("Opção inválida. Tente novamente.");
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("Digite somente números.");
            }

        } while (opcao != 0);
    }
}
