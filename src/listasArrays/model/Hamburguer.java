package listasArrays.model;

import java.math.BigDecimal;

public enum Hamburguer {
    SIMPLES("Simples", new BigDecimal("10.00")),
    DUPLO("Duplo", new BigDecimal("15.00")),
    ESPECIAL("Especial", new BigDecimal("20.00"));

    // --- Atributos ---
    private final String nome;
    private final BigDecimal preco;

    // --- Construtor ---
    Hamburguer(String nome, BigDecimal preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // --- Getters ---
    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    // --- toString() opcional ---
    @Override
    public String toString() {
        return nome + " (R$ " + preco + ")";
    }

}
