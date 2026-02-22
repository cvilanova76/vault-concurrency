# ☢️ Vault-Tec Concurrency Demo: Go vs Java 21 (Loom)

Este repositório contém o código prático do artigo comparando a concorrência em **Go (Goroutines)** e **Java (Virtual Threads)**, utilizando como inspiração o cenário do sistema de monitorização da Vault-Tec (Fallout).

## 🚀 Como Executar no GitHub Codespaces

Não é necessário instalar nada na sua máquina. Basta seguir estes passos:

1. Clique no botão verde **"Code"** acima.
2. Selecione a aba **"Codespaces"** e clique em **"Create codespace on main"**.
3. Aguarde o ambiente carregar (o Java 21 e o Go já estarão configurados).

Como alternativa, clique aqui: [![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://github.com/codespaces/new?hide_repo_select=true&ref=main&repo=cvilanova76/vault-concurrency)

Ao clicar no link, o GitHub preparará seu "Vault" (ambiente de desenvolvimento). Isso pode levar alguns minutos na primeira vez, então pegue um Nuka-Cola e espere o Pip-Boy carregar!

---

## 🧪 Testando o Mundo Java (Spring Boot 3.2+)

Spring gere as Virtual Threads para si através da anotação `@Async`.

1. No terminal do Codespaces, entre na pasta do projeto:
cd java-vault

2. Execute a aplicação:
./mvnw spring-boot:run

3. O que observar: Repare nos logs. O nome da thread será algo como VirtualThread[#...].

## 🧪 Testando o Mundo Go (Goroutines)

1. No terminal, mude para a pasta de Go:
cd ../go-vault

2. Execute o programa:
go run main.go

3. O que observar: O uso do log para logs estruturados e como as falhas do sensor são tratadas como fluxo de dados (check de erros explícito).

## 🛠️ Requisitos técnicos 

Java 21
Go 1.21+
Spring Boot 3.2+
Configuração: spring.threads.virtual.enabled=true