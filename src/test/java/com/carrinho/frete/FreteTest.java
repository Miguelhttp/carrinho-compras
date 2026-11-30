package com.carrinho.frete;

import com.carrinho.dominio.Carrinho;
import com.carrinho.dominio.Produto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class FreteTest {

    private static Carrinho carrinhoComPeso(double pesoKg) {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(new Produto("P1", "Produto", 10.00, pesoKg), 1);
        return carrinho;
    }

    @Test
    void pacCobra15Mais2PorQuilo() {
        assertEquals(20.20, new FretePac().calcular(carrinhoComPeso(2.6)), 0.0001);
    }

    @Test
    void sedexCobra25Mais3e50PorQuilo() {
        assertEquals(34.10, new FreteSedex().calcular(carrinhoComPeso(2.6)), 0.0001);
    }

    @Test
    void retiradaNaLojaNaoCobraFrete() {
        assertEquals(0.00, new RetiradaNaLoja().calcular(carrinhoComPeso(5.0)), 0.0001);
    }

    @Test
    void freteGratisNaoCobraFrete() {
        assertEquals(0.00, new FreteGratis().calcular(carrinhoComPeso(5.0)), 0.0001);
    }

    @Test
    void carrinhoVazioPagaSomenteOTaxaBase() {
        assertEquals(15.00, new FretePac().calcular(new Carrinho()), 0.0001);
        assertEquals(25.00, new FreteSedex().calcular(new Carrinho()), 0.0001);
    }

    @Test
    void factoryCriaAEstrategiaCorretaParaCadaTipo() {
        assertInstanceOf(FretePac.class, FreteFactory.criar(TipoFrete.PAC));
        assertInstanceOf(FreteSedex.class, FreteFactory.criar(TipoFrete.SEDEX));
        assertInstanceOf(RetiradaNaLoja.class, FreteFactory.criar(TipoFrete.RETIRADA_NA_LOJA));
        assertInstanceOf(FreteGratis.class, FreteFactory.criar(TipoFrete.GRATIS));
    }
}
