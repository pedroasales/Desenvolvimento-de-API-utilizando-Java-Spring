# API Pet Shop

API REST desenvolvida em **Java Spring Boot** para gerenciamento de um e-commerce de pet shop.

## Tecnologias

- Java 17
- Spring Boot 3.3
- Spring Data JPA
- PostgreSQL
- Spring Validation
- Swagger (SpringDoc OpenAPI)
- Maven
- Lombok

## Funcionalidades

- CRUD de **Categorias**
- CRUD de **Produtos** (com vínculo à categoria)
- CRUD de **Clientes**
- CRUD de **Pedidos** (com itens vinculados a produtos)
- Validação de dados de entrada
- Tratamento global de exceções
- Documentação automática via Swagger

## Pré-requisitos

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)
- [PostgreSQL 14+](https://www.postgresql.org/)

## Configuração do banco

1. Crie o banco de dados:

```sql
CREATE DATABASE petshop;
```

> O script completo está em `database/schema.sql`.

2. Copie o arquivo de configuração:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

3. Edite `application.properties` com seu usuário e senha do PostgreSQL.

## Como executar

```bash
mvn spring-boot:run
```

A API estará disponível em: **http://localhost:8080**

## Documentação Swagger

Após iniciar a aplicação, acesse:

**http://localhost:8080/swagger-ui.html**

## Endpoints

| Recurso    | Método | Rota                          | Descrição                |
|------------|--------|-------------------------------|--------------------------|
| Categorias | GET    | `/categorias`                 | Listar todas             |
| Categorias | GET    | `/categorias/{id}`            | Buscar por ID            |
| Categorias | POST   | `/categorias`                 | Criar                    |
| Categorias | PUT    | `/categorias/{id}`            | Atualizar                |
| Categorias | DELETE | `/categorias/{id}`            | Remover                  |
| Produtos   | GET    | `/produtos`                   | Listar todos             |
| Produtos   | GET    | `/produtos/{id}`              | Buscar por ID            |
| Produtos   | POST   | `/produtos`                   | Criar                    |
| Produtos   | PUT    | `/produtos/{id}`              | Atualizar                |
| Produtos   | DELETE | `/produtos/{id}`              | Remover                  |
| Clientes   | GET    | `/clientes`                   | Listar todos             |
| Clientes   | GET    | `/clientes/{id}`              | Buscar por ID            |
| Clientes   | POST   | `/clientes`                   | Criar                    |
| Clientes   | PUT    | `/clientes/{id}`              | Atualizar                |
| Clientes   | DELETE | `/clientes/{id}`              | Remover                  |
| Pedidos    | GET    | `/pedidos`                    | Listar todos             |
| Pedidos    | GET    | `/pedidos/{id}`               | Buscar por ID            |
| Pedidos    | GET    | `/pedidos/cliente/{clienteId}`| Listar por cliente       |
| Pedidos    | POST   | `/pedidos`                    | Criar (com itens)        |
| Pedidos    | PATCH  | `/pedidos/{id}/status`        | Atualizar status         |
| Pedidos    | DELETE | `/pedidos/{id}`               | Remover (restaura estoque)|

### Exemplo: criar pedido

```json
POST /pedidos
{
  "clienteId": 1,
  "itens": [
    { "produtoId": 1, "quantidade": 2 }
  ]
}
```

Status possíveis: `PENDENTE`, `CONFIRMADO`, `CANCELADO`, `ENTREGUE`.

## Testando com Postman

Importe a collection em `postman/Petshop-API.postman_collection.json`.

Ordem sugerida de testes:

1. Criar categoria
2. Criar produto (informando `"categoria": { "id": 1 }`)
3. Criar cliente
4. Criar pedido com itens

## Estrutura do projeto

```
src/main/java/com/petshop/api/
├── config/          # Configuração Swagger
├── controller/      # Controllers REST
├── dto/             # DTOs de requisição
├── entity/          # Entidades JPA
├── exception/       # Tratamento de erros
├── repository/      # Repositórios JPA
└── service/         # Regras de negócio
```

## Modelo de dados

```
Categoria 1──N Produto
Cliente   1──N Pedido
Pedido    1──N ItemPedido N──1 Produto
```

## Autor

Projeto acadêmico — API REST para Pet Shop E-commerce.
