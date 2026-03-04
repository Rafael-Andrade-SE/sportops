# SportOps API

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.5.11-green?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql" />
  <img src="https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker" />
  <img src="https://img.shields.io/badge/JWT-Auth-black?style=for-the-badge&logo=jsonwebtokens" />
</p>

---

## 🌐 Languages / Idiomas

- [🇧🇷 Português Brasil](#-português-brasil)
- [🇵🇹 Português Portugal](#-português-portugal)
- [🇬🇧 English](#-english)

---

## 🇧🇷 Português Brasil

### Sobre o Projeto

**SportOps** é uma API RESTful B2B desenvolvida para a gestão logística de clubes e federações esportivas. A plataforma permite gerenciar atletas, equipamentos, agenda de eventos e escalações de jogos de forma segura e eficiente.

### Funcionalidades

- **Atletas** — Cadastro, atualização, desativação e listagem paginada
- **Equipamentos** — Controle de inventário com categorias e condições
- **Agenda** — Gestão de treinos, partidas, viagens e reuniões
- **Escalações** — Montagem de lineups com relacionamento Many-to-Many entre atletas
- **Autenticação JWT** — Registro, login e proteção de rotas com token
- **Controle de Acesso (RBAC)** — Roles: `ADMIN`, `MANAGER`, `VIEWER`
- **Paginação** — Todos os endpoints de listagem suportam paginação e ordenação
- **Swagger UI** — Documentação interativa da API

### Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.11 |
| Spring Security | 6.5.8 |
| PostgreSQL | 16 |
| Flyway | 11.7.2 |
| jjwt | 0.12.6 |
| Lombok | 1.18.42 |
| SpringDoc OpenAPI | 2.8.8 |
| Docker | - |

### Como Executar

#### Pré-requisitos

- Docker e Docker Compose instalados

#### Passo a passo

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/sportops.git
cd sportops

# Suba todos os serviços
docker-compose up --build
```

A aplicação estará disponível em `http://localhost:8080`

#### Documentação Swagger

Acesse `http://localhost:8080/swagger-ui/index.html`

### Endpoints Principais

#### Auth
| Método | Rota | Descrição | Acesso |
|---|---|---|---|
| POST | `/api/v1/auth/register` | Registrar usuário | Público |
| POST | `/api/v1/auth/login` | Login | Público |

#### Athletes
| Método | Rota | Descrição | Acesso |
|---|---|---|---|
| POST | `/api/v1/athletes` | Criar atleta | ADMIN, MANAGER |
| GET | `/api/v1/athletes` | Listar (paginado) | Todos |
| GET | `/api/v1/athletes/{id}` | Buscar por ID | Todos |
| PUT | `/api/v1/athletes/{id}` | Atualizar | ADMIN, MANAGER |
| PATCH | `/api/v1/athletes/{id}/deactivate` | Desativar | ADMIN |

#### Equipment
| Método | Rota | Descrição | Acesso |
|---|---|---|---|
| POST | `/api/v1/equipment` | Criar equipamento | ADMIN, MANAGER |
| GET | `/api/v1/equipment` | Listar (paginado) | Todos |
| GET | `/api/v1/equipment/{id}` | Buscar por ID | Todos |
| GET | `/api/v1/equipment/category/{category}` | Filtrar por categoria | Todos |
| PUT | `/api/v1/equipment/{id}` | Atualizar | ADMIN, MANAGER |
| PATCH | `/api/v1/equipment/{id}/deactivate` | Desativar | ADMIN |

#### Schedules
| Método | Rota | Descrição | Acesso |
|---|---|---|---|
| POST | `/api/v1/schedules` | Criar evento | ADMIN, MANAGER |
| GET | `/api/v1/schedules` | Listar (paginado) | Todos |
| GET | `/api/v1/schedules/{id}` | Buscar por ID | Todos |
| GET | `/api/v1/schedules/type/{eventType}` | Filtrar por tipo | Todos |
| GET | `/api/v1/schedules/range` | Filtrar por período | Todos |
| PUT | `/api/v1/schedules/{id}` | Atualizar | ADMIN, MANAGER |
| PATCH | `/api/v1/schedules/{id}/cancel` | Cancelar | ADMIN |

#### Lineups
| Método | Rota | Descrição | Acesso |
|---|---|---|---|
| POST | `/api/v1/lineups` | Criar escalação | ADMIN, MANAGER |
| GET | `/api/v1/lineups` | Listar (paginado) | Todos |
| GET | `/api/v1/lineups/{id}` | Buscar por ID | Todos |
| PUT | `/api/v1/lineups/{id}` | Atualizar | ADMIN, MANAGER |
| PATCH | `/api/v1/lineups/{id}/cancel` | Cancelar | ADMIN |

### Variáveis de Ambiente

| Variável | Descrição | Padrão |
|---|---|---|
| `SPRING_DATASOURCE_URL` | URL do banco de dados | `jdbc:postgresql://postgres:5432/sportops` |
| `SPRING_DATASOURCE_USERNAME` | Usuário do banco | `sportops` |
| `SPRING_DATASOURCE_PASSWORD` | Senha do banco | `sportops123` |
| `JWT_SECRET` | Chave secreta JWT (Base64) | - |
| `JWT_EXPIRATION` | Expiração do token em ms | `86400000` (24h) |

### Arquitetura

```
src/main/java/com/sportops/
├── athlete/
│   ├── controller/
│   ├── domain/
│   ├── dto/
│   ├── repository/
│   └── service/
├── equipment/
├── lineup/
├── schedule/
├── user/
└── shared/
    ├── config/
    ├── exception/
    └── security/
```

---

## 🇵🇹 Português Portugal

### Sobre o Projeto

**SportOps** é uma API RESTful B2B desenvolvida para a gestão logística de clubes e federações desportivas. A plataforma permite gerir atletas, equipamentos, agenda de eventos e escalações de jogos de forma segura e eficiente.

### Funcionalidades

- **Atletas** — Registo, atualização, desativação e listagem paginada
- **Equipamentos** — Controlo de inventário com categorias e condições
- **Agenda** — Gestão de treinos, partidas, viagens e reuniões
- **Escalações** — Composição de lineups com relação Many-to-Many entre atletas
- **Autenticação JWT** — Registo, login e proteção de rotas com token
- **Controlo de Acesso (RBAC)** — Funções: `ADMIN`, `MANAGER`, `VIEWER`
- **Paginação** — Todos os endpoints de listagem suportam paginação e ordenação
- **Swagger UI** — Documentação interativa da API

### Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.11 |
| Spring Security | 6.5.8 |
| PostgreSQL | 16 |
| Flyway | 11.7.2 |
| jjwt | 0.12.6 |
| Lombok | 1.18.42 |
| SpringDoc OpenAPI | 2.8.8 |
| Docker | - |

### Como Executar

#### Pré-requisitos

- Docker e Docker Compose instalados

#### Passo a passo

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/sportops.git
cd sportops

# Inicie todos os serviços
docker-compose up --build
```

A aplicação estará disponível em `http://localhost:8080`

#### Documentação Swagger

Aceda a `http://localhost:8080/swagger-ui/index.html`

### Arquitectura

```
src/main/java/com/sportops/
├── athlete/
│   ├── controller/
│   ├── domain/
│   ├── dto/
│   ├── repository/
│   └── service/
├── equipment/
├── lineup/
├── schedule/
├── user/
└── shared/
    ├── config/
    ├── exception/
    └── security/
```

---

## 🇬🇧 English

### About the Project

**SportOps** is a B2B RESTful API developed for logistics management of sports clubs and federations. The platform allows managing athletes, equipment, event schedules and match lineups in a secure and efficient way.

### Features

- **Athletes** — Registration, update, deactivation and paginated listing
- **Equipment** — Inventory control with categories and conditions
- **Schedule** — Management of training sessions, matches, travels and meetings
- **Lineups** — Building lineups with Many-to-Many relationship between athletes
- **JWT Authentication** — Registration, login and route protection with token
- **Role-Based Access Control (RBAC)** — Roles: `ADMIN`, `MANAGER`, `VIEWER`
- **Pagination** — All listing endpoints support pagination and sorting
- **Swagger UI** — Interactive API documentation

### Tech Stack

| Technology | Version |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.11 |
| Spring Security | 6.5.8 |
| PostgreSQL | 16 |
| Flyway | 11.7.2 |
| jjwt | 0.12.6 |
| Lombok | 1.18.42 |
| SpringDoc OpenAPI | 2.8.8 |
| Docker | - |

### Getting Started

#### Prerequisites

- Docker and Docker Compose installed

#### Steps

```bash
# Clone the repository
git clone https://github.com/your-username/sportops.git
cd sportops

# Start all services
docker-compose up --build
```

The application will be available at `http://localhost:8080`

#### Swagger Documentation

Access `http://localhost:8080/swagger-ui/index.html`

### API Endpoints

#### Auth
| Method | Route | Description | Access |
|---|---|---|---|
| POST | `/api/v1/auth/register` | Register user | Public |
| POST | `/api/v1/auth/login` | Login | Public |

#### Athletes
| Method | Route | Description | Access |
|---|---|---|---|
| POST | `/api/v1/athletes` | Create athlete | ADMIN, MANAGER |
| GET | `/api/v1/athletes` | List (paginated) | All |
| GET | `/api/v1/athletes/{id}` | Find by ID | All |
| PUT | `/api/v1/athletes/{id}` | Update | ADMIN, MANAGER |
| PATCH | `/api/v1/athletes/{id}/deactivate` | Deactivate | ADMIN |

#### Equipment
| Method | Route | Description | Access |
|---|---|---|---|
| POST | `/api/v1/equipment` | Create equipment | ADMIN, MANAGER |
| GET | `/api/v1/equipment` | List (paginated) | All |
| GET | `/api/v1/equipment/{id}` | Find by ID | All |
| GET | `/api/v1/equipment/category/{category}` | Filter by category | All |
| PUT | `/api/v1/equipment/{id}` | Update | ADMIN, MANAGER |
| PATCH | `/api/v1/equipment/{id}/deactivate` | Deactivate | ADMIN |

#### Schedules
| Method | Route | Description | Access |
|---|---|---|---|
| POST | `/api/v1/schedules` | Create event | ADMIN, MANAGER |
| GET | `/api/v1/schedules` | List (paginated) | All |
| GET | `/api/v1/schedules/{id}` | Find by ID | All |
| GET | `/api/v1/schedules/type/{eventType}` | Filter by type | All |
| GET | `/api/v1/schedules/range` | Filter by date range | All |
| PUT | `/api/v1/schedules/{id}` | Update | ADMIN, MANAGER |
| PATCH | `/api/v1/schedules/{id}/cancel` | Cancel | ADMIN |

#### Lineups
| Method | Route | Description | Access |
|---|---|---|---|
| POST | `/api/v1/lineups` | Create lineup | ADMIN, MANAGER |
| GET | `/api/v1/lineups` | List (paginated) | All |
| GET | `/api/v1/lineups/{id}` | Find by ID | All |
| PUT | `/api/v1/lineups/{id}` | Update | ADMIN, MANAGER |
| PATCH | `/api/v1/lineups/{id}/cancel` | Cancel | ADMIN |

### Environment Variables

| Variable | Description | Default |
|---|---|---|
| `SPRING_DATASOURCE_URL` | Database URL | `jdbc:postgresql://postgres:5432/sportops` |
| `SPRING_DATASOURCE_USERNAME` | Database user | `sportops` |
| `SPRING_DATASOURCE_PASSWORD` | Database password | `sportops123` |
| `JWT_SECRET` | JWT secret key (Base64) | - |
| `JWT_EXPIRATION` | Token expiration in ms | `86400000` (24h) |

### Project Structure

```
src/main/java/com/sportops/
├── athlete/
│   ├── controller/
│   ├── domain/
│   ├── dto/
│   ├── repository/
│   └── service/
├── equipment/
├── lineup/
├── schedule/
├── user/
└── shared/
    ├── config/
    ├── exception/
    └── security/
```

### License

This project is licensed under the MIT License.
