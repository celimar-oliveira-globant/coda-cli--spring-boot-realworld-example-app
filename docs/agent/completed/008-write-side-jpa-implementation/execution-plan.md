# Slice 008 — Execução Write Side JPA

## Objetivo
Migrar write side (ArticleRepository, UserRepository, CommentRepository) para usar adapters JPA em vez de MyBatis, validando que todas as transações funcionam corretamente.

## Pré-requisitos
- Slice 007 concluída (adapters JPA, entidades JPA, configuração baseline)
- Profiles JPA definidos mas inativos por padrão
- Gates de qualidade em verde

## Sub-slices Planejadas

### 008.1 — Ativar profiles JPA e testar write operations
- Ativar profiles em teste: `-Dspring.profiles.active=jpa-*-repository`
- Verificar que ArticleRepository usa JpaArticleRepositoryAdapter
- Testar save(), findById(), findBySlug(), remove() para Article
- Testar save(), findById(), saveRelation() para User
- Testar transações e cache

### 008.2 — Validar contratos REST com JPA ativo
- Rodar testContracts com profiles JPA ativados
- Verificar que POST /articles (create) funciona via JPA
- Verificar que PUT /articles/:slug (update) funciona via JPA
- Verificar que DELETE /articles/:slug (delete) funciona via JPA
- Validar que paginação read-side continua funcional (MyBatis)

### 008.3 — Testar coexistência write JPA + read MyBatis
- Criar artigo via JPA, ler via MyBatis
- Criar user via JPA, ler via MyBatis
- Validar que read queries retornam dados JPA-persistidos corretamente
- Testar feed (requires read-side)

### 008.4 — Validar performance e cache
- Validar que cache funciona corretamente com JPA
- Testar invalidação de cache após write operations
- Benchmarking básico: latência antes vs. depois

### 008.5 — Gates e cleanup
- Rodar compileTestJava, testContracts, spotlessApply, spotlessCheck
- Documentar decisões e observações
- Mover slice para completed

## Critérios de Sucesso
- [ ] Profiles JPA ativados em testes sem conflitos de beans
- [ ] Article, User, Comment write operations funcionam via JPA
- [ ] testContracts passa com JPA ativo
- [ ] Read side MyBatis continua funcional
- [ ] Cache funciona corretamente
- [ ] Gates 4/4 passam
- [ ] Nenhuma regressão em contratos REST/GraphQL

## Bloqueadores Conhecidos
- Nenhum identificado (slice 007 validou arquitetura)

## Notas
- Profiles serão inativos por padrão (MyBatis padrão)
- Próxima slice (009) irá ativar profiles em produção para migração completa
- Slice 010 removerá adapters MyBatis após migração

