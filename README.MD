# Sistema de Cadastro e Triagem de Candidatos

API REST desenvolvida com Java e Spring Boot que simula um sistema de recrutamento: cadastro de candidatos e vagas, aplicação de candidatos às vagas, triagem automática baseada em habilidades (score) e ranking de candidatos por vaga.

## Tecnologias

- Java 21
- Spring Boot 4.0.5 (Spring Web MVC)
- Spring Data JPA / Hibernate
- PostgreSQL
- Lombok
- Maven (com Maven Wrapper)

## Conceitos aplicados

- API REST com arquitetura em camadas (Controller, Service, Repository, Entity)
- Relacionamentos entre entidades: um candidato pode se candidatar a várias vagas e uma vaga pode ter vários candidatos; a entidade `Application` faz essa ligação (`Candidate → Application → Job`)
- Lógica de negócio para cálculo de score, com ordenação do ranking

## Pré-requisitos

- JDK 21
- PostgreSQL em execução localmente

## Como rodar

1. Clone o repositório:

   ```bash
   git clone https://github.com/CezinhaDev/Sistema-de-Cadastro-e-Triagem-de-Candidatos.git
   cd Sistema-de-Cadastro-e-Triagem-de-Candidatos
   ```

2. Crie o banco de dados no PostgreSQL:

   ```sql
   CREATE DATABASE cadastro_triagem;
   ```

3. Configure a conexão em `src/main/resources/application.properties`, usando as suas credenciais locais (não versione senhas reais):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/cadastro_triagem
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

4. Execute a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

A API ficará disponível em `http://localhost:8080`.

## Endpoints

### Candidatos

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/candidates` | Criar candidato |
| `GET` | `/candidates` | Listar candidatos |

Exemplo de criação:

```json
{
  "name": "Cesar",
  "email": "cesar@email.com",
  "phone": "11999999999",
  "skills": "java,spring,sql"
}
```

### Vagas

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/jobs` | Criar vaga |
| `GET` | `/jobs` | Listar vagas |

Exemplo de criação:

```json
{
  "title": "Dev Java Jr",
  "description": "Backend com Spring",
  "requiredSkills": "java,spring"
}
```

### Aplicações e ranking

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/applications/apply?candidateId=1&jobId=1` | Candidatar um candidato a uma vaga (calcula o score) |
| `GET` | `/applications/job/{jobId}` | Listar o ranking de candidatos de uma vaga, do maior para o menor score |

## Lógica de score

Ao aplicar um candidato a uma vaga, o sistema compara as habilidades do candidato (`skills`) com as habilidades exigidas pela vaga (`requiredSkills`), ambas informadas como texto separado por vírgulas. Cada habilidade compatível soma **10 pontos** ao score. A aplicação é salva com o status `APPLIED` e o ranking da vaga é ordenado do maior para o menor score.
