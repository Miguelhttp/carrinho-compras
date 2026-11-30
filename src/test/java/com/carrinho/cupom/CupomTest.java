package com.carrinho.cupom;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CupomTest {

    @Test
    void percentualCalculaSobreOSubtotal() {
        Cupom cupom = new CupomPercentual("CUPOM10", 10);
        assertEquals(20.00, cupom.calcularDesconto(200.00), 0.0001);
    }

    @Test
    void percentualAceitaOsLimitesDeZeroECem() {
        assertEquals(0.00, new CupomPercentual("ZERO", 0).calcularDesconto(150.00), 0.0001);
        assertEquals(150.00, new CupomPercentual("CEM", 100).calcularDesconto(150.00), 0.0001);
    }

    @Test
    void percentualForaDoIntervaloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new CupomPercentual("NEGATIVO", -1));
        assertThrows(IllegalArgumentException.class, () -> new CupomPercentual("ACIMA", 101));
    }

    @Test
    void valorFixoDescontaOValorInformado() {
        assertEquals(20.00, new CupomValorFixo("FIXO20", 20.00).calcularDesconto(100.00), 0.0001);
    }

    @Test
    void valorFixoNuncaExcedeOSubtotal() {
        assertEquals(100.00, new CupomValorFixo("FIXO150", 150.00).calcularDesconto(100.00), 0.0001);
    }

    @Test
    void valorFixoNegativoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new CupomValorFixo("NEGATIVO", -10.00));
    }

    @Test
    void cupomMantemOCodigoInformado() {
        assertEquals("CUPOM10", new CupomPercentual("CUPOM10", 10).getCodigo());
        assertEquals("FIXO20", new CupomValorFixo("FIXO20", 20.00).getCodigo());
    }
}
