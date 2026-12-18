package br.com.mercadosys.modelos;

public class Venda extends Entidade {

    private long totalCentavos;
    private String formaPagamento;
    private long valorRecebidoCentavos;
    private long trocoCentavos;
    private String situacao = "FINALIZADA";
    private String dataCriacao;

    public Venda(long totalCentavos, String formaPagamento, long valorRecebidoCentavos, long trocoCentavos) {
        this.totalCentavos = totalCentavos;
        this.formaPagamento = formaPagamento;
        this.valorRecebidoCentavos = valorRecebidoCentavos;
        this.trocoCentavos = trocoCentavos;
    }

    public long getTotalCentavos() { return totalCentavos; }

    public String getFormaPagamento() { return formaPagamento; }

    public long getValorRecebidoCentavos() { return valorRecebidoCentavos; }

    public long getTrocoCentavos() { return trocoCentavos; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public String getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(String dataCriacao) { this.dataCriacao = dataCriacao; }
}
