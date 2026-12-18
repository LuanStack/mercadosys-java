package br.com.mercadosys.modelos;

public class MovimentacaoEstoque extends Entidade {

    private int produtoId;
    private String tipo;
    private long quantidadeMilesimos;
    private String descricao;
    private String dataCriacao;

    public MovimentacaoEstoque(int produtoId, String tipo, long quantidadeMilesimos, String descricao) {
        this.produtoId = produtoId;
        this.tipo = tipo;
        this.quantidadeMilesimos = quantidadeMilesimos;
        this.descricao = descricao;
    }

    public int getProdutoId() { return produtoId; }

    public String getTipo() { return tipo; }

    public long getQuantidadeMilesimos() { return quantidadeMilesimos; }

    public String getDescricao() { return descricao; }

    public String getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(String dataCriacao) { this.dataCriacao = dataCriacao; }
}
