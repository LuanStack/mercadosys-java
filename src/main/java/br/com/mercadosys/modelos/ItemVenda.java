package br.com.mercadosys.modelos;

public class ItemVenda extends Entidade {

    private int produtoId;
    private String nomeProduto;
    private long quantidadeMilesimos;
    private long precoUnitarioCentavos;

    public ItemVenda(int produtoId, String nomeProduto, long quantidadeMilesimos, long precoUnitarioCentavos) {
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidadeMilesimos = quantidadeMilesimos;
        this.precoUnitarioCentavos = precoUnitarioCentavos;
    }

    public int getProdutoId() { return produtoId; }

    public String getNomeProduto() { return nomeProduto; }

    public long getQuantidadeMilesimos() { return quantidadeMilesimos; }

    public long getPrecoUnitarioCentavos() { return precoUnitarioCentavos; }

    // O subtotal é sempre calculado: não precisa ser guardado em um campo.
    public long getSubtotalCentavos() {
        return Math.round((precoUnitarioCentavos * quantidadeMilesimos) / 1000.0);
    }
}
