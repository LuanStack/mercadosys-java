package br.com.mercadosys.modelos;

public class Venda {

    private int id;
    private long totalCentavos;
    private String formaPagamento;
    private long valorRecebidoCentavos;
    private long trocoCentavos;
    private String situacao;
    private String dataCriacao;

    public Venda() {
    }

    public Venda(
            long totalCentavos,
            String formaPagamento,
            long valorRecebidoCentavos,
            long trocoCentavos
    ) {
        this.totalCentavos = totalCentavos;
        this.formaPagamento = formaPagamento;
        this.valorRecebidoCentavos = valorRecebidoCentavos;
        this.trocoCentavos = trocoCentavos;
        this.situacao = "FINALIZADA";
    }

    public Venda(
            int id,
            long totalCentavos,
            String formaPagamento,
            long valorRecebidoCentavos,
            long trocoCentavos,
            String situacao,
            String dataCriacao
    ) {
        this.id = id;
        this.totalCentavos = totalCentavos;
        this.formaPagamento = formaPagamento;
        this.valorRecebidoCentavos = valorRecebidoCentavos;
        this.trocoCentavos = trocoCentavos;
        this.situacao = situacao;
        this.dataCriacao = dataCriacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getTotalCentavos() {
        return totalCentavos;
    }

    public void setTotalCentavos(long totalCentavos) {
        this.totalCentavos = totalCentavos;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public long getValorRecebidoCentavos() {
        return valorRecebidoCentavos;
    }

    public void setValorRecebidoCentavos(long valorRecebidoCentavos) {
        this.valorRecebidoCentavos = valorRecebidoCentavos;
    }

    public long getTrocoCentavos() {
        return trocoCentavos;
    }

    public void setTrocoCentavos(long trocoCentavos) {
        this.trocoCentavos = trocoCentavos;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}