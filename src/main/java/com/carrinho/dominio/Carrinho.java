package com.carrinho.dominio;

import com.carrinho.cupom.Cupom;
import com.carrinho.frete.FreteStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Contexto do padrão Strategy: delega o cálculo de frete à estratégia definida. */
public class Carrinho {

    private final List<ItemCarrinho> itens = new ArrayList<>();
    private FreteStrategy frete;
    private Cupom cupom;

    public void adicionarItem(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero: " + quantidade);
        }

        int indice = buscarIndice(produto.getId());
        if (indice >= 0) {
            int novaQuantidade = itens.get(indice).getQuantidade() + quantidade;
            itens.set(indice, new ItemCarrinho(produto, novaQuantidade));
        } else {
            itens.add(new ItemCarrinho(produto, quantidade));
        }
    }

    public void removerItem(String produtoId) {
        int indice = buscarIndice(produtoId);
        if (indice < 0) {
            throw new IllegalArgumentException("Produto não encontrado: " + produtoId);
        }
        itens.remove(indice);
    }

    public void alterarQuantidade(String produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero: " + quantidade);
        }

        int indice = buscarIndice(produtoId);
        if (indice < 0) {
            throw new IllegalArgumentException("Produto não encontrado: " + produtoId);
        }

        ItemCarrinho item = itens.get(indice);
        itens.set(indice, new ItemCarrinho(item.getProduto(), quantidade));
    }

    public void definirFrete(FreteStrategy frete) {
        this.frete = frete;
    }

    public void aplicarCupom(Cupom cupom) {
        this.cupom = cupom;
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemCarrinho item : itens) {
            subtotal += item.calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularFrete() {
        if (frete == null) {
            throw new IllegalStateException("Nenhum frete foi definido para o carrinho");
        }
        return frete.calcular(this);
    }

    public double calcularDesconto() {
        if (cupom == null) {
            return 0.0;
        }
        return cupom.calcularDesconto(calcularSubtotal());
    }

    public double calcularTotal() {
        double total = calcularSubtotal() - calcularDesconto() + calcularFrete();
        return Math.max(0.0, total);
    }

    public double getPesoTotal() {
        double pesoTotal = 0.0;
        for (ItemCarrinho item : itens) {
            pesoTotal += item.getProduto().getPesoKg() * item.getQuantidade();
        }
        return pesoTotal;
    }

    public List<ItemCarrinho> getItens() {
        return Collections.unmodifiableList(itens);
    }

    private int buscarIndice(String produtoId) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getProduto().getId().equals(produtoId)) {
                return i;
            }
        }
        return -1;
    }
}
