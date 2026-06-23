# Execution Plan — Slice 007 (Persistência)

## Estratégia recomendada
- Migração incremental.
- Ordem: **write side JPA primeiro**, read side mantém MyBatis temporariamente.
- Contratos REST + GraphQL validados em cada sub-slice.

## Sub-slices propostas

### 007.1 — Base JPA sem substituir fluxo atual ✅
- Configuração base JPA/Hibernate adicionada em coexistência com MyBatis.
- Pacotes dedicados para entidades e repositórios JPA criados (`infrastructure/jpa/entity` e `infrastructure/jpa/repository`).
- Critério de saída validado: aplicação compila e contratos executam com MyBatis + JPA sem regressão.

### 007.2 — UserRepository (write side) ✅
- Adapter JPA para `UserRepository` implementado (`JpaUserRepositoryAdapter`) com ativação por profile (`jpa-user-repository`).
- Comportamento de relações de follow preservado via entidade de chave composta (`JpaFollowRelationEntity`/`JpaFollowRelationId`).
- Compatibilidade de domínio preservada com `User.fromPersistence(...)`; gates de qualidade passaram sem regressão de contratos.

### 007.3 — ArticleRepository + ArticleFavoriteRepository (write side)
- Implementar adapters JPA para artigo e favorito.
- Validar create/update/delete/favorite/unfavorite em REST e GraphQL.

### 007.4 — CommentRepository (write side)
- Implementar adapter JPA para comentários.
- Validar create/delete de comentário em REST e GraphQL.

### 007.5 — Read side (decisão dependente)
- Executar opção aprovada no `needs-decision`:
  - manter MyBatis no read side por fase adicional, ou
  - migrar gradualmente para JPA/native query.
- Validar paginação cursor e filtros (tag/author/favoritedBy/feed).

## Gates de qualidade por sub-slice
- `./gradlew compileTestJava`
- `./gradlew testContracts`
- `./gradlew spotlessCheck`

## Dependências de decisão
1. Estratégia SQLite + Hibernate (dialeto/compatibilidade).
2. Política de coexistência MyBatis + JPA (tempo e fronteiras).
3. Estratégia final do read side (MyBatis prolongado vs native/JPA).
