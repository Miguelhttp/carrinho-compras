package com.carrinho.frete;

import com.carrinho.dominio.Carrinho;

/**
 * Strategy: define o contrato de cálculo de frete.
 * Cada implementação encapsula uma regra de cobrança e pode ser
 * trocada em tempo de execução sem alterar a classe {@code Carrinho}.
 */
public interface FreteStrategy {

    double calcular(Carrinho carrinho);
}
