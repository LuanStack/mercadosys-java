package br.com.mercadosys;

import br.com.mercadosys.banco.Conexao;
import br.com.mercadosys.visoes.CategoriaVisao;
import br.com.mercadosys.visoes.EstoqueVisao;
import br.com.mercadosys.visoes.HistoricoVendaVisao;
import br.com.mercadosys.visoes.MenuVisao;
import br.com.mercadosys.visoes.ProdutoVisao;
import br.com.mercadosys.visoes.VendaVisao;

import java.sql.SQLException;
import java.util.Scanner;

// O menu principal também é um MenuVisao: cada opção abre outro MenuVisao.
public class MercadoSys extends MenuVisao {

    private final MenuVisao[] telas;

    public MercadoSys(Scanner entrada) {
        super(entrada);
        telas = new MenuVisao[] {
                new CategoriaVisao(entrada),
                new ProdutoVisao(entrada),
                new EstoqueVisao(entrada),
                new VendaVisao(entrada),
                new HistoricoVendaVisao(entrada)
        };
    }

    @Override
    protected String titulo() { return "MERCADOSYS"; }

    @Override
    protected String[] opcoes() {
        return new String[] {"Gerenciar categorias", "Gerenciar produtos", "Gerenciar estoque",
                "Frente de caixa", "Histórico de vendas"};
    }

    @Override
    protected String rotuloSaida() { return "Sair"; }

    @Override
    protected void executar(int opcao) {
        telas[opcao - 1].exibirMenu();
    }

    public static void main(String[] args) {
        try {
            Conexao.obterConexao().close(); // só testa se o MySQL está acessível
            System.out.println("Conectado ao MySQL com sucesso!");

        } catch (SQLException erro) {
            System.out.println("\nNão foi possível conectar ao banco de dados.");
            System.out.println("Verifique se o MySQL do XAMPP está ligado e se o banco 'mercadosys' foi importado.");
            System.out.println("Detalhes: " + erro.getMessage());
            return;
        }

        new MercadoSys(new Scanner(System.in)).exibirMenu();
        System.out.println("\nEncerrando o MercadoSys...");
    }
}
