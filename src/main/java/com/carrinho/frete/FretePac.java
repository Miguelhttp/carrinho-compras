package com.carrinho.frete;

import com.carrinho.dominio.Carrinho;

public final class FretePac implements FreteStrategy {

    @Override
    public double calcular(Carrinho carrinho) {
        return 15.00 + 2.00 * carrinho.getPesoTotal();
    }
}
