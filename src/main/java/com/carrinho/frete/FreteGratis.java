package com.carrinho.frete;

import com.carrinho.dominio.Carrinho;

public final class FreteGratis implements FreteStrategy {

    @Override
    public double calcular(Carrinho carrinho) {
        return 0.00;
    }
}
