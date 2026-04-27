# RPG Inventory API

API REST construída com Spring Boot, Spring Data JPA e H2 Database para gerenciar itens de inventário de RPG.

## Funcionalidades

- Criar item
- Listar itens
- Buscar item por ID
- Atualizar item
- Deletar item
- Equipar armas e armaduras
- Desequipar itens
- Consumir poções e materiais
- Filtrar itens por nome, tipo, raridade e status de equipado
- Validar dados de entrada
- Retornar erros padronizados com tratamento global de exceções

## Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Gradle

## Pré-requisitos

- Java 21 ou superior
- Gradle

## Setup

1. Clone o repositório:

```bash
git clone https://github.com/danitsdev/rpg_inventory_api
```

2. Acesse a pasta do projeto:

```bash
cd rpg_inventory_api
```

3. Execute a aplicação:

```bash
./gradlew bootRun
```

4. A API estará disponível em:

```txt
http://localhost:8080
```

5. H2 Console disponível em:

```txt
http://localhost:8080/h2-console
```

Configuração padrão do H2:

```txt
JDBC URL: jdbc:h2:mem:inventariodb
User: sa
Password: password
```

Verifique o arquivo `application.properties` caso tenha alterado essas configurações.

## Tipos e raridades aceitos

### Item types

```txt
WEAPON
ARMOR
POTION
MATERIAL
QUEST
```

### Rarities

```txt
COMMON
RARE
EPIC
LEGENDARY
```

## Testando a API

Na raiz do projeto existe o arquivo **`RPG_Inventory_API.postman_collection.json`**.
Você pode importar esse arquivo diretamente no **Postman**, **Insomnia** ou **Bruno** para ter todos os endpoints, corpos de requisição e filtros já configurados e prontos para testar!


## Endpoints

### Criar item

`POST /items`

Exemplo de requisição:

```json
{
  "name": "Obsidian Sword",
  "type": "WEAPON",
  "rarity": "EPIC",
  "quantity": 1
}
```

Exemplo de resposta:

```json
{
  "id": 1,
  "name": "Obsidian Sword",
  "type": "WEAPON",
  "rarity": "EPIC",
  "quantity": 1,
  "equipped": false,
  "createdAt": "2026-04-27T01:30:00",
  "updatedAt": "2026-04-27T01:30:00"
}
```

### Listar itens

`GET /items`

Filtros opcionais, caso implementados no mesmo endpoint:

```txt
/items?name=Obsidian&type=WEAPON&rarity=EPIC&equipped=false
```

Se os filtros estiverem em endpoints separados, ajuste esta seção conforme o código do projeto.

### Buscar item por ID

`GET /items/{id}`

### Atualizar item

`PUT /items/{id}`

Exemplo de requisição:

```json
{
  "name": "Obsidian Greatsword",
  "type": "WEAPON",
  "rarity": "LEGENDARY",
  "quantity": 1
}
```

### Deletar item

`DELETE /items/{id}`

Resposta esperada:

```txt
204 No Content
```

### Equipar item

`PATCH /items/{id}/equip`

Apenas itens do tipo `WEAPON` e `ARMOR` podem ser equipados.

### Desequipar item

`PATCH /items/{id}/unequip`

### Consumir item

`PATCH /items/{id}/consume?quantity=1`

Apenas itens do tipo `POTION` e `MATERIAL` podem ser consumidos.

## Tratamento de erros

A API retorna respostas padronizadas para erros de negócio, validação e recursos não encontrados.

### Erro de validação

```json
{
  "message": "Validation failed",
  "status": 400,
  "timestamp": "2026-04-27T01:46:21",
  "errors": [
    {
      "field": "quantity",
      "message": "Quantity must be at least 1"
    }
  ]
}
```

### Item não encontrado

```json
{
  "message": "Item not found",
  "status": 404,
  "timestamp": "2026-04-27T01:46:21",
  "errors": []
}
```

### Regra de negócio inválida

Exemplo: tentar equipar uma poção.

```json
{
  "message": "Only weapons and armor can be equipped",
  "status": 400,
  "timestamp": "2026-04-27T01:46:21",
  "errors": []
}
```

## Prints

### Criando um item

![Criando item](images/create_item.png)

### Listando itens

![Listando itens](images/list_items.png)

### Erro ao equipar item inválido

![Erro ao equipar item inválido](images/error_equip.png)

## Aprendizados

- Implementação de um CRUD completo usando Spring Boot e Spring Data JPA.
- Uso do padrão DTO para separar entrada, saída e entidade de banco.
- Mapeamento de entidades para respostas da API.
- Tratamento global de exceções com `@RestControllerAdvice`.
- Padronização de respostas de erro.
- Validação de dados de entrada com Bean Validation (`@Valid`, `@NotBlank`, `@NotNull`, `@Min`, etc).
- Criação de regras de negócio para equipar, desequipar e consumir itens.
- Uso de consultas com Spring Data JPA para filtros por nome, tipo, raridade e status de equipado.

## Próximos passos

- Substituir o H2 por PostgreSQL.
- Adicionar testes automatizados.
- Criar migrations com Flyway.
- Implementar autenticação e autorização.