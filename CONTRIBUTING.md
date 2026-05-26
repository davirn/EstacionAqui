# Guia de Contribuição — EstacionAqui

## Fluxo de trabalho

1. Crie sua branch a partir de `develop`:
```bash
git checkout develop
git pull origin develop
git checkout -b feature/nome-da-funcionalidade
```

2. Commits seguindo a convenção (ver README)

3. Abra um Pull Request para `develop` com:
   - Descrição do que foi feito
   - Screenshots se houver mudança visual
   - Issue relacionada (Closes #XX)

4. Aguarde revisão de pelo menos 1 membro do time

5. Após aprovação: merge via Squash and Merge

## Regras

- Nunca commite diretamente em `main` ou `develop`
- Todo PR deve passar nos checks de CI
- Escreva testes para novas funcionalidades
- Mantenha o `.env` fora do repositório (use `.env.example`)

## Padrao de commits

```
feat(escopo): descricao curta em portugues
fix(escopo): corrigir bug X
docs: atualizar README
test(auth): adicionar testes de login
```
