# Contexto do projeto: Carrinho de Compras (Trabalho de Análise e Projeto de Sistemas)

## Objetivo
Prova de conceito em **Java 17, Maven, console** (sem GUI, sem frameworks) do módulo
de carrinho de compras. O foco é demonstrar o **padrão Strategy** (cálculo de frete),
com **Factory** para criar as estratégias. O código será citado em um PDF acadêmico,
então deve ser **limpo, didático e autoexplicativo**.

## Regras de arquitetura (obrigatórias)
- Pacote base: `com.carrinho`
- Organização por domínio, **um arquivo = uma responsabilidade**:

```
src/main/java/com/carrinho/
├── Main.java
├── dominio/   Produto, ItemCarrinho, Carrinho
├── frete/     FreteStrategy, FretePac, FreteSedex, RetiradaNaLoja,
│              FreteGratis, TipoFrete (enum), FreteFactory
└── cupom/     Cupom (abstract), CupomPercentual, CupomValorFixo
```

- `Carrinho` **nunca** contém `if/else` ou `switch` sobre tipo de frete ou de cupom.
  Ele só delega: `frete.calcular(this)` e `cupom.calcularDesconto(subtotal)`.
- Adicionar um novo frete = criar 1 classe + 1 linha na `FreteFactory`. Nada mais muda.
- Classes de domínio imutáveis onde possível (`final`, sem setters desnecessários).
- Sem abstrações extras além das listadas. Simplicidade antes de generalização.

## Especificação das classes
- `Produto(String id, String nome, double preco, double pesoKg)`
- `ItemCarrinho(Produto produto, int quantidade)` → `calcularSubtotal()`
- `Carrinho`: lista de itens (composição), `FreteStrategy frete`, `Cupom cupom`
  - `adicionarItem(Produto, int)`: se o produto já existe, soma a quantidade
  - `removerItem(String produtoId)`
  - `alterarQuantidade(String produtoId, int quantidade)`
  - `definirFrete(FreteStrategy)`, `aplicarCupom(Cupom)`
  - `calcularSubtotal()`, `calcularFrete()`, `calcularDesconto()`, `calcularTotal()`
  - `getPesoTotal()` e `getItens()` (lista **não modificável**)
- `FreteStrategy`: `double calcular(Carrinho carrinho)`
- `FreteFactory.criar(TipoFrete tipo)` com `switch` sobre o enum (único lugar permitido)
- `Cupom` (abstract): `codigo` + `abstract double calcularDesconto(double subtotal)`

## Regras de negócio (valores exatos)
| Frete | Fórmula |
|---|---|
| PAC | 15.00 + 2.00 × pesoTotal |
| Sedex | 25.00 + 3.50 × pesoTotal |
| Retirada na loja | 0.00 |
| Frete grátis | 0.00 |

- `CupomPercentual`: `subtotal × percentual / 100` (percentual entre 0 e 100)
- `CupomValorFixo`: `min(valor, subtotal)` (desconto nunca excede o subtotal)
- `calcularTotal() = subtotal - desconto + frete` (nunca negativo)
- Sem cupom → desconto 0. Sem frete definido → `IllegalStateException`.
- Validações com `IllegalArgumentException`: quantidade ≤ 0, preço < 0,
  percentual fora de 0–100, produto inexistente em remover/alterar.

## Main (demonstração no console)
Cenário que deve rodar e imprimir um resumo legível:
1. Criar 3 produtos, adicionar ao carrinho
2. Calcular total com **PAC** e cupom de **10%**
3. **Trocar** para **Sedex** em tempo de execução e recalcular (mostra o Strategy)
4. Trocar para **Retirada na loja** com cupom de **R$ 20 fixo**
5. Imprimir subtotal, frete, desconto e total em cada passo (formato `R$ 0,00`)

## Qualidade
- Comentários Javadoc curtos **só** em interfaces, classes abstratas e na `FreteFactory`,
  explicando o papel no padrão (ex.: "Strategy: define o contrato de cálculo de frete").
- Testes JUnit 5 para: cada frete, cada cupom, `calcularTotal`, troca de frete e validações.
- `README.md` com: como compilar/rodar (`mvn compile exec:java`), estrutura de pastas
  e uma seção "Onde está o padrão Strategy".

## Fora de escopo
Persistência, API, interface gráfica, Spring, Lombok, concorrência, BigDecimal.

## Forma de trabalho
1. Antes de codar, liste o plano de arquivos e aguarde confirmação.
2. Gere por pacote (`dominio` → `frete` → `cupom` → `Main` → testes).
3. Ao final, rode `mvn test` e mostre a saída do `Main`.