package listasArrays.model;

import java.math.BigDecimal;

public class Pagamento {

    private FormaDePagamento formaDePagamento;
    private BigDecimal valor;

    //construtor da classe pagamento
    public Pagamento(FormaDePagamento formaDePagamento, BigDecimal valor) {
        this.formaDePagamento = formaDePagamento;
        this.valor = valor;
    }
    public FormaDePagamento getForma() {
        return formaDePagamento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Forma de pagamento: " + formaDePagamento + " | Valor: R$ " + valor;
    }


}
