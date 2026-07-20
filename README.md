# Proposal Management System

Sistema de gerenciamento de propostas desenvolvido como projeto prático do **Curso Santander 2026 Java Backend - DIO** com o professor **Thiago Poiani**.

## 📋 Visão Geral

Projeto de API REST para gerenciamento de propostas com autenticação, autorização baseada em papéis e persistência em banco de dados MySQL. A aplicação implementa uma arquitetura orientada por domínio (DDD) com separação clara entre camadas de infraestrutura, aplicação e domínio.

## 🛠️ Tecnologias Aplicadas

- **Java 25** - Linguagem de programação
- **Spring Boot 4.0.5** - Framework web e de injeção de dependências
- **Spring Security** - Autenticação e autorização
- **Spring Data JPA** - Persistência de dados com ORM Hibernate
- **MySQL 9.6** - Banco de dados relacional
- **Gradle** - Ferramenta de build
- **Docker Compose** - Orquestração de contêineres
- **Lombok** - Geração automática de código boilerplate
- **JUnit** - Framework de testes

## 📦 Estrutura do Projeto

```
proposal-management/
├── src/
│   ├── main/
│   │   ├── java/dio/proposalmanagement/
│   │   │   ├── auth/                          # Domínio de autenticação
│   │   │   │   ├── domain/                    # Entidades e interfaces do domínio
│   │   │   │   ├── infrastructure/            # Implementações (segurança, persistência, HTTP)
│   │   │   │   └── ...
│   │   │   ├── proposal/                      # Domínio de propostas
│   │   │   │   ├── domain/                    # Entidades, repositórios (interfaces)
│   │   │   │   ├── application/               # Use cases e transformação de dados
│   │   │   │   ├── infrastructure/            # Persistência e HTTP
│   │   │   │   └── ...
│   │   │   └── ProposalManagementApplication.java
│   │   └── resources/
│   │       └── application.properties         # Configurações da aplicação
│   └── test/                                  # Testes unitários
├── compose.yaml                              # Configuração do Docker Compose
└── build.gradle                              # Arquivo de configuração do Gradle
```

## 🚀 Como Subir a Aplicação

### Pré-requisitos

- **Java 25** instalado
- **Gradle** instalado (ou use o wrapper `gradlew`)
- **Docker** e **Docker Compose** instalados (para o banco de dados)

### Passo 1: Iniciar o Banco de Dados

```bash
docker-compose up -d
```

Este comando inicia um container MySQL com as seguintes credenciais:
- **Host**: localhost
- **Porta**: 3307
- **Database**: proposals
- **Usuário**: app
- **Senha**: app
- **Senha Root**: root

Verifique se o banco está saudável:
```bash
docker-compose ps
```

### Passo 2: Compilar a Aplicação

```bash
./gradlew build
```

Ou no Windows:
```bash
gradlew.bat build
```

### Passo 3: Executar a Aplicação

```bash
./gradlew bootRun
```

Ou no Windows:
```bash
gradlew.bat bootRun
```

A aplicação iniciará em `http://localhost:8080`

### Parar a Aplicação

Para parar o Docker Compose:
```bash
docker-compose down
```

## 🧪 Como Testar a Aplicação

### Testes Unitários

Execute os testes da aplicação:

```bash
./gradlew test
```

Ou no Windows:
```bash
gradlew.bat test
```

Os testes utilizam **JUnit** e verificam as funcionalidades principais da aplicação.

### Testes Manuais com cURL

#### 1. Autenticação (Login)

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user","password":"password"}'
```

#### 2. Listar Propostas

```bash
curl -X GET http://localhost:8080/proposals \
  -H "Authorization: Bearer <seu_token_aqui>"
```

#### 3. Criar uma Proposta

```bash
curl -X POST http://localhost:8080/proposals \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <seu_token_aqui>" \
  -d '{
    "title": "Nova Proposta",
    "description": "Descrição da proposta",
    "amount": 10000.00
  }'
```

### Usando Postman ou Insomnia

1. Importe as requisições HTTP da aplicação
2. Configure as variáveis de ambiente (URL base, token JWT)
3. Execute as requisições conforme necessário

## 🔐 Autenticação

A aplicação utiliza **Spring Security** com autenticação baseada em usuário/senha. Os usuários devem fazer login para acessar os endpoints protegidos.

### Papéis de Usuário (User Roles)

- **ADMIN** - Acesso completo ao sistema
- **USER** - Acesso limitado às próprias propostas

## 📊 Banco de Dados

### Tabelas Principais

- **users** - Usuários do sistema
- **proposals** - Propostas cadastradas
- **user_roles** - Papéis associados aos usuários

O banco é criado automaticamente ao iniciar a aplicação (DDL automático via Hibernate).

## 🛡️ Principais Funcionalidades

- ✅ Autenticação e autorização com Spring Security
- ✅ CRUD completo de propostas
- ✅ Listagem de propostas com filtros (próprias do usuário ou todas)
- ✅ Persistência em MySQL via Spring Data JPA
- ✅ Validação de dados de entrada
- ✅ Testes unitários com JUnit
- ✅ Docker Compose para ambiente de desenvolvimento

## 📝 Notas de Desenvolvimento

- O banco de dados é recriado a cada execução (`spring.jpa.hibernate.ddl-auto=create`)
- Para manter os dados entre execuções, altere a configuração no `application.properties` para `update`
- Os logs SQL são exibidos no console (`spring.jpa.show-sql=true`)

## 🤝 Contribuições

Este projeto foi desenvolvido como parte do **Curso Santander 2026 Java Backend** com instruções do professor **Thiago Poiani**.

## 📚 Referências

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Domain-Driven Design](https://martinfowler.com/bliki/DomainDrivenDesign.html)

---

**Desenvolvido no Curso Santander 2026 Java Backend**
