# Documentacao da API - EstacionAqui

Base URL: `http://localhost:8080/api/v1`
Auth: `Bearer <token>` no header `Authorization`
Swagger: `http://localhost:8080/swagger-ui.html`

## Auth
- POST `/auth/register` - Cadastrar usuario
- POST `/auth/login` - Login, retorna JWT
- POST `/auth/refresh` - Renovar token
- POST `/auth/forgot-password` - Recuperar senha

## Estacionamentos
- GET `/parking-lots?latitude=&longitude=&radiusKm=5` - Listar proximos
- GET `/parking-lots/{id}` - Detalhes
- GET `/parking-lots/{id}/spots` - Mapa de vagas
- POST `/parking-lots` - Cadastrar (OPERATOR/ADMIN)
- PUT `/parking-lots/{id}` - Atualizar

## Reservas
- POST `/reservations` - Criar reserva
- GET `/reservations` - Minhas reservas
- GET `/reservations/{id}` - Detalhes
- PATCH `/reservations/{id}/cancel` - Cancelar
- PATCH `/reservations/{id}/checkin` - Check-in
- PATCH `/reservations/{id}/checkout` - Check-out

## Erros
| Status | Significado |
|--------|-------------|
| 400 | Dados invalidos |
| 401 | Nao autenticado |
| 403 | Sem permissao |
| 404 | Nao encontrado |
| 409 | Conflito (vaga ocupada) |
| 500 | Erro interno |
