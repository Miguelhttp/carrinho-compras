package com.carrinho.cupom;

/**
 * Define o contrato de cálculo de desconto: cada cupom concreto
 * implementa sua própria regra, aplicada sobre o subtotal do carrinho.
 */
public abstract class Cupom {

    private final String codigo;

    protected Cupom(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public abstract double calcularDesconto(double subtotal);
}
