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

---

## 📋 Requisitos Funcionais

| ID | Requisito | Prioridade | Sprint |
|----|-----------|------------|--------|
| RF-01 | O sistema deve permitir cadastro de usuários com nome, e-mail, senha, CPF e telefone | Alta | 1 |
| RF-02 | O sistema deve autenticar usuários via e-mail e senha, retornando token JWT | Alta | 1 |
| RF-03 | O sistema deve permitir recuperação de senha via e-mail | Média | 1 |
| RF-04 | O sistema deve diferenciar perfis de acesso: Motorista, Operador e Administrador | Alta | 1 |
| RF-05 | O sistema deve exibir estacionamentos próximos com base na localização do usuário | Alta | 2 |
| RF-06 | O sistema deve exibir no mapa a disponibilidade de vagas em tempo real | Alta | 2 |
| RF-07 | O sistema deve permitir filtrar estacionamentos por preço, distância e disponibilidade | Média | 2 |
| RF-08 | O sistema deve exibir detalhes do estacionamento (endereço, preço, horário, fotos) | Alta | 2 |
| RF-09 | O sistema deve permitir ao motorista reservar uma vaga com data e hora | Alta | 2 |
| RF-10 | O sistema deve calcular automaticamente o valor estimado da reserva | Alta | 2 |
| RF-11 | O sistema deve gerar QR Code único para cada reserva confirmada | Alta | 3 |
| RF-12 | O sistema deve registrar check-in e check-out do veículo | Alta | 3 |
| RF-13 | O sistema deve permitir cancelamento de reserva com política de reembolso | Média | 3 |
| RF-14 | O sistema deve processar pagamentos via cartão de crédito, débito e Pix | Alta | 3 |
| RF-15 | O sistema deve emitir recibo/comprovante de pagamento | Média | 3 |
| RF-16 | O sistema deve exibir histórico de reservas e pagamentos do motorista | Média | 3 |
| RF-17 | O sistema deve permitir cadastro de múltiplos veículos por usuário | Média | 2 |
| RF-18 | O operador deve poder cadastrar e gerenciar seu estacionamento | Alta | 2 |
| RF-19 | O operador deve poder configurar tarifas, horários e tipos de vagas | Alta | 2 |
| RF-20 | O operador deve poder visualizar o mapa de ocupação em tempo real | Alta | 2 |
| RF-21 | O sistema deve enviar notificações de confirmação, lembrete e expiração de reserva | Média | 4 |
| RF-22 | O administrador deve ter acesso a dashboard com métricas da plataforma | Média | 4 |
| RF-23 | O administrador deve poder gerenciar usuários e estacionamentos cadastrados | Média | 4 |
| RF-24 | O sistema deve gerar relatórios financeiros para operadores | Baixa | 4 |
| RF-25 | O sistema deve suportar avaliação do estacionamento pelo motorista após uso | Baixa | 5 |

---

## 🔒 Requisitos Não Funcionais

