package br.com.mercadosys.pagamentos;

// Classe-mãe das formas de pagamento. O comportamento padrão (PIX e cartão)
// é o cliente pagar o valor exato; o dinheiro sobrescreve essa regra.
public abstract class FormaPagamento {

    private final String nome;

    protected FormaPagamento(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    public boolean pedeValorRecebido() { return false; }

    public long calcularTroco(long total, long valorRecebido) {
        if (valorRecebido != total) {
            throw new IllegalArgumentException("Para PIX ou cartão, informe o valor exato da venda.");
        }
        return 0;
    }
}
