package listasArrays.model;

import java.math.BigDecimal;

public enum Batata {
    PEQUENA("Pequena", new BigDecimal("5.00")),
    MEDIA("Média", new BigDecimal("7.00")),
    GRANDE("Grande", new BigDecimal("9.00"));

    private final String nome;
    private final BigDecimal preco;

    Batata(String nome, BigDecimal preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " (R$ " + preco + ")";
    }
}
