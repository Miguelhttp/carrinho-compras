package com.carrinho.frete;

/**
 * Factory: centraliza a criação das estratégias de frete.
 * É o único ponto do sistema que conhece, por meio de um {@code switch}
 * sobre o enum {@link TipoFrete}, qual classe concreta instanciar.
 */
public final class FreteFactory {

    private FreteFactory() {
    }

    public static FreteStrategy criar(TipoFrete tipo) {
        return switch (tipo) {
            case PAC -> new FretePac();
            case SEDEX -> new FreteSedex();
            case RETIRADA_NA_LOJA -> new RetiradaNaLoja();
            case GRATIS -> new FreteGratis();
            default -> throw new IllegalArgumentException("Tipo de frete não suportado: " + tipo);
        };
    }
}
