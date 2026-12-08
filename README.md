# Calculadora de Juros em Java

Programa de terminal que compara quanto um investimento rende em **juros simples** e em **juros compostos**.

Projeto criado para praticar o módulo de Sintaxe da trilha Java da [DIO](https://www.dio.me/), usando apenas estruturas básicas da linguagem: sem `if`, sem laços de repetição.

## O que o programa faz

- Pede, pelo terminal, o nome do cliente, o valor investido, a taxa de juros mensal (em %) e o tempo em meses.
- Calcula o montante (valor final) e os juros (quanto rendeu) nos dois regimes.
- Mostra a diferença entre eles e qual regime rendeu mais, ou se houve empate.

## Fórmulas usadas

| Regime | Montante | Juros |
|---|---|---|
| Simples | `M = C × (1 + i × t)` | `J = M − C` |
| Compostos | `M = C × (1 + i)^t` | `J = M − C` |

`C` = capital investido · `i` = taxa mensal em decimal (2% = 0,02) · `t` = tempo em meses

## Conceitos de Java aplicados

| Conceito | Onde aparece no código |
|---|---|
| Tipos primitivos e `String` | `double` para valores e taxa, `int` para meses, `String` para o nome |
| Constante com `final` | `NOME_BANCO` |
| Operadores aritméticos | fórmulas de montante e juros |
| Ternário encadeado | mensagem de qual regime rendeu mais, tratando o empate |
| Métodos com retorno | um método por cálculo; os de juros reaproveitam os de montante |
| `Math.pow` | potência dos juros compostos |
| Entrada com `Scanner` | leitura dos dados, com `Locale.US` para decimais com ponto |
| Saída formatada | `printf` com duas casas decimais |
| Javadoc | documentação da classe e dos métodos |

## Como executar

**Pré-requisito:** JDK instalado (rode `java -version` no terminal para conferir).

1. Clone o repositório e entre na pasta:

   ```bash
   git clone https://github.com/gabinasciment/calculadora-juros.git
   cd calculadora-juros
   ```

2. Compile e execute:

   ```bash
   javac CalculadoraJuros.java
   java CalculadoraJuros
   ```

No VS Code, também dá para abrir o arquivo e clicar em **Run** acima do método `main`.

> [!IMPORTANT]
> Digite os valores decimais com ponto (ex.: `2.5`), porque a leitura usa `Locale.US`.



## Casos de teste

| Capital | Taxa | Meses | Montante simples | Montante composto | Resultado |
|---:|---:|---:|---:|---:|---|
| 1000 | 2% | 12 | 1240,00 | 1268,24 | compostos renderam mais |
| 5000 | 1,5% | 24 | 6800,00 | 7147,51 | compostos renderam mais |
| 200 | 10% | 1 | 220,00 | 220,00 | empate |

Com apenas 1 mês, os dois regimes sempre empatam: os juros compostos só começam a "render sobre o rendimento" a partir do segundo mês.

## Próximos passos

Melhorias planejadas conforme avanço na trilha:

- [ ] Validar entradas negativas ou zeradas com `if` (Estruturas condicionais)
- [ ] Mostrar uma tabela mês a mês com `for` (Estruturas de repetição)
- [ ] Tratar entradas inválidas, como letras no lugar de números, com `try/catch` (Exceções)

## Tecnologias

`Java`

## Estrutura

```
calculadora-juros/
├── CalculadoraJuros.java   ← programa com a leitura, os cálculos e o resultado
└── README.md
```

Feito por **Gabriela Nascimento**
[GitHub](https://github.com/gabinasciment) · [LinkedIn](https://www.linkedin.com/in/gabrielanasciment/)

