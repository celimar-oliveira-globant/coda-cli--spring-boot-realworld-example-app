# Slice 007 — Persistência: Planejamento e Implementação

## Objetivo da Slice
Definir e implementar estratégia de migração de persistência (MyBatis → JPA), mantendo segurança, DDD + CQRS e coexistência REST + GraphQL.

## Sub-slices Concluídas

### 007.1 — Inventário de acoplamentos MyBatis
- Mapeou todas as queries MyBatis (ArticleMapper, UserMapper, CommentMapper, ArticleFavoriteMapper)
- Identificou complexidades de paginação por cursor e filtros dinâmicos
- Documentou padrões de read service (ArticleReadService, CommentReadService)

### 007.2 — Planejamento de arquitetura JPA
- Definiu coexistência JPA + MyBatis via @Profile
- Padrão de factory: `Entity.fromPersistence(...)` para reconstrução sem geração de ID/slug
- Estrutura de adapters: `JpaXxxRepositoryAdapter` implements `XxxRepository`

### 007.3 — Entidades JPA e repositórios
- `JpaArticleEntity`, `JpaArticleEntityRepository`
- `JpaUserEntity`, `JpaUserEntityRepository`
- `JpaCommentEntity`, `JpaCommentEntityRepository`
- `JpaArticleFavoriteEntity`, `JpaArticleFavoriteEntityRepository`
- `JpaFollowRelationEntity`, `JpaFollowRelationEntityRepository`
- `JpaTagEntity`, `JpaTagEntityRepository`

### 007.4 — Adapters JPA para write side (Comment)
- `JpaCommentRepositoryAdapter` com profile `jpa-comment-repository`
- Validação de contrato e gates verdes

### 007.5 — Decisão de estratégia persistência
- **Opção 1 aprovada:** JPA para write side + MyBatis para read side
- Configuração JPA baseline em `application.properties`
- Adapters JPA sem ativação padrão (profiles inativos por padrão)
- MyBatis como fallback padrão (sem @Profile)

### 007.6 — Validação read side + slice summary
- Confirmou que read side MyBatis continua funcional
- Todos os gates passaram (compileTestJava, testContracts, spotlessApply, spotlessCheck)
- Documentação concluída

## Artefatos Criados

### Adapters JPA (Write Side)
- `JpaArticleRepositoryAdapter` → `@Profile("jpa-article-repository")`
- `JpaUserRepositoryAdapter` → `@Profile("jpa-user-repository")`
- `JpaCommentRepositoryAdapter` → `@Profile("jpa-comment-repository")`
- `JpaArticleFavoriteRepositoryAdapter` → `@Profile("jpa-article-favorite-repository")`

### Entidades JPA
- `JpaArticleEntity`, `JpaUserEntity`, `JpaCommentEntity`
- `JpaArticleFavoriteEntity`, `JpaFollowRelationEntity`, `JpaTagEntity`
- Converters: `DateTimeAttributeConverter` (JodaTime → LocalDateTime)

### Configuração
- `application.properties` com JPA baseline (SQLiteDialect, HikariCP)
- `application-test.properties` com SQLite in-memory

### Documentação
- `needs-decision-draft-persistence.md` — Análise de opções
- `007.5-implementation-summary.md` — Detalhes de implementação
- `slice-007-final-summary.md` — Este arquivo

## Decisões Arquiteturais

### 1. Coexistência JPA + MyBatis via @Profile
- Adapters JPA com `@Profile("jpa-*-repository")` (inativos por padrão)
- Adapters MyBatis sem @Profile (ativação padrão)
- Ativação seletiva: `-Dspring.profiles.active=jpa-article-repository,jpa-user-repository,...`

### 2. Write Side: JPA; Read Side: MyBatis
- Write side (agregados): JPA via adapters
- Read side (consultas): MyBatis SQL dinâmico
- Preserva performance de queries complexas (paginação cursor, filtros)

### 3. Padrão de Reconstrução de Agregados
```java
Article.fromPersistence(id, userId, slug, title, description, body, tags, createdAt, updatedAt)
```
- Sem geração de ID/slug (já existem)
- Mantém invariantes de agregado

### 4. Cache com Caffeine
- Configurado para read services MyBatis
- Inaplicado para write adapters JPA (cada adapter controla seu cache)

## Próximos Passos (Slice 008+)

1. **Slice 008 — Implementação Write Side JPA**
   - Converter MyBatisArticleRepository para usar JpaArticleRepositoryAdapter
   - Testes de transação e validação
   - Migração gradual de aggregates

2. **Slice 009 — Migração Read Side para JPA** (futuro)
   - Substituir SQL dinâmico por `@Query` nativo
   - Validar paginação e filtros

3. **Slice 010 — Remover MyBatis** (longo prazo)
   - Remover adapters MyBatis após migração completa
   - Simplificar profiles

## Critérios de Sucesso
- [x] Estratégia de persistência decidida (Opção 1)
- [x] Adapters JPA implementados para write side
- [x] Configuração JPA baseline em application.properties
- [x] MyBatis como fallback padrão funcionando
- [x] DDD + CQRS preservado
- [x] REST + GraphQL não quebrados
- [x] Todos os gates passando
- [x] Documentação completa

## Métricas e Status
- **Status:** ✓ CONCLUÍDO
- **Data de início:** 2026-06-18
- **Data de conclusão:** 2026-06-23
- **Duração:** ~5 dias
- **Sub-slices:** 6
- **Adapters implementados:** 4 (Article, User, Comment, ArticleFavorite)
- **Entidades JPA:** 6
- **Gates:** 4/4 ✓ (compileTestJava, testContracts, spotlessApply, spotlessCheck)

## Observações Operacionais
- Profiles inativos por padrão evitam conflito de beans (NoUniqueBeanDefinitionException)
- JPA baseline (SQLiteDialect, ddl-auto=none) compatível com schema existente
- HikariCP configurado para SQLite (20 máx, 5 mínimo)
- Nenhuma quebra em contratos REST/GraphQL durante implementação

---
**Slice:** 007 — Persistência: Planejamento e Implementação  
**Status:** ✓ CONCLUÍDO  
**Próximo:** Slice 008 — Implementação Write Side JPA
