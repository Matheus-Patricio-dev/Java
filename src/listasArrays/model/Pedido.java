package listasArrays.model;

import java.math.BigDecimal;

public class Pedido {

    private Hamburguer hamburguer;
    private Batata batata;
    private Refri refri;

    // Construtor da classe
    public Pedido(Hamburguer hamburguer, Batata batata, Refri refri) {
         this.hamburguer = hamburguer;
         this.batata = batata;
         this.refri = refri;
    }
    // Getters e Setters
    public Hamburguer getHamburguer() {
        return hamburguer;
    }

    public void setHamburguer(Hamburguer hamburguer) {
        this.hamburguer = hamburguer;
    }

    public Batata getBatata() {
        return batata;
    }

    public void setBatata(Batata batata) {
        this.batata = batata;
    }

    public Refri getRefri() {
        return refri;
    }

    public void setRefri(Refri refri) {
        this.refri = refri;
    }

    // calcula o valor total de todos os produtos
    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        if (hamburguer != null) total = total.add(hamburguer.getPreco());
        if (batata != null) total = total.add(batata.getPreco());
        if (refri != null) total = total.add(refri.getPreco());
        return total;
    }

    @Override
    public String toString() {
        return "Pedido: " +
                (hamburguer != null ? hamburguer : "") + ", " +
                (batata != null ? batata : "") + ", " +
                (refri != null ? refri : "") +
                " | Total: R$ " + calcularTotal();
    }

}
