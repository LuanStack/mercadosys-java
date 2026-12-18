package br.com.mercadosys.modelos;

public class Produto extends Entidade {

    private int categoriaId;
    private String nome;
    private String codigoBarras;
    private String descricao;
    private long precoCustoCentavos;
    private long precoVendaCentavos;
    private long quantidadeEstoqueMilesimos;
    private long estoqueMinimoMilesimos;
    private boolean ativo = true;

    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public long getPrecoCustoCentavos() { return precoCustoCentavos; }
    public void setPrecoCustoCentavos(long valor) { this.precoCustoCentavos = valor; }

    public long getPrecoVendaCentavos() { return precoVendaCentavos; }
    public void setPrecoVendaCentavos(long valor) { this.precoVendaCentavos = valor; }

    public long getQuantidadeEstoqueMilesimos() { return quantidadeEstoqueMilesimos; }
    public void setQuantidadeEstoqueMilesimos(long valor) { this.quantidadeEstoqueMilesimos = valor; }

    public long getEstoqueMinimoMilesimos() { return estoqueMinimoMilesimos; }
    public void setEstoqueMinimoMilesimos(long valor) { this.estoqueMinimoMilesimos = valor; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
