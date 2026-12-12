# Number Range Analyzer

## Objetivo

Desenvolver um programa em Java que recebe 10 números inteiros e realiza operações de análise sobre eles.

O exercício trabalha fundamentos de programação, operadores, estruturas de repetição, condicionais e métodos.

## Funcionalidades

- Receber 10 números inteiros pelo terminal.
- Calcular a soma de todos os números.
- Calcular a soma dos números pares.
- Calcular a soma dos números ímpares.
- Contar quantos números são pares.
- Contar quantos números são ímpares.

## Conceitos praticados

### Operadores
- Módulo (`%`): identificar o resto de uma divisão.
- Comparação (`!=`): verificar se dois valores são diferentes.
- Negação lógica (`!`): inverter um resultado booleano.

### Estruturas de controle
- `for`: repetir a entrada de 10 números.
- `if/else`: separar números pares e ímpares.

### Métodos
- `public static boolean isOdd(int number)`: verifica se um número é ímpar.
- `public static boolean isEven(int number)`: verifica se um número é par, reutilizando `isOdd()` com o operador `!`.

### Organização
- `main()`: controla a execução do programa.
- Métodos auxiliares: concentram operações específicas e reutilizáveis.

## Teste realizado

Entrada:

`1, 2, 3, 4, 5, 6, 7, 8, 9, 10`

Resultados esperados e obtidos:

| Operação | Resultado |
|---|---:|
| Soma total | 55 |
| Soma dos pares | 30 |
| Soma dos ímpares | 25 |
| Quantidade de pares | 5 |
| Quantidade de ímpares | 5 |

Status: exercício executado e teste validado.

## Aprendizados

- Declarar métodos com diferentes tipos de retorno.
- Receber parâmetros.
- Utilizar `return` para devolver resultados.
- Diferenciar declaração e chamada de métodos.
- Reutilizar métodos para evitar duplicação de lógica.
- Compreender a relação entre métodos e a organização do programa.

## Próximos passos

Continuar os estudos de Java com arrays e aprofundar a aplicação dos fundamentos em exercícios práticos.