# Expense Tracker

Programa de terminal desenvolvido em Java para registrar despesas e consultar um resumo dos gastos.

## Funcionalidades

- Registrar despesas com descrição e valor.
- Listar as despesas cadastradas.
- Exibir um resumo com quantidade, total, média e maior despesa.
- Aceitar valores decimais com ponto ou vírgula.
- Validar opções do menu, descrições e valores informados.
- Limitar o cadastro a dez despesas.

## Organização

O programa utiliza dois arrays para armazenar os dados:

- `descriptions`: armazena as descrições.
- `amounts`: armazena os valores.

As informações de uma mesma despesa ficam na mesma posição dos dois arrays. A variável `expenseCount` controla a quantidade de registros cadastrados.

As operações foram separadas em métodos:

- `registerExpense()`: realiza o cadastro e retorna a quantidade atualizada de despesas.
- `listExpenses()`: apresenta as despesas cadastradas.
- `displaySummary()`: calcula e apresenta o resumo financeiro.

## Conceitos praticados

- Arrays e percorrimento de dados.
- Entrada de dados com `Scanner`.
- Estruturas condicionais e de repetição.
- `switch` para organização do menu.
- Métodos, parâmetros e retornos.
- Manipulação e validação de Strings.
- Conversão de valores numéricos.
- Tratamento de entradas inválidas.
- Formatação de números com `printf()`.

## Execução

Com o terminal aberto na pasta do arquivo:

```bash
javac ExpenseTracker.java
java ExpenseTracker
```

Os registros ficam armazenados em memória durante a execução. Ao encerrar o programa, as despesas cadastradas são perdidas.