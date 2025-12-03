# Authentication API

API de autenticação com Spring Boot que implementa um API Gateway como ponto de entrada único para os endpoints de autenticação. A aplicação utiliza JWT (JSON Web Tokens) para autenticação e Spring Cloud Gateway para roteamento.

## Conceito

Esta aplicação implementa uma arquitetura onde o **API Gateway** funciona como único ponto de acesso externo. Os endpoints de autenticação (`/login` e `/register`) são acessíveis apenas através do gateway, garantindo que a aplicação de autenticação não exponha suas portas diretamente. O gateway roteia as requisições internamente para os controllers da aplicação.

## Tecnologias

- **Java 21**
- **Spring Boot 3.5.8**
- **Spring Security** - Autenticação e autorização
- **Spring Cloud Gateway** - API Gateway
- **JWT (JSON Web Tokens)** - Tokens de autenticação
- **Spring Data JPA** - Persistência de dados
- **H2 Database** - Banco de dados em memória
- **Maven** - Gerenciamento de dependências
- **Docker** - Containerização

## Estrutura

A aplicação está organizada em camadas:

- **Entity**: Entidade `User` que implementa `UserDetails` do Spring Security
- **Repository**: `UserRepository` para acesso aos dados
- **DTOs**: `RegisterRequest`, `LoginRequest` e `AuthResponse`
- **Service**: `AuthService`, `JwtService` e `UserDetailsServiceImpl`
- **Controller**: `AuthController` com endpoints de autenticação
- **Config**: `SecurityConfig` e `GatewayConfig`
- **Exception**: `GlobalExceptionHandler` para tratamento centralizado de exceções

## Rotas

Todas as rotas são acessíveis através do API Gateway na porta **8080**:

### POST /login

Autentica um usuário e retorna um token JWT.

**Request Body:**
```json
{
  "email": "usuario@example.com",
  "password": "senha123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "usuario@example.com"
}
```

### POST /register

Registra um novo usuário e retorna um token JWT.

**Request Body:**
```json
{
  "email": "novo@example.com",
  "password": "senha123"
}
```

**Validações:**
- Email deve ser válido e obrigatório
- Senha deve ter no mínimo 6 caracteres

**Response (201 Created):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "novo@example.com"
}
```

**Erros possíveis:**
- `400 Bad Request`: Email já está em uso ou dados inválidos
- `401 Unauthorized`: Credenciais inválidas (no login)

## Executando a Aplicação

### Pré-requisitos

- Docker
- Docker Compose

### Executar com Docker Compose

```bash
docker compose up -d
```

A aplicação estará disponível em `http://localhost:8080`

### Parar a aplicação

```bash
docker compose down
```

## Configuração

A aplicação utiliza as seguintes configurações (definidas em `application.properties`):

- **Porta**: 8080
- **Banco de dados**: H2 em memória
- **JWT Expiration**: 24 horas (86400000 ms)
- **H2 Console**: Habilitado em `/h2-console`

## Segurança

- Senhas são criptografadas usando **BCrypt**
- Autenticação **stateless** com JWT
- Endpoints internos (`/api/auth/*`) não são acessíveis externamente, apenas através do gateway
- Validação de dados de entrada com Bean Validation

## Exemplo de Uso

### Registrar um novo usuário

```bash
curl -X POST http://localhost:8080/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@example.com",
    "password": "senha123"
  }'
```

### Fazer login

```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@example.com",
    "password": "senha123"
  }'
```

## Observações

- O banco de dados H2 é em memória, então os dados são perdidos ao reiniciar a aplicação
- O token JWT retornado deve ser usado no header `Authorization: Bearer <token>` para acessar recursos protegidos

