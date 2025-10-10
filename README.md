# Projeto: Controle de Aluguéis de Pensionato

Este é um projeto de exercício desenvolvido durante o curso "Java COMPLETO Programação Orientada a Objetos + Projetos" do professor Nélio Alves.

## 📝 Descrição do Problema

A dona de um pensionato possui 10 quartos para alugar para estudantes, sendo esses quartos identificados pelos números de 0 a 9.

O objetivo é desenvolver um programa que:
1.  Leia a quantidade de estudantes que vão alugar quartos (um número de 1 a 10).
2.  Leia os dados (nome e email) desses estudantes, registrando também qual quarto (0 a 9) cada um escolheu.
3.  Ao final, exiba um relatório com a ocupação dos quartos, mostrando apenas os que foram alugados, listando o número do quarto, nome e email do estudante.

## 🚀 Conceitos Praticados

Este exercício foi fundamental para praticar os seguintes conceitos da linguagem Java:

* **Arrays (Vetores):** Utilização de um vetor de objetos (`Rent[] rooms = new Rent[10];`) para representar os 10 quartos do pensionato e armazenar as instâncias da classe `Rent`.
* **Programação Orientada a Objetos:** Criação da classe **`Rent` no pacote `Entities`**, com os atributos `name` e `email` encapsulados, seguindo boas práticas de organização de código.
* **Entrada e Saída de Dados:** Uso da classe `Scanner` para capturar os dados de entrada informados pelo usuário no console.
* **Estruturas de Repetição (`for`):** Laços de repetição para registrar os múltiplos aluguéis e, posteriormente, para iterar sobre o vetor e exibir o relatório final dos quartos ocupados.
* **Lógica de Programação:** Implementação da lógica para alocar um objeto `Rent` a um quarto específico (índice do vetor) e para verificar quais índices não são nulos (`if (rooms[i] != null)`) antes de imprimir.

## 💻 Tecnologias Utilizadas

* **Linguagem:** Java
* **Localização:** Uso de `Locale.setDefault(Locale.US)` para padronização da entrada de dados.
* **IDE:** IntelliJ IDEA

## ▶️ Como Executar o Projeto

1.  Clone o repositório.
2.  Navegue até o diretório do projeto.
3.  Abra o projeto em sua IDE (IntelliJ IDEA) e execute o método `main` na classe **`Program.java`**.

## サンプル Exemplo de Uso;

A execução do programa no console seguirá o fluxo abaixo:

```
How many rooms will be rented? 2

Rent #1:
Name: Maria
Email: maria@gmail.com
Room: 5

Rent #2:
Name: Alex
Email: alex@gmail.com
Room: 8

Busy rooms:
5: Maria, maria@gmail.com
8: Alex, alex@gmail.com
```
