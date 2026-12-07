# Simulador Bancário em Java

## Funcionalidades

1. Consulta o saldo atual do simulador
2. Deposita valor dentro do saldo
3. Saca o valor disponível no saldo
4. Sai e fecha o programa


## Validações e Tratamento de Erros

- Bloqueio de valores iguais a zero (0)
- Bloqueio de valores negativos
- Bloqueio de saque acima do saldo
- Tratamento de entradas inválidas (texto/caracteres)
- Aceitação de vírgula ou ponto nas casas decimais


## Decisão Técnica: Por que BigDecimal?

Ele foi escolhido para evitar números de ponto flutuante (padrão IEEE 754) e garante precisão decimal exata para valores monetários. Diferente de float e double que representam números decimais, mas fazem isso em binário, o que gera pequenas imprecisões em centavos (ex.: 0.1 + 0.2 resultar em 0.30000000000000004).

## Como Executar

Pré-requisito: **Java 21 (JDK 21)**

Os comandos utilizados para rodar o programa são:

```bash
javac -d out src/Main.java
java -cp out Main
```