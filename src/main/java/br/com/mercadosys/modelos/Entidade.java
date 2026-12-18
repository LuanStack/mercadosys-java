package br.com.mercadosys.modelos;

// Classe-mãe: tudo que é salvo no banco possui um id.
public abstract class Entidade {

    private int id;

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }
}
