# Simulador Bancário em Java

Aplicação CLI em Java 21 puro construída com Orientação a Objetos, separação entre domínio e interface e precisão financeira com `BigDecimal`.

## Funcionalidades

1. Consulta de saldo atual
2. Depósito com validação de valores
3. Saque com verificação de saldo disponível
4. Fechamento e saída do programa

## Validações e Tratamento de Erros

- Bloqueio de valores iguais a zero (0)
- Bloqueio de valores negativos
- Bloqueio de saque acima do saldo
- Tratamento de entradas inválidas (texto/caracteres)
- Aceitação de vírgula ou ponto nas casas decimais

## Arquitetura e Responsabilidades

1. `Main`: Responsável apenas pela interação com o usuário (Menu, leitura de entrada, formatação e exibição de erros);

2. `ContaBancaria`: Guarda todo o estado da conta e aplica todas as regras de negócios (depósitos, saques e validações).

## Decisão Técnica: `BigDecimal` e Regras de Negócio

- **Encapsulamento real**: O atributo `saldo` é `private` para proteger o valor armazenado na conta de saques e depósitos indevidos, e não expõe `setSaldo` para não aumentar incorretamente o valor. A única forma de alterar o `saldo` é passando pelas regras de saque e depósito.
- **Precisão financeira**: O `BigDecimal` garante precisão decimal exata para valores monetários. Diferente de `float` e `double` que representam números decimais, mas fazem isso em binário, o que gera pequenas imprecisões em centavos (ex.: 0.1 + 0.2 resultar em 0.30000000000000004).
- **Exceções semânticas**: `IllegalArgumentException` para valores inválidos e `IllegalStateException` para saldo insuficiente.

## Estrutura do projeto

```text
simulador-bancario-java/
├── src/
│   ├── ContaBancaria.java   # Entidade de domínio (estado, saldo com BigDecimal e regras de negócio)
│   └── Main.java            # Camada de interface (menu CLI, leitura do Scanner e tratamento de erros)
├── .gitignore               # Ignora arquivos internos da IDE e binários compilados
└── README.md                # Documentação do projeto
```

## Como executar (Java 21)

Pré-requisito: **Java 21 (JDK 21)**

```bash
javac -d out src/ContaBancaria.java src/Main.java
java -cp out Main
```

## Próximos Passos

- **Histórico/Extrato**: `Record` e `List`
- Transferência entre contas
- Testes unitários com `JUnit 5`




