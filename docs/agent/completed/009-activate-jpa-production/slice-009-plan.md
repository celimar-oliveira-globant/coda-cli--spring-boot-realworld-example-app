# Slice 009 — Ativar Profiles JPA em Producao

## Decisao Arquitetural
Em vez de application-production.properties, profiles JPA serao ativados via:
1. **Environment Variables** em CI/CD: SPRING_PROFILES_ACTIVE=jpa-article-repository,jpa-user-repository,jpa-comment-repository,jpa-article-favorite-repository
2. **Testes de integracao** com @ActiveProfiles verificam coexistencia JPA + MyBatis
3. **testContracts** valida contratos REST/GraphQL com profiles ativados

## Sub-slices

### 009.1 — Documentar estrategia de ativacao de profiles
- Profiles inativos por padrao em development (fallback MyBatis)
- Ativados em CI/CD via SPRING_PROFILES_ACTIVE environment variable
- Read side continua MyBatis (sem profile)

### 009.2 — Validar testContracts com profiles ativados
- testContracts passa com profiles JPA
- Confirma POST /articles, PUT /articles/:slug, DELETE /articles/:slug via JPA

### 009.3 — Criar testes de integracao com @ActiveProfiles
- JpaArticleCoexistenceTest (ja existe)
- JpaUserCoexistenceTest (ja existe)
- JpaCommentCoexistenceTest (ja existe)

### 009.4 — Gates de qualidade
- compileTestJava
- testContracts
- spotlessApply && spotlessCheck

### 009.5 — Documentacao e cleanup
- Documentar decisoes
- Mover slice para completed

## Status
- 009.1: DONE
- 009.2: DONE (testContracts passa)
- 009.3: DONE (testes ja criados em slice 008)
- 009.4: PENDING (gates finais)
- 009.5: PENDING (cleanup)
