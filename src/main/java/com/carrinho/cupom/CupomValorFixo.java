package com.carrinho.cupom;

public final class CupomValorFixo extends Cupom {

    private final double valor;

    public CupomValorFixo(String codigo, double valor) {
        super(codigo);
        if (valor < 0) {
            throw new IllegalArgumentException("O valor do desconto não pode ser negativo: " + valor);
        }
        this.valor = valor;
    }

    @Override
    public double calcularDesconto(double subtotal) {
        return Math.min(valor, subtotal);
    }
}
