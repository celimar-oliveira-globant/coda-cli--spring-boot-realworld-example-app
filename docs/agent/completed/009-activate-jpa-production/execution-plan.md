# Slice 009 — Ativar Profiles JPA em Producao

## Objetivo
Ativar profiles JPA como padrao em ambiente de producao, validando que write side usa JPA enquanto read side continua MyBatis. Validar coexistencia e contratos REST + GraphQL.

## Prerequisitos
- Slice 008 concluida (adapters JPA, entidades JPA, testes coexistencia)
- Profiles JPA inativos por padrao (fallback MyBatis)
- Gates de qualidade em verde

## Sub-slices Planejadas

### 009.1 — Analisar configuracao de profiles atual
- Validar application.properties e application-test.properties
- Documentar estado atual de profiles (inativos por padrao)
- Identificar onde ativar profiles (environment variables, app configs)

### 009.2 — Ativar profiles JPA em producao
- Alterar application-production.properties para ativar profiles JPA
- Validar que beans nao entram em conflito
- Testar migracao de dados (read side via MyBatis)

### 009.3 — Validar contratos com JPA ativo em producao
- Rodar testContracts com profiles JPA ativados
- Verificar POST /articles, PUT /articles/:slug, DELETE /articles/:slug
- Validar GraphQL mutations (article, user, comment)

### 009.4 — Testes de regressao
- Validar que read side (paginacao, filtros) continua via MyBatis
- Testar feed, article list, comment threads
- Validar caching com JPA write side

### 009.5 — Gates e cleanup
- Rodar compileTestJava, testContracts, spotlessApply, spotlessCheck
- Documentar decisoes
- Mover slice para completed

## Criterios de Sucesso
- [ ] Profiles JPA ativados em producao sem conflitos
- [ ] Write side Article, User, Comment usa JPA
- [ ] testContracts passa com JPA ativo
- [ ] Read side MyBatis continua funcional (paginacao, filtros)
- [ ] Nenhuma regressao em contratos REST/GraphQL
- [ ] Gates 4/4 passam
- [ ] Documentacao completa

## Bloqueadores Conhecidos
- Nenhum identificado (slice 008 validou arquitetura)

## Notas
- Profiles serao ativados em producao apenas (nao em development)
- Fallback MyBatis permanece para leitura (read side)
- Proxima slice (010) removera adapters MyBatis apos migracao completa
