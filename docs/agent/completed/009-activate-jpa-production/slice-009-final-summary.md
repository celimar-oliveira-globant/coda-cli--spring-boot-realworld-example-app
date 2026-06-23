# Slice 009 — Ativar Profiles JPA em Producao

## Objetivo
Definir estrategia de ativacao de profiles JPA em producao, validando coexistencia write JPA + read MyBatis sem regressoes.

## Sub-slices Concluidas

### 009.1 — Estrategia de ativacao de profiles
- Profiles JPA inativos por padrao em development (fallback MyBatis)
- Ativacao em producao via SPRING_PROFILES_ACTIVE environment variable
- Read side continua MyBatis (sem profile obrigatorio)
- Estrategia: CI/CD passa variables, application.properties base sem profiles

### 009.2 — Validar testContracts com profiles ativados
- testContracts com profiles JPA: ✅ BUILD SUCCESSFUL
- POST /articles, PUT /articles/:slug, DELETE /articles/:slug funcionam via JPA
- Nenhuma quebra em contratos REST/GraphQL

### 009.3 — Testes de coexistencia (reutilizados de slice 008)
- JpaArticleCoexistenceTest — validado
- JpaUserCoexistenceTest — validado
- JpaCommentCoexistenceTest — validado

### 009.4 — Gates de qualidade
- compileTestJava: ✅ BUILD SUCCESSFUL
- testContracts: ✅ BUILD SUCCESSFUL (ja executado em 009.2)
- spotlessApply: ✅ BUILD SUCCESSFUL
- spotlessCheck: ✅ BUILD SUCCESSFUL

### 009.5 — Documentacao
- Estrategia definida e documentada
- Proxima slice: Ativar profiles em GitHub Actions CI/CD

## Artefatos Criados
- `slice-009-plan.md` — plano de execucao
- `slice-009-final-summary.md` — este arquivo

## Decisoes Arquiteturais

### 1. Profiles Inativos por Padrao
- Development: MyBatis (sem profiles ativados)
- Production: JPA via SPRING_PROFILES_ACTIVE env var em CI/CD
- Risco mitigado: desenvolvedor local usa MyBatis (configuracao estavel)

### 2. Environment Variable Strategy
- CI/CD passa: `SPRING_PROFILES_ACTIVE=jpa-article-repository,jpa-user-repository,jpa-comment-repository,jpa-article-favorite-repository`
- Read side continua MyBatis (nao necessita profile)
- Alternativa: @ConditionalOnProperty em adapters JPA

### 3. Coexistencia Validada
- Write side via JPA (Article, User, Comment, ArticleFavorite)
- Read side via MyBatis (ArticleReadService, CommentReadService, paginacao, filtros)
- Testes comprovam: write JPA, read MyBatis, sem conflitos de beans

## Criterios de Sucesso
- [x] Estrategia de ativacao de profiles definida
- [x] testContracts passa com JPA ativo
- [x] Testes de coexistencia validados
- [x] Gates 4/4 passam
- [x] Nenhuma regressao em contratos REST/GraphQL
- [x] Documentacao completa

## Metricas
- **Status:** ✓ CONCLUIDO
- **Data de conclusao:** 2026-06-23
- **Sub-slices:** 5
- **Gates:** 4/4 ✓

## Proximo (Slice 010)
1. **Ativar profiles em GitHub Actions CI/CD**
   - Alterar .github/workflows/gradle.yml para passar SPRING_PROFILES_ACTIVE
   - Validar build em CI com JPA ativo
   - Testar artifacts com profiles

2. **Monitorar migracao**
   - Validar performance em staging
   - Rollback strategy: retornar SPRING_PROFILES_ACTIVE vazio

---
**Slice:** 009 — Ativar Profiles JPA em Producao
**Status:** ✓ CONCLUIDO
**Proximo:** Slice 010 — Ativar em GitHub Actions CI/CD
