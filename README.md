# The Big Bug Theory — Projeto Final Geração Caldeira 2025  

---

## ⚙️ Como Rodar o Projeto

Para rodar os projetos localmente, siga estes passos:

### Pré-requisitos
1.  **Java 21** instalado e configurado.
2.  **Maven** (opcionalmente via `mvnw` incluso no projeto).
3.  **Docker/Docker Compose** ou uma instância local de **PostgreSQL** (necessário apenas para a **API-User**).

### 1. Configurar o Banco de Dados (Apenas para API-User)

O módulo **API-User** usa PostgreSQL.
1.  **Crie o banco de dados** com o nome `api_usuario_db`.
2.  Ajuste as credenciais do banco no arquivo local, se necessário:
    * `API-User/src/main/resources/application-local.properties`

### 2. Rodar os Módulos

Navegue para o diretório raiz de cada módulo e utilize o Maven Wrapper (`./mvnw`):

| Módulo | Porta Padrão | Comando de Execução |
| :--- | :--- | :--- |
| **API-User** | `8080` | `cd API-User` e depois `./mvnw spring-boot:run` |
| **API-Valorant** | Não definida (Será executada na porta padrão do Spring Boot) | `cd API-Valorant` e depois `./mvnw spring-boot:run` |

---
---

API dividida em dois módulos independentes:  
- **API-User** → CRUD de usuários + PostgreSQL  
- **API-Valorant** → Consumo da API pública do Valorant

---

## 📚 Etapa 1 — API de Usuários

- Desenvolver uma API REST completa com operações **CRUD** (Criar, Ler, Atualizar, Deletar).
- Integrar a API com **Banco de Dados PostgreSQL**.
- Cada usuário deve possuir: **id**, **nome**, **email**, **senha**, **data de nascimento**.
- Documentação feita com **Springdoc / Swagger** (Acessível em `/docs.html`).

👉 Código completo em: `/API-User`

---

## 🎮 Etapa 2 — API Valorant

- Criar uma API REST dedicada a consumir a API pública do Valorant:
- Traduzir e expor endpoints próprios utilizando modelos internos (DTOs / Entities).
- Endpoints implementados:
  - Listar agentes (GET `/api/valorant/agents`)
  - Buscar agente por UUID (GET `/api/valorant/agents/{id}`)
  - Listar armas (GET `/api/valorant/weapons`)
  - Buscar arma por UUID (GET `/api/valorant/weapons/{uuid}`)

👉 Código completo em: `/API-Valorant`

---

## 🛠 Tecnologias usadas

- **Java 21**
- **Spring Boot 3**
- **Spring Web**
- **Spring Validation**
- **Springdoc OpenAPI**
- **Lombok**
- **PostgreSQL**
- **RestTemplate**

---

## 👥 Equipe — The Big Bug Theory
- Emily Quevedo da Rosa
- Gabriel Neu
- Gustavo Becker
- Hazel Montezuma
- Valentina Scolari
