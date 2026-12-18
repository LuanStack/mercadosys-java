package br.com.mercadosys.modelos;

public class Categoria extends Entidade {

    private String nome;
    private String descricao;

    public Categoria(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }

    public String getDescricao() { return descricao; }
}
