
# FórumHub API (Challenge Back End)

API REST do FórumHub (desafio Alura), implementando CRUD de tópicos com validação, tratamento global de erros e autenticação via Bearer Token (JWT).

## ✅ Funcionalidades

- Criar tópico (POST) ✅ (requer autenticação)
- Listar tópicos (GET) ✅ (público)
- Buscar tópico por ID (GET) ✅ (público)
- Atualizar tópico (PUT) ✅ (requer autenticação)
- Excluir tópico (DELETE) ✅ (requer autenticação)
- Validações com mensagens claras (400)
- Tratamento global de erros (404/400/500 padronizados)
- Login com geração de token JWT (`/login`)

## 🛠 Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database (em memória)
- Spring Security
- JWT (Bearer Token)

## 🚀 Como rodar o projeto

### 1) Pré-requisitos

- Java 21 instalado
- IntelliJ IDEA (ou IDE de sua preferência)
- Maven (o IntelliJ já gerencia)

### 2) Executar

Abra o projeto no IntelliJ e rode a classe:

```
ForumhubApplication.java
```

A aplicação sobe em:

```
http://localhost:8080
```

## 🧪 Testes no Insomnia/Postman

### 🔐 1) Login (gera token)

**POST** `http://localhost:8080/login`

Body (JSON):

```json
{
  "login": "admin",
  "senha": "123"
}
```

✅ Resposta esperada (200):

```json
{
  "token": "SEU_TOKEN_AQUI"
}
```

Copie o token e use como Bearer Token nas requisições protegidas.

### 🔓 Endpoints públicos (não precisam de token)

#### ✅ Listar tópicos

**GET** `http://localhost:8080/topicos`

Resposta:

```json
[]
```

ou lista com tópicos cadastrados.

#### ✅ Buscar tópico por ID

**GET** `http://localhost:8080/topicos/{id}`

Exemplo: **GET** `http://localhost:8080/topicos/1`

### 🔒 Endpoints protegidos (precisam de Bearer Token)

Em Auth (Insomnia/Postman), selecione:

- Bearer Token
- Cole o token obtido no `/login`

#### ✅ Criar tópico

**POST** `http://localhost:8080/topicos`

Body:

```json
{
  "titulo": "Meu primeiro tópico",
  "mensagem": "Conteúdo do tópico"
}
```

✅ Resposta esperada: 201 Created

#### ✅ Atualizar tópico

**PUT** `http://localhost:8080/topicos/{id}`

Exemplo: **PUT** `http://localhost:8080/topicos/1`

Body:

```json
{
  "titulo": "Título atualizado",
  "mensagem": "Mensagem atualizada"
}
```

✅ Resposta esperada: 200 OK

#### ✅ Excluir tópico

**DELETE** `http://localhost:8080/topicos/{id}`

Exemplo: **DELETE** `http://localhost:8080/topicos/1`

✅ Resposta esperada: 204 No Content

### ✅ Validações (400 Bad Request)

Exemplo: criar tópico inválido

**POST** `http://localhost:8080/topicos` (com token)

Body:

```json
{
  "titulo": "",
  "mensagem": ""
}
```

Resposta esperada (400):

```json
{
  "status": 400,
  "erros": {
    "titulo": "O título é obrigatório",
    "mensagem": "A mensagem é obrigatória"
  }
}
```

### ✅ Erros padronizados (404 Not Found)

Exemplo: buscar tópico inexistente

**GET** `http://localhost:8080/topicos/999`

Resposta esperada (404):

```json
{
  "status": 404,
  "erro": "Tópico com id 999 não encontrado"
}
```

## 🗃 Banco de dados

Este projeto usa H2 em memória.

✅ **Observação importante:**

- Ao reiniciar a aplicação, os dados são perdidos.
- Para persistência real, pode-se migrar para PostgreSQL/MySQL.

## 🔐 Observação sobre JWT

Este projeto utiliza uma chave de JWT apenas para desenvolvimento definida no `application.properties`.

Em ambiente produtivo, recomenda-se armazenar segredos usando variáveis de ambiente.

## 👤 Autor

Alan Dias

