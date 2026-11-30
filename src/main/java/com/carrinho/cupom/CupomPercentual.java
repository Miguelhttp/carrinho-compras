package com.carrinho.cupom;

public final class CupomPercentual extends Cupom {

    private final double percentual;

    public CupomPercentual(String codigo, double percentual) {
        super(codigo);
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("O percentual deve estar entre 0 e 100: " + percentual);
        }
        this.percentual = percentual;
    }

    @Override
    public double calcularDesconto(double subtotal) {
        return subtotal * percentual / 100;
    }
}