| ID | Requisito | Categoria | Critério de Aceitação |
|----|-----------|-----------|----------------------|
| RNF-01 | O sistema deve responder às requisições da API em no máximo 2 segundos | Desempenho | 95% das requisições abaixo de 2s sob carga normal |
| RNF-02 | O sistema deve suportar pelo menos 500 usuários simultâneos | Escalabilidade | Sem degradação perceptível até 500 conexões |
| RNF-03 | A disponibilidade do sistema deve ser de no mínimo 99% | Disponibilidade | Máximo 7h de downtime por mês |
| RNF-04 | As senhas devem ser armazenadas com hash BCrypt (custo mínimo 10) | Segurança | Nenhuma senha em texto puro no banco |
| RNF-05 | Toda comunicação deve usar HTTPS/TLS 1.2+ | Segurança | Certificado SSL válido em produção |
| RNF-06 | Tokens JWT devem expirar em 24h (access) e 7 dias (refresh) | Segurança | Tokens expirados rejeitados pela API |
| RNF-07 | O sistema deve estar em conformidade com a LGPD | Legal | Dados pessoais criptografados, consentimento registrado |
| RNF-08 | O frontend deve carregar em menos de 3 segundos em conexão 4G | Desempenho | Lighthouse Performance Score > 80 |
| RNF-09 | A interface deve ser responsiva para mobile, tablet e desktop | Usabilidade | Funcional em telas de 320px a 1920px |
| RNF-10 | O código deve ter cobertura mínima de 70% por testes unitários | Qualidade | Relatório de cobertura gerado no CI |
| RNF-11 | O sistema deve usar cache Redis para consultas frequentes de estacionamentos | Desempenho | TTL de 60s para listagem de vagas |
| RNF-12 | O banco de dados deve ter backup automático diário | Confiabilidade | Backup retido por 30 dias |
| RNF-13 | Logs de erros críticos devem ser monitorados e alertados | Observabilidade | Alerta em menos de 5 minutos após falha crítica |
| RNF-14 | A API deve seguir os padrões REST e ser documentada via Swagger | Manutenibilidade | 100% dos endpoints documentados |
| RNF-15 | O sistema deve suportar internacionalização (pt-BR como padrão) | Usabilidade | Textos e formatos de data/moeda em pt-BR |

---

## 🚀 MVP — Minimum Viable Product

O MVP do EstacionAqui representa a versão mínima funcional que entrega valor real aos usuários. Dividido em **3 fases**:

### 🟢 MVP 1 — Produto Viável (Sprints 1 e 2)
> **Meta:** Usuário consegue encontrar e reservar uma vaga

- [x] Cadastro e login de motorista
- [x] Visualização de estacionamentos no mapa
- [x] Listagem de vagas disponíveis em tempo real
- [x] Reserva simples de vaga (sem pagamento online)
- [x] Check-in via QR Code
- [x] Cadastro de estacionamento pelo operador

### 🟡 MVP 2 — Produto Completo (Sprint 3)
> **Meta:** Experiência de pagamento e histórico completos

- [ ] Pagamento online via Pix e cartão
- [ ] Check-out automático com cálculo de valor final
- [ ] Histórico de reservas e comprovantes
- [ ] Cancelamento de reserva com reembolso
- [ ] Notificações de confirmação por e-mail

### 🔵 MVP 3 — Produto Escalável (Sprints 4 e 5)
> **Meta:** Plataforma pronta para crescimento**

- [ ] Painel administrativo completo
- [ ] Relatórios financeiros para operadores
- [ ] Notificações push mobile
- [ ] Avaliação de estacionamentos
- [ ] Deploy em produção com CI/CD completo

---

## 📖 User Stories

### 👤 Motorista

