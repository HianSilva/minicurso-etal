# APIs com Spring MVC para quem tem medo de Java

Projeto do minicurso apresentado no **ETAL** (IFRN – Campus Pau dos Ferros).
Uma API REST de lista de tarefas, construída do zero em quatro passos, com Spring Boot e PostgreSQL.

A ideia do minicurso: **abrir a caixa-preta do Java e do Spring**. Primeiro a teoria (API, POO, injeção de dependência, Spring, JPA e MVC), depois a prática, passo a passo.

> 📄 **Os slides estão na pasta [`documentos`](documentos/):** [APIs com Spring MVC para quem tem medo de Java (PDF)](documentos/APIs%20com%20Spring%20MVC%20para%20quem%20tem%20medo%20de%20Java.pdf)
> Lá também está a collection para testar a API: [`tarefas.postman_collection.json`](documentos/tarefas.postman_collection.json).

## Stack

| | |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.x (Spring MVC) |
| Persistência | Spring Data JPA / Hibernate |
| Validação | Bean Validation |
| Banco de dados | PostgreSQL 17 (via Docker Compose) |
| Build | Maven (wrapper incluído) |
| Extras | Lombok |

## Como rodar

Você precisa de **JDK 21** e **Docker** instalados.

```bash
# 1. Sobe o PostgreSQL
docker compose up -d

# 2. Sobe a aplicação (Linux/macOS)
./mvnw spring-boot:run

# No Windows
mvnw.cmd spring-boot:run
```

A API fica em `http://localhost:8080`. O banco usa `tarefas` como nome, usuário e senha (veja o `compose.yaml` e o `application.properties`).

## Os quatro passos

Cada passo tem a sua **branch**, então dá para ver exatamente o que mudou de um para o outro, ou recomeçar de qualquer ponto.

| Branch | O que você constrói |
|---|---|
| [`passo-1`](../../tree/passo-1) | Projeto no Spring Initializr, dependências, PostgreSQL no Docker e o primeiro endpoint (`GET /ola`) |
| [`passo-2`](../../tree/passo-2) | Organização em pacotes, entidade `Tarefa` e `TarefaRepository`; o Hibernate cria a tabela `tarefa` |
| [`passo-3`](../../tree/passo-3) | `TarefaService` e `TarefaController` com o CRUD completo, devolvendo a entidade |
| [`passo-4`](../../tree/passo-4) | DTOs com `record`, validação com `@Valid` e tratamento de erros com `@RestControllerAdvice` e `ProblemDetail` |

A branch `main` é o projeto completo.

## Endpoints

| Método | Rota | Descrição | Respostas |
|---|---|---|---|
| `GET` | `/tarefas` | Lista as tarefas | 200 |
| `GET` | `/tarefas/{id}` | Busca uma tarefa | 200 ou 404 |
| `POST` | `/tarefas` | Cria uma tarefa | 201 ou 400 |
| `PUT` | `/tarefas/{id}` | Atualiza uma tarefa | 200 ou 404 |
| `DELETE` | `/tarefas/{id}` | Apaga uma tarefa | 204 ou 404 |

### Exemplo

```bash
curl -X POST localhost:8080/tarefas \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Estudar Spring","descricao":"Ler o guia","concluida":false}'
```

Resposta `201` com a tarefa criada, já com o `id`.

Quando algo dá errado, a API responde no formato `ProblemDetail`:

```bash
curl localhost:8080/tarefas/99
# 404: "Tarefa 99 não encontrada"

curl -X POST localhost:8080/tarefas \
  -H "Content-Type: application/json" \
  -d '{"titulo":""}'
# 400: erros.titulo = "O título é obrigatório"
```

## O que ficou de fora

Spring é um ecossistema enorme e o minicurso só arranhou a superfície. Para continuar estudando:

- Spring Security
- Testes automatizados
- Documentação com Swagger/OpenAPI
- Migrations com Flyway ou Liquibase
- Dockerfile para a aplicação

Um bom ponto de partida são os guias do [spring.io/guides](https://spring.io/guides), como "Building a RESTful Web Service" e "Accessing Data with JPA".

## Autor

**Hian Sebasthian Queiroz Silva**, desenvolvedor full-stack.
Se você refizer o projeto e travar em algum passo, me chama! 🙂
