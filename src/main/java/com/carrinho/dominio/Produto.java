package com.carrinho.dominio;

public final class Produto {

    private final String id;
    private final String nome;
    private final double preco;
    private final double pesoKg;

    public Produto(String id, String nome, double preco, double pesoKg) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo: " + preco);
        }
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.pesoKg = pesoKg;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getPesoKg() {
        return pesoKg;
    }
}
