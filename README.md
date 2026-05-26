<div align="center">

# EstacionAqui

**Plataforma inteligente de gerenciamento e reserva de vagas de estacionamento**

[![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow?style=for-the-badge)](.)
[![License](https://img.shields.io/badge/license-MIT-blue?style=for-the-badge)](./LICENSE)
[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/)
[![React](https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge&logo=react&logoColor=black)](https://react.dev/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-ready-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)

</div>

---

## Sobre o Projeto

O **EstacionAqui** e uma plataforma web e mobile que conecta motoristas a estacionamentos em tempo real. O sistema permite reservar vagas com antecedencia, acompanhar ocupacao no mapa, realizar pagamentos online e gerenciar multiplos estacionamentos por um painel administrativo.

## Funcionalidades

| Modulo | Funcionalidades |
|--------|----------------|
| Autenticacao | Cadastro, login, recuperacao de senha, perfis |
| Mapa | Estacionamentos proximos, vagas em tempo real |
| Reservas | Reserva antecipada, cancelamento, check-in/out, QR Code |
| Pagamento | Cartao, Pix, carteira digital, historico |
| Gestao | Cadastro de estacionamentos, tarifas, relatorios |
| Admin | Dashboard com metricas, usuarios, transacoes |

## Tecnologias

### Backend
- Java 21 + Spring Boot 3.3
- Spring Security 6 + JWT
- PostgreSQL 16 + Flyway
- Redis 7
- Swagger / OpenAPI 3

### Frontend
- React 18 + TypeScript + Vite
- Tailwind CSS
- Zustand + React Query
- Leaflet.js (mapas)

### Infra
- Docker + Docker Compose
- GitHub Actions (CI/CD)
- Nginx

## Estrutura de Pastas

```
EstacionAqui/
├── backend/          # API REST - Spring Boot
│   ├── src/main/java/com/estacionaqui/
│   │   ├── config/       # Configuracoes (Security, Swagger)
│   │   ├── controller/   # Controllers REST
│   │   ├── dto/          # Data Transfer Objects
│   │   ├── entity/       # Entidades JPA
│   │   ├── enums/        # Enumeracoes
│   │   ├── security/     # JWT, filtros
│   │   └── service/      # Regras de negocio
│   └── src/main/resources/
│       ├── db/migration/ # Scripts Flyway
│       └── application.yml
├── frontend/         # SPA - React + Vite + TypeScript
│   └── src/
│       ├── components/   # Componentes reutilizaveis
│       ├── pages/        # Paginas da aplicacao
│       ├── services/     # Integracao com a API
│       ├── stores/       # Zustand stores
│       └── types/        # Tipos TypeScript
├── docs/             # Documentacao
├── infra/            # Nginx, scripts
├── .github/          # Actions CI/CD, templates de issue
├── docker-compose.yml
└── docker-compose.dev.yml
```

## Instalacao e Execucao

### Pre-requisitos
- Git, Docker + Docker Compose

### Rodar com Docker (recomendado)

```bash
git clone https://github.com/SEU_USUARIO/EstacionAqui.git
cd EstacionAqui
cp .env.example .env
docker-compose up -d
```

- Frontend: http://localhost:3000
- Backend: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html

### Rodar localmente (desenvolvimento)

```bash
# Apenas infra (banco + redis)
docker-compose -f docker-compose.dev.yml up -d

# Backend
cd backend && ./mvnw spring-boot:run

# Frontend
cd frontend && npm install && npm run dev
```

## Convencao de Branches

```
main        - Producao (protegida)
develop     - Desenvolvimento
feature/    - Novas funcionalidades
fix/        - Correcao de bugs
hotfix/     - Correcao urgente em producao
docs/       - Documentacao
```

Exemplos:
```bash
git checkout -b feature/autenticacao-jwt
git checkout -b fix/calculo-tarifa
git checkout -b docs/documentacao-api
```

## Convencao de Commits

```
feat(escopo): descricao curta
fix(escopo): corrigir bug X
docs: atualizar README
test(auth): adicionar testes de login
chore: atualizar dependencias
```

## Roadmap

- Sprint 0 - Setup e planejamento
- Sprint 1 - Autenticacao (registro, login JWT)
- Sprint 2 - Mapa + estacionamentos + vagas
- Sprint 3 - Reservas + pagamentos
- Sprint 4 - Painel admin + notificacoes
- Sprint 5 - Qualidade, testes, deploy

## Equipe

| Nome | Papel |
|------|-------|
| [Nome 1] | Tech Lead / Backend |
| [Nome 2] | Backend Developer |
| [Nome 3] | Frontend Developer |
| [Nome 4] | Mobile Developer |
| [Nome 5] | DevOps / Full Stack |

## Licenca

MIT License - veja [LICENSE](./LICENSE)

---

<div align="center">
Desenvolvido pela equipe EstacionAqui
</div>
