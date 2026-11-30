package com.carrinho;

import com.carrinho.cupom.CupomPercentual;
import com.carrinho.cupom.CupomValorFixo;
import com.carrinho.dominio.Carrinho;
import com.carrinho.dominio.Produto;
import com.carrinho.frete.FreteFactory;
import com.carrinho.frete.TipoFrete;

import java.util.Locale;

public class Main {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        Produto camiseta = new Produto("P1", "Camiseta", 59.90, 0.3);
        Produto tenis = new Produto("P2", "Tênis", 199.90, 0.8);
        Produto mochila = new Produto("P3", "Mochila", 149.90, 1.2);

        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(camiseta, 2);
        carrinho.adicionarItem(tenis, 1);
        carrinho.adicionarItem(mochila, 1);

        // Passo 1: frete PAC calculado pela estratégia escolhida na Factory.
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.PAC));
        carrinho.aplicarCupom(new CupomPercentual("CUPOM10", 10));
        imprimirResumo("Passo 1: PAC + cupom de 10%", carrinho);

        // Passo 2: mesma instância de Carrinho, apenas trocando a estratégia de frete.
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.SEDEX));
        imprimirResumo("Passo 2: Sedex + cupom de 10%", carrinho);

        // Passo 3: retirada na loja (frete zero) e cupom de valor fixo.
        carrinho.definirFrete(FreteFactory.criar(TipoFrete.RETIRADA_NA_LOJA));
        carrinho.aplicarCupom(new CupomValorFixo("FIXO20", 20.00));
        imprimirResumo("Passo 3: Retirada na loja + cupom de R$ 20,00", carrinho);
    }

    private static void imprimirResumo(String titulo, Carrinho carrinho) {
        System.out.println("=== " + titulo + " ===");
        System.out.println("Subtotal: " + formatar(carrinho.calcularSubtotal()));
        System.out.println("Frete:    " + formatar(carrinho.calcularFrete()));
        System.out.println("Desconto: " + formatar(carrinho.calcularDesconto()));
        System.out.println("Total:    " + formatar(carrinho.calcularTotal()));
        System.out.println();
    }

    private static String formatar(double valor) {
        return String.format(PT_BR, "R$ %.2f", valor);
    }
}
