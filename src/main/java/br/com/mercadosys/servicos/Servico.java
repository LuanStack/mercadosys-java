package br.com.mercadosys.servicos;

// Classe-mãe dos serviços: ferramentas de validação usadas por todos.
public abstract class Servico {

    // Lança erro com a mensagem se a condição não for verdadeira.
    protected void validar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    // Remove espaços; texto vazio vira null.
    protected String limparTexto(String texto) {
        return (texto == null || texto.isBlank()) ? null : texto.trim();
    }
}
