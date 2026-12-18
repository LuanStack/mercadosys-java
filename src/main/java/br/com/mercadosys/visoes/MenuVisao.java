package br.com.mercadosys.visoes;

import java.sql.SQLException;
import java.util.Locale;
import java.util.Scanner;

// Classe-mãe de todas as telas. Ela monta o menu, lê a opção e trata os erros;
// cada tela filha só informa o título, as opções e o que fazer em cada uma.
public abstract class MenuVisao {

    protected static final String LINHA = "---------------------------------------------";

    protected final Scanner entrada;

    protected MenuVisao(Scanner entrada) {
        this.entrada = entrada;
    }

    protected abstract String titulo();

    protected abstract String[] opcoes();

    protected abstract void executar(int opcao) throws SQLException;

    protected String rotuloSaida() {
        return "Voltar ao menu principal";
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            String[] opcoes = opcoes();

            System.out.println("\n=============================================");
            System.out.println(" ".repeat((45 - titulo().length()) / 2) + titulo());
            System.out.println("=============================================");

            for (int i = 0; i < opcoes.length; i++) {
                System.out.println((i + 1) + " - " + opcoes[i]);
            }
            System.out.println("0 - " + rotuloSaida());

            try {
                opcao = lerInteiro("\nEscolha uma opção: ");

                if (opcao < 0 || opcao > opcoes.length) {
                    System.out.println("Opção inválida. Tente novamente.");
                } else if (opcao > 0) {
                    executar(opcao);
                }

            } catch (NumberFormatException erro) {
                System.out.println("Digite somente números.");
            } catch (SQLException erro) {
                System.out.println("Erro ao acessar o banco de dados: " + erro.getMessage());
            } catch (IllegalArgumentException erro) {
                System.out.println("\n" + erro.getMessage());
            }
        }
    }

    // ----- leitura de dados -----

    protected String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return entrada.nextLine();
    }

    protected int lerInteiro(String pergunta) {
        return Integer.parseInt(lerTexto(pergunta).trim());
    }

    // Valor em reais (5,50) vira centavos (550).
    protected long lerDinheiro(String pergunta) {
        return lerNumero(pergunta, 100);
    }

    // Quantidade (1,5) vira milésimos (1500).
    protected long lerQuantidade(String pergunta) {
        return lerNumero(pergunta, 1000);
    }

    private long lerNumero(String pergunta, int fator) {
        double numero = Double.parseDouble(lerTexto(pergunta).trim().replace(",", "."));

        if (!Double.isFinite(numero) || numero < 0) {
            throw new IllegalArgumentException("Informe um valor válido.");
        }

        return Math.round(numero * fator);
    }

    // ----- formatação -----

    protected static String dinheiro(long centavos) {
        return String.format(Locale.US, "R$ %d,%02d", centavos / 100, centavos % 100);
    }

    protected static String quantidade(long milesimos) {
        return String.format(Locale.US, "%d,%03d", milesimos / 1000, milesimos % 1000);
    }
}
