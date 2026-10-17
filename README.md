# Sistema Bancário em Java

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-000000?logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

Aplicação de linha de comando que simula as operações básicas de uma conta bancária, desenvolvida em Java puro. O projeto tem como objetivo consolidar fundamentos de lógica de programação, organização de código e conceitos iniciais de desenvolvimento backend.

---

## Sumário

- [Visão geral](#visão-geral)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Demonstração](#demonstração)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Como executar](#como-executar)
- [Conceitos aplicados](#conceitos-aplicados)
- [Roadmap](#roadmap)
- [Autor](#autor)

---

## Visão geral

O sistema oferece um menu interativo no terminal por meio do qual o usuário consulta saldo, realiza depósitos e saques e acompanha o histórico de movimentações. Todas as entradas são validadas para evitar operações inconsistentes, como saques acima do saldo disponível ou valores inválidos.

## Funcionalidades

| Funcionalidade | Descrição |
| --- | --- |
| Consulta de saldo | Exibe o saldo atual da conta. |
| Depósito | Adiciona valores ao saldo, com validação do valor informado. |
| Saque | Retira valores do saldo, verificando se há saldo suficiente. |
| Histórico de transações | Lista as operações realizadas durante a execução. |
| Validação de entradas | Trata opções de menu e valores inválidos. |
| Menu interativo | Navegação simples e contínua pelo terminal. |

## Tecnologias

- **Linguagem:** Java
- **IDE:** IntelliJ IDEA
- **Entrada de dados:** `java.util.Scanner`

## Demonstração

```text
==================================
      SISTEMA BANCÁRIO JAVA
==================================

----------- MENU -----------
1 - Ver saldo
2 - Depositar
3 - Sacar
4 - Histórico de transações
5 - Sair
----------------------------
```

## Estrutura do projeto

```text
SistemaBancario/
├── src/
│   └── Main.java
├── .gitignore
├── README.md
└── SistemaBancario.iml
```

## Como executar

### Pré-requisitos

- [JDK](https://adoptium.net/) instalado (versão 17 ou superior recomendada)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (opcional, mas recomendado)
- [Git](https://git-scm.com/)

### Passo a passo

1. **Clone o repositório**

   ```bash
   git clone https://github.com/VictorHNL/SistemaBancario.git
   cd SistemaBancario
   ```

2. **Execute pelo IntelliJ IDEA**

   - Acesse `File > Open` e selecione a pasta do projeto.
   - Abra o arquivo `src/Main.java` e clique em **Run**.

3. **Ou execute pelo terminal**

   ```bash
   javac -d out src/Main.java
   java -cp out Main
   ```

## Conceitos aplicados

- Estruturas condicionais (`if`, `else`, `switch`)
- Estruturas de repetição (`while`, `for`)
- Métodos, parâmetros e retorno
- Arrays e manipulação de dados
- Organização e separação de responsabilidades
- Leitura de dados com `Scanner`
- Tratamento e validação de entradas

## Roadmap

- [x] Menu interativo no terminal
- [x] Consulta de saldo, depósito e saque
- [x] Histórico de transações
- [ ] Migração do histórico para `ArrayList`
- [ ] Refatoração com Programação Orientada a Objetos (POO)
- [ ] Sistema de múltiplas contas
- [ ] Transferências entre contas
- [ ] Persistência de dados em arquivo
- [ ] Integração com banco de dados
- [ ] API REST com Spring Boot

## Autor

**Victor Hugo**
Estudante de Sistemas de Informação, com foco em desenvolvimento backend com Java.
Goiânia, GO, Brasil

[![GitHub](https://img.shields.io/badge/GitHub-VictorHNL-181717?logo=github)](https://github.com/VictorHNL)
