# The Big Bug Theory — Projeto Final Geração Caldeira 2025  
API dividida em dois módulos independentes:  
- **API-User** → CRUD de usuários + PostgreSQL  
- **API-Valorant** → Consumo da API pública do Valorant

---

## 📚 Etapa 1 — API de Usuários
- Desenvolver uma API REST completa com operações **CRUD** (Criar, Ler, Atualizar, Deletar).
- Integrar a API com **Banco de Dados PostgreSQL**.
- Cada usuário deve possuir: **id**, **nome**, **email**, **senha**, **data de nascimento**.
- Documentação feita com **Springdoc / Swagger**.

👉 Código completo em: `/API-User`

---

## 🎮 Etapa 2 — API Valorant
- Criar uma API REST dedicada a consumir a API pública do Valorant:
- Traduzir e expor endpoints próprios utilizando modelos internos (DTOs / Entities).
- Endpoints implementados:
  - Listar agentes
  - Buscar agente por UUID
  - Listar armas
  - Buscar arma por UUID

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