| ID | Como motorista... | Quero... | Para... | Critérios de Aceitação | Prioridade |
|----|-------------------|----------|---------|------------------------|------------|
| US-01 | me cadastrar na plataforma | criar minha conta com nome, e-mail e senha | acessar todas as funcionalidades | Conta criada, e-mail de boas-vindas recebido, login funcionando | 🔴 Alta |
| US-02 | fazer login | entrar com meu e-mail e senha | acessar minha conta de forma segura | Token JWT gerado, redirecionado para o mapa | 🔴 Alta |
| US-03 | ver estacionamentos no mapa | visualizar opções próximas à minha localização | encontrar vagas sem precisar procurar na rua | Mapa exibe marcadores, ao clicar mostra nome, preço e vagas disponíveis | 🔴 Alta |
| US-04 | filtrar estacionamentos | ordenar por preço, distância ou disponibilidade | encontrar a opção que melhor atende minha necessidade | Filtros aplicados em tempo real na listagem | 🟡 Média |
| US-05 | ver detalhes do estacionamento | visualizar endereço, preço por hora, horário e fotos | decidir se quero reservar antes de ir | Tela de detalhes com todas as informações e botão de reservar | 🔴 Alta |
| US-06 | reservar uma vaga | selecionar data, horário e duração da minha permanência | garantir meu espaço com antecedência | Reserva confirmada com QR Code gerado e e-mail enviado | 🔴 Alta |
| US-07 | pagar minha reserva online | utilizar cartão de crédito, débito ou Pix | não precisar andar com dinheiro físico | Pagamento processado, comprovante gerado e status atualizado | 🔴 Alta |
| US-08 | cancelar uma reserva | desistir da reserva caso mude de planos | não ser cobrado indevidamente | Reserva cancelada, reembolso iniciado conforme política | 🟡 Média |
| US-09 | fazer check-in | apresentar meu QR Code na entrada | confirmar minha chegada de forma ágil | Leitura do QR Code confirma reserva e registra horário de entrada | 🔴 Alta |
| US-10 | fazer check-out | registrar minha saída do estacionamento | encerrar minha permanência e ser cobrado corretamente | Valor final calculado, pagamento processado, vaga liberada | 🔴 Alta |
| US-11 | ver meu histórico | consultar todas as minhas reservas anteriores | acompanhar meus gastos e revisar comprovantes | Lista com filtros de data, status e valor; download do comprovante | 🟡 Média |
| US-12 | cadastrar meus veículos | salvar placa, modelo e marca dos meus carros | agilizar futuras reservas sem redigitar as informações | Veículos listados no perfil, selecionáveis na hora da reserva | 🟡 Média |
| US-13 | receber notificações | ser alertado sobre confirmação, lembrete e expiração | não perder minha reserva ou ser surpreendido | Push notification e e-mail enviados nos momentos certos | 🟡 Média |
| US-14 | avaliar o estacionamento | dar uma nota e comentário após minha visita | ajudar outros motoristas a escolherem melhor | Avaliação salva e exibida na página do estacionamento | 🟢 Baixa |

### 🏢 Operador de Estacionamento

| ID | Como operador... | Quero... | Para... | Critérios de Aceitação | Prioridade |
|----|-----------------|----------|---------|------------------------|------------|
| US-15 | cadastrar meu estacionamento | informar endereço, preço, horário e fotos | disponibilizá-lo na plataforma para reservas | Estacionamento visível no mapa após aprovação | 🔴 Alta |
| US-16 | configurar minhas vagas | definir quantidade, tipos e localização (mapa interno) | representar fielmente meu estacionamento | Mapa de vagas criado com tipos: comum, PCD, elétrico, moto | 🔴 Alta |
| US-17 | definir tarifas | configurar preço por hora, por dia e tarifas especiais | cobrar corretamente pelos diferentes períodos | Tarifas salvas e aplicadas automaticamente nas reservas | 🔴 Alta |
| US-18 | ver ocupação em tempo real | acompanhar quais vagas estão livres, ocupadas ou reservadas | gerenciar meu estacionamento com eficiência | Painel com mapa atualizado a cada 30 segundos | 🔴 Alta |
| US-19 | ver relatório financeiro | consultar receita diária, semanal e mensal | acompanhar o faturamento do meu negócio | Dashboard com gráficos e opção de exportar em CSV | 🟡 Média |
| US-20 | gerenciar reservas | ver, confirmar ou cancelar reservas do dia | ter controle total sobre a operação | Lista de reservas com filtros e ação de cancelamento | 🟡 Média |

### 🛡️ Administrador da Plataforma

| ID | Como administrador... | Quero... | Para... | Critérios de Aceitação | Prioridade |
|----|----------------------|----------|---------|------------------------|------------|
| US-21 | acessar o dashboard | ver métricas gerais da plataforma | tomar decisões estratégicas baseadas em dados | Gráficos de usuários, reservas, receita e estacionamentos ativos | 🟡 Média |
| US-22 | gerenciar usuários | listar, editar, bloquear e excluir contas | manter a plataforma segura e organizada | CRUD completo com filtros de busca e exportação | 🟡 Média |
| US-23 | aprovar estacionamentos | revisar e aprovar novos cadastros de operadores | garantir qualidade antes de publicar na plataforma | Fluxo de aprovação com notificação ao operador | 🟡 Média |
| US-24 | acessar logs de transações | auditar pagamentos e reservas | investigar problemas e garantir conformidade | Lista de transações com filtros de data, valor e status | 🟢 Baixa |

