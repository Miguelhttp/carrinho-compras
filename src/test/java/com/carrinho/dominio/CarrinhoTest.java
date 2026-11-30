package com.carrinho.dominio;

import com.carrinho.cupom.CupomPercentual;
import com.carrinho.cupom.CupomValorFixo;
import com.carrinho.frete.FreteFactory;
import com.carrinho.frete.TipoFrete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CarrinhoTest {

    private static Produto produto(String id, double preco, double pesoKg) {
        return new Produto(id, "Produto " + id, preco, pesoKg);
    }

    @Test
    void adicionarItemSomaAQuantidadeQuandoOProdutoJaExiste() {
        Carrinho carrinho = new Carrinho();
        Produto produto = produto("P1", 10.00, 0.5);

        carrinho.adicionarItem(produto, 1);
        carrinho.adicionarItem(produto, 2);

        assertEquals(1, carrinho.getItens().size());
        assertEquals(3, carrinho.getItens().get(0).getQuantidade());
        assertEquals(30.00, carrinho.calcularSubtotal(), 0.0001);
    }

    @Test
    void removerItemRetiraOProdutoDoCarrinho() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);
        carrinho.adicionarItem(produto("P2", 20.00, 1.0), 1);

        carrinho.removerItem("P1");

        assertEquals(1, carrinho.getItens().size());
        assertEquals("P2", carrinho.getItens().get(0).getProduto().getId());
        assertEquals(20.00, carrinho.calcularSubtotal(), 0.0001);
    }

    @Test
    void alterarQuantidadeAtualizaOItem() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);

        carrinho.alterarQuantidade("P1", 4);

        assertEquals(4, carrinho.getItens().get(0).getQuantidade());
        assertEquals(40.00, carrinho.calcularSubtotal(), 0.0001);
    }

    @Test
    void calculaSubtotalEPesoTotal() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 2);
        carrinho.adicionarItem(produto("P2", 5.00, 1.5), 1);

        assertEquals(25.00, carrinho.calcularSubtotal(), 0.0001);
        assertEquals(2.5, carrinho.getPesoTotal(), 0.0001);
    }

    @Test
    void semCupomODescontoEhZero() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.PAC));

        assertEquals(0.00, carrinho.calcularDesconto(), 0.0001);
    }

    @Test
    void calcularFreteSemFreteDefinidoLancaExcecao() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);

        assertThrows(IllegalStateException.class, carrinho::calcularFrete);
    }

    @Test
    void calcularTotalSomaOFreteESubtraiODesconto() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 100.00, 1.0), 1);
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.PAC)); // 15,00 + 2,00 = 17,00
        carrinho.aplicarCupom(new CupomPercentual("CUPOM10", 10)); // 10,00

        assertEquals(107.00, carrinho.calcularTotal(), 0.0001);
    }

    @Test
    void trocarOFreteEmTempoDeExecucaoAlteraOTotal() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 100.00, 1.0), 1);

        carrinho.definirFrete(FreteFactory.criar(TipoFrete.PAC));
        assertEquals(117.00, carrinho.calcularTotal(), 0.0001);

        carrinho.definirFrete(FreteFactory.criar(TipoFrete.SEDEX));
        assertEquals(128.50, carrinho.calcularTotal(), 0.0001);
    }

    @Test
    void totalNuncaFicaNegativo() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 1.0), 1);
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.GRATIS));
        carrinho.aplicarCupom(new CupomValorFixo("FIXO100", 100.00));

        assertEquals(0.00, carrinho.calcularTotal(), 0.0001);
    }

    @Test
    void getItensEhNaoModificavel() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);

        assertThrows(UnsupportedOperationException.class,
                () -> carrinho.getItens().add(new ItemCarrinho(produto("P2", 5.00, 0.2), 1)));
    }

    @Test
    void validaQuantidadeMenorOuIgualAZero() {
        Carrinho carrinho = new Carrinho();
        Produto produto = produto("P1", 10.00, 0.5);

        assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, 0));
        assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, -1));
        assertThrows(IllegalArgumentException.class, () -> new ItemCarrinho(produto, 0));
    }

    @Test
    void validaPrecoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("P1", "Produto", -0.01, 1.0));
    }

    @Test
    void validaProdutoInexistenteEmRemoverEAlterar() {
        Carrinho carrinho = new Carrinho();

        assertThrows(IllegalArgumentException.class, () -> carrinho.removerItem("NAO_EXISTE"));
        assertThrows(IllegalArgumentException.class, () -> carrinho.alterarQuantidade("NAO_EXISTE", 2));
    }

    @Test
    void validaQuantidadeInvalidaAoAlterar() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(produto("P1", 10.00, 0.5), 1);

        assertThrows(IllegalArgumentException.class, () -> carrinho.alterarQuantidade("P1", 0));
    }
}
