package br.com.mercadosys.modelos;

public class ItemVenda {

    private int id;
    private int vendaId;
    private int produtoId;
    private String nomeProduto;
    private long quantidadeMilesimos;
    private long precoUnitarioCentavos;
    private long subtotalCentavos;

    public ItemVenda() {
    }

    public ItemVenda(
            int produtoId,
            String nomeProduto,
            long quantidadeMilesimos,
            long precoUnitarioCentavos,
            long subtotalCentavos
    ) {
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidadeMilesimos = quantidadeMilesimos;
        this.precoUnitarioCentavos = precoUnitarioCentavos;
        this.subtotalCentavos = subtotalCentavos;
    }

    public ItemVenda(
            int id,
            int vendaId,
            int produtoId,
            String nomeProduto,
            long quantidadeMilesimos,
            long precoUnitarioCentavos,
            long subtotalCentavos
    ) {
        this.id = id;
        this.vendaId = vendaId;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidadeMilesimos = quantidadeMilesimos;
        this.precoUnitarioCentavos = precoUnitarioCentavos;
        this.subtotalCentavos = subtotalCentavos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVendaId() {
        return vendaId;
    }

    public void setVendaId(int vendaId) {
        this.vendaId = vendaId;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(int produtoId) {
        this.produtoId = produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public long getQuantidadeMilesimos() {
        return quantidadeMilesimos;
    }

    public void setQuantidadeMilesimos(long quantidadeMilesimos) {
        this.quantidadeMilesimos = quantidadeMilesimos;
    }

    public long getPrecoUnitarioCentavos() {
        return precoUnitarioCentavos;
    }

    public void setPrecoUnitarioCentavos(long precoUnitarioCentavos) {
        this.precoUnitarioCentavos = precoUnitarioCentavos;
    }

    public long getSubtotalCentavos() {
        return subtotalCentavos;
    }

    public void setSubtotalCentavos(long subtotalCentavos) {
        this.subtotalCentavos = subtotalCentavos;
    }
}