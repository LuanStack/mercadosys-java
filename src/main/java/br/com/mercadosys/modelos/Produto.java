package br.com.mercadosys.modelos;

public class Produto {

    private int id;
    private int categoriaId;
    private String nome;
    private String codigoBarras;
    private String descricao;
    private long precoCustoCentavos;
    private long precoVendaCentavos;
    private long quantidadeEstoqueMilesimos;
    private long estoqueMinimoMilesimos;
    private boolean ativo = true;

    public Produto() {
    }

    public Produto(int categoriaId, String nome, long precoCustoCentavos, long precoVendaCentavos) {
        this.categoriaId = categoriaId;
        this.nome = nome;
        this.precoCustoCentavos = precoCustoCentavos;
        this.precoVendaCentavos = precoVendaCentavos;
        this.ativo = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public long getPrecoCustoCentavos() {
        return precoCustoCentavos;
    }

    public void setPrecoCustoCentavos(long precoCustoCentavos) {
        this.precoCustoCentavos = precoCustoCentavos;
    }

    public long getPrecoVendaCentavos() {
        return precoVendaCentavos;
    }

    public void setPrecoVendaCentavos(long precoVendaCentavos) {
        this.precoVendaCentavos = precoVendaCentavos;
    }

    public long getQuantidadeEstoqueMilesimos() {
        return quantidadeEstoqueMilesimos;
    }

    public void setQuantidadeEstoqueMilesimos(long quantidadeEstoqueMilesimos) {
        this.quantidadeEstoqueMilesimos = quantidadeEstoqueMilesimos;
    }

    public long getEstoqueMinimoMilesimos() {
        return estoqueMinimoMilesimos;
    }

    public void setEstoqueMinimoMilesimos(long estoqueMinimoMilesimos) {
        this.estoqueMinimoMilesimos = estoqueMinimoMilesimos;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}