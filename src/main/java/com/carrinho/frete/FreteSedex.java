package com.carrinho.frete;

import com.carrinho.dominio.Carrinho;

public final class FreteSedex implements FreteStrategy {

    @Override
    public double calcular(Carrinho carrinho) {
        return 25.00 + 3.50 * carrinho.getPesoTotal();
    }
}
