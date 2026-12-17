package br.com.mercadosys.modelos;

public class MovimentacaoEstoque {

    private int id;
    private int produtoId;
    private String tipo;
    private long quantidadeMilesimos;
    private String descricao;
    private String dataCriacao;

    public MovimentacaoEstoque() {
    }

    public MovimentacaoEstoque(int produtoId, String tipo, long quantidadeMilesimos, String descricao) {
        this.produtoId = produtoId;
        this.tipo = tipo;
        this.quantidadeMilesimos = quantidadeMilesimos;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(int produtoId) {
        this.produtoId = produtoId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public long getQuantidadeMilesimos() {
        return quantidadeMilesimos;
    }

    public void setQuantidadeMilesimos(long quantidadeMilesimos) {
        this.quantidadeMilesimos = quantidadeMilesimos;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}