# 🧑‍💼 Sistema de Cadastro e Triagem de Candidatos

## 📌 Sobre o Projeto
Este projeto é uma API REST desenvolvida com Java e Spring Boot que simula um sistema de recrutamento.

O sistema permite:
- Cadastro de candidatos
- Cadastro de vagas
- Aplicação de candidatos em vagas
- Triagem automática baseada em habilidades (score)
- Ranking de candidatos por vaga

---

## 🚀 Tecnologias Utilizadas
- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven

---

## 🧠 Conceitos Aplicados
- API REST
- Arquitetura em camadas (Controller, Service, Repository)
- Relacionamento entre entidades (ManyToOne)
- Lógica de negócio (cálculo de score)
- Ordenação e filtragem de dados

---

## 🧱 Estrutura do Projeto

src/main/java
├── Controller
├── Service
├── Repository
├── Entity


---

## 🔗 Relacionamento das Entidades

- Um candidato pode se candidatar a várias vagas
- Uma vaga pode ter vários candidatos
- A entidade `Application` faz essa ligação


Candidate → Application → Job


---

## ⚙️ Funcionalidades

### 🧑 Candidato
- Criar candidato
- Listar candidatos

### 💼 Vagas
- Criar vaga
- Listar vagas

### 🔗 Aplicação
- Candidatar candidato a uma vaga
- Cálculo automático de compatibilidade (score)

### 🏆 Ranking
- Listar candidatos por vaga
- Ordenação por score (melhor candidato primeiro)

---

## 🧪 Endpoints da API

### Criar candidato
POST `/candidates`

```json
{
  "name": "Cesar",
  "email": "cesar@email.com",
  "phone": "119999999",
  "skills": "java,spring,sql"
}
Criar vaga

POST /jobs

{
  "title": "Dev Java Jr",
  "description": "Backend com Spring",
  "requiredSkills": "java,spring"
}
Aplicar candidato à vaga

POST /applications/apply?candidateId=1&jobId=1

Listar ranking por vaga

GET /applications/job/1

🧠 Lógica de Score

O sistema calcula automaticamente um score baseado nas habilidades do candidato em comparação com os requisitos da vaga.

Cada habilidade compatível adiciona pontos ao candidato
O ranking é ordenado do maior para o menor score
▶️ Como Rodar o Projeto
Clonar o repositório:
git clone https://github.com/seu-usuario/seu-repo.git
Configurar o banco de dados no application.properties
Rodar o projeto:
mvn spring-boot:run
Acessar a API:
http://localhost:8080