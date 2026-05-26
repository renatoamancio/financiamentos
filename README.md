# Simulador de Financiamentos - Desafio Técnico (Java 25 + Quarkus)

Este projeto é uma API REST desenvolvida para simular cálculos de juros compostos em operações de financiamento. A aplicação gera uma memória de cálculo detalhada mês a mês, persiste os dados em um banco de dados H2 e garante precisão financeira absoluta e alta cobertura de testes.

## 🚀 Tecnologias e Stack
- **Linguagem:** Java 25
- **Framework:** Quarkus (Foco em alta performance e baixo consumo)
- **Banco de Dados:** H2 Database (In-memory/File-based)
- **Documentação:** OpenAPI / Swagger (Spec-Driven)
- **Relatório de Cobertura:** Jacoco

## 🛠️ Diferenciais Implementados
- **Precisão Financeira:** Utilização de `BigDecimal` para evitar erros de arredondamento em cálculos monetários.
- **Clean Code:** Arquitetura dividida em camadas (`Resource`, `Service`, `Entity/Repository`).
- **Nativo:** Execução 100% nativa via SDK, sem dependência de Docker (conforme requisito).
- **Testes:** Cobertura de testes superior a 80%, incluindo testes de unidade e integração.

## 📋 Como Executar o Projeto

### Pré-requisitos
- JDK 25 instalado.
- Maven 3.9+ ou o wrapper `./mvnw` incluso no projeto.

### Rodar a aplicação
No terminal, na raiz do projeto, execute:
```bash
./mvnw quarkus:dev
