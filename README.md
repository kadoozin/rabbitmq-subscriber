# RabbitMQ-Subscriber

Serviço responsável por consumir mensagens do **RabbitMQ** e expô-las através de uma API REST.

As mensagens são publicadas no exchange `publisher-exchange` com routing key `publisher.routing.key` pelo projeto irmão [rabbitmq-publisher](https://github.com/kadoozin/rabbitmq-publisher) e consumidas por este subscriber.

## Arquitetura

```mermaid
flowchart LR
    A[Publisher] -->|POST /rabbitmq/publish| B[(RabbitMQ)]
    B -->|consumer| C[Subscriber]
    B -->|management| D[Management UI :15672]
```

Ou, em formato texto:

```
┌─────────────┐     publish     ┌─────────────┐     consume     ┌───────────────┐
│  Publisher  │ ───────────────►│   RabbitMQ  │ ───────────────►│  Subscriber   │
│  :8088      │                 │  :5672      │                  │  :9090        │
└─────────────┘                 └─────────────┘                 └───────────────┘
```

## Stack

- Java 21
- Spring Boot 3.5.14
- RabbitMQ / AMQP
- SpringDoc OpenAPI (Swagger)
- Lombok
- Maven

## Endpoint

### `GET /messages`

Retorna todas as mensagens recebidas do RabbitMQ.

**Response (200 OK):**

```json
[
  {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "content": "Minha mensagem",
    "timestamp": "2026-06-03T10:30:00"
  }
]
```

## Swagger

A documentação interativa da API está disponível em:

[http://localhost:9090/swagger-ui.html](http://localhost:9090/swagger-ui.html)

## Variáveis de Ambiente

| Variável         | Padrão     | Descrição                     |
|------------------|------------|-------------------------------|
| `RABBITMQ_HOST`  | `localhost` | Host do RabbitMQ              |
| `RABBITMQ_PORT`  | `5672`      | Porta do RabbitMQ             |
| `RABBITMQ_USER`  | `guest`     | Usuário do RabbitMQ           |
| `RABBITMQ_PASS`  | `guest`     | Senha do RabbitMQ             |

## Como Executar

### Com Docker Compose

O orquestrador está no repositório do [rabbitmq-publisher](https://github.com/kadoozin/rabbitmq-publisher). Ele sobe três serviços: RabbitMQ, publisher e subscriber.

Para iniciar tudo, clone os dois projetos como pastas irmãs e execute na raiz do `rabbitmq-publisher`:

```bash
git clone https://github.com/kadoozin/rabbitmq-publisher
git clone https://github.com/kadoozin/rabbitmq-subscriber
cd rabbitmq-publisher
docker compose up -d
```

Isso irá iniciar o RabbitMQ, o publisher (`:8088`) e o subscriber (`:9090`).

### Manualmente (sem Docker)

1. Certifique-se de ter o RabbitMQ rodando localmente na porta `5672`.

2. Compile e execute:

```bash
./mvnw spring-boot:run
```

Ou gere o JAR e execute:

```bash
./mvnw package -DskipTests
java -jar target/rabbitmq-subscriber-0.0.1-SNAPSHOT.jar
```

3. Acesse a documentação em [http://localhost:9090/swagger-ui.html](http://localhost:9090/swagger-ui.html).

## Publicar mensagem de teste

Pelo management UI do RabbitMQ (http://localhost:15672, guest/guest), vá em **Exchanges** > `publisher-exchange` > **Publish message** e envie um JSON:

```json
{
  "id": "123",
  "content": "Mensagem de teste",
  "timestamp": "2026-06-03T12:00:00"
}
```

A mensagem aparecerá em `GET http://localhost:9090/messages` e no log do subscriber.
