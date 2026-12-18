# Student Grade Analyzer

Programa de console em Java para analisar as notas de uma turma.

O programa associa cada estudante à sua nota e situação, calcula a média da turma e contabiliza estudantes aprovados e reprovados.

## Funcionalidades

- Listagem dos estudantes e suas notas.
- Classificação entre aprovados e não aprovados.
- Cálculo da média da turma.
- Contagem de aprovados e reprovados.
- Definição da nota mínima de aprovação por parâmetro.

## Conceitos praticados

- Arrays e arrays paralelos.
- Índices e percorrimento com `for`.
- Condicionais.
- Métodos com parâmetros e retornos.
- Métodos que retornam arrays.
- Acumuladores e contadores.
- Formatação de saída com `printf`.

## Regra de aprovação

A nota mínima é definida pela variável `approvalRating`, permitindo alterar o critério sem precisar modificar o valor diretamente em cada método.

## Execução

Compile e execute a classe `StudentGradeAnalyzer` em um ambiente Java.

## Resultado esperado

```text
===== STUDENT GRADE ANALYZER =====
Lista de alunos e suas notas:
Ana - 8.50 - Approved
Bruno - 5.00 - Not approved
Carla - 7.00 - Approved
Diego - 6.00 - Approved

Class average: 6.63
Approved students: 3
Repproved students: 1
```