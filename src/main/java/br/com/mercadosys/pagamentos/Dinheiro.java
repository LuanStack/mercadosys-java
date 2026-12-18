package br.com.mercadosys.pagamentos;

public class Dinheiro extends FormaPagamento {

    public Dinheiro() { super("DINHEIRO"); }

    @Override
    public boolean pedeValorRecebido() { return true; }

    @Override
    public long calcularTroco(long total, long valorRecebido) {
        if (valorRecebido < total) {
            throw new IllegalArgumentException("O valor recebido é insuficiente.");
        }
        return valorRecebido - total;
    }
}
