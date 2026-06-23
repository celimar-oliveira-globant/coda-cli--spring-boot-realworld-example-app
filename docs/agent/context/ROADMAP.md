# ROADMAP — Conduit Backend Refatoração

## Fases sugeridas

### 1. Fundação
- Issues/templates + DoR/DoD
- Bleeding branch + GitAhead
- .git/info/exclude (item §13)

### 2. Rede de segurança
- OpenAPI/Swagger (contrato REST)
- Testes de contrato REST + GraphQL
- Ampliar integração
- **PRÉ-REQUISITO** para qualquer migração

### 3. Plataforma
- Gradle 9.3.1+ (sem warnings)
- Java 25 + javax.* → jakarta.*
- Spring Boot 4.0.3 + SecurityFilterChain
- Bumps de dependências (com permissão)

### 4. Persistência
- MyBatis → Spring Data/JPA/Hibernate
- Decisão: dialeto SQLite vs trocar banco
- Read model CQRS (native vs derived)
- AttributeConverter ou java.time

### 5. Modelagem/records
- Records seguros (ex: ArticleFavoriteCount)
- DTOs com cuidado (mutação pós-construção)
- Mantendo contrato JSON

### 6. Features
- Soft delete (is_deleted flag)
- Reading time (word count / 200 wpm)
- Cache lazy do reading time

### 7. Qualidade
- Teste de mutação (Pitest) ≥95%
- E2E Playwright (REST + GraphQL)
- Branches passa/quebra

### 8. Operação
- Docker/Compose + LGTM
- Script Python de validação
- Observabilidade (Micrometer/OTel)

## Dependências críticas
- Fase 2 BEFORE: não começar migrações sem rede de segurança
- Fase 4.1 BEFORE: implementar 4.6-4.8 apenas após JPA estabilizada
- Permissões obrigatórias: §14 (dialeto, cache, bumps, records se alterar contrato)

## Estado atual
- Fase: FUNDAÇÃO CONCLUÍDA
- Para próxima fase: ESCOLHER (rede de segurança vs plataforma)
- Concluído: Issues/templates + DoR/DoD (slice 001-finalizada)
- Recomendação: Rede de segurança (testes de contrato) antes de migrações