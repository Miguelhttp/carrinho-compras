# Carrinho de Compras

Prova de conceito em **Java 17 + Maven** (console, sem frameworks) do módulo de
carrinho de compras, usada para demonstrar o padrão **Strategy** no cálculo de frete,
com uma **Factory** responsável por instanciar as estratégias.

## Requisitos

- JDK 17 ou superior
- Maven 3.8+

## Como compilar e rodar

```bash
mvn compile exec:java
```

Para rodar apenas os testes:

```bash
mvn test
```

## Estrutura de pastas

```
src/main/java/com/carrinho/
├── Main.java                  demonstração no console
├── dominio/                   Produto, ItemCarrinho, Carrinho
├── frete/                     FreteStrategy (interface), FretePac, FreteSedex,
│                              RetiradaNaLoja, FreteGratis, TipoFrete, FreteFactory
└── cupom/                     Cupom (abstract), CupomPercentual, CupomValorFixo

src/test/java/com/carrinho/
├── dominio/CarrinhoTest.java  subtotal, total, troca de frete e validações
├── frete/FreteTest.java       cada frete e a FreteFactory
└── cupom/CupomTest.java       cada cupom
```

## Onde está o padrão Strategy

- **`frete/FreteStrategy`** é a interface do Strategy: define apenas
  `double calcular(Carrinho carrinho)`.
- **`FretePac`, `FreteSedex`, `RetiradaNaLoja` e `FreteGratis`** são as estratégias
  concretas: cada uma encapsula sua própria fórmula de cobrança.
- **`dominio/Carrinho`** guarda uma referência do tipo `FreteStrategy` e apenas delega
  (`frete.calcular(this)`). Ele não conhece PAC, Sedex nem qualquer outra regra —
  não há `if/else` ou `switch` sobre o tipo de frete no carrinho.
- **`frete/FreteFactory`** é a Factory: o único lugar com `switch` sobre o enum
  **`TipoFrete`**, responsável por criar a estratégia concreta.
- A troca de comportamento acontece em tempo de execução: `carrinho.definirFrete(...)`
  substitui a estratégia sem alterar a classe `Carrinho`. É o que o `Main` mostra nos
  passos 1 e 2.

Adicionar um novo frete = criar 1 classe que implementa `FreteStrategy` + 1 linha na
`FreteFactory`. Nada mais precisa mudar.

## Regras de negócio

| Frete             | Fórmula                          |
|-------------------|----------------------------------|
| PAC               | `15.00 + 2.00 × pesoTotal`       |
| Sedex             | `25.00 + 3.50 × pesoTotal`       |
| Retirada na loja  | `0.00`                           |
| Frete grátis      | `0.00`                           |

- `CupomPercentual`: `subtotal × percentual / 100`, com percentual entre 0 e 100.
- `CupomValorFixo`: `min(valor, subtotal)` — o desconto nunca excede o subtotal.
- `total = subtotal - desconto + frete`, nunca negativo.
- Sem cupom, o desconto é `0.00`.
- Calcular o frete sem nenhuma estratégia definida lança `IllegalStateException`.
- Entradas inválidas (quantidade ≤ 0, preço < 0, percentual fora de 0–100, produto
  inexistente em remover/alterar) lançam `IllegalArgumentException`.
