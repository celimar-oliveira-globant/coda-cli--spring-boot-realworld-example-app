# Spring Boot RealWorld Example App — Features List

## Themes & Features

**Theme 1: Foundation & Process Discipline** *Estabelecer bases para migração controlada*
* **Issue Templates & Process Docs** — Criar templates de issue e documentação DoR/DoD
  - Priority: MUST | Traceability: FR-FOUNDATION-001
* **Safety Net Infrastructure** — Preparar testes de contrato e validação antes de migrações
  - Priority: MUST | Traceability: FR-FOUNDATION-002
* **Branch Strategy** — Configurar bleeding branch para migrações
  - Priority: SHOULD | Traceability: FR-FOUNDATION-003

**Theme 2: Platform Modernization** *Atualizar stack tecnológico fundamental*
* **Gradle Modernization** — Migrar para Gradle 9.3.1+ sem warnings de depreciação
  - Priority: MUST | Traceability: FR-GRADLE-UG
* **Java Toolchain Upgrade** — Migrar para Java 25 com javax→jakarta
  - Priority: MUST | Traceability: FR-JAVA-UG
* **Spring Boot Migration** — Atualizar para Spring Boot 4.0.3 com SecurityFilterChain
  - Priority: MUST | Traceability: FR-BOOT-UG
* [Assumption]: Platform upgrades follow recommended sequence (Gradle → Java → Boot)

**Theme 3: Persistence & Data Layer** *Migrar e modernizar camada de dados*
* **MyBatis to JPA Migration** — Substituir mappers por entidades JPA + Spring Data
  - Priority: MUST | Traceability: FR-DB-MIG
* **Data Model Evolution** — Introduzir records onde seguro para DTOs/imutáveis
  - Priority: SHOULD | Traceability: FR-RECORDS
* [Assumption]: JPA migration preserves CQRS read model behavior via native queries

**Theme 4: Security & Authentication** *Modernizar camada de segurança*
* **Security Configuration Rewrite** — Migrar de WebSecurityConfigurerAdapter para SecurityFilterChain
  - Priority: MUST | Traceability: FR-SECURITY
* [Assumption]: JWT implementation (jjwt 0.11.2) compatible with Spring Boot 4

**Theme 5: API & Documentation** *Contrato e documentação das interfaces*
* **OpenAPI Documentation** — Gerar documentação REST automática
  - Priority: SHOULD | Traceability: FR-OPENAPI
* **Contract Testing** — Implementar testes de contrato REST e GraphQL
  - Priority: MUST | Traceability: FR-CONTRACT
* [Assumption]: GraphQL schema remains unchanged during migrations

**Theme 6: Enhanced Features** *Funcionalidades pós-migração*
* **Soft Delete Implementation** — Adicionar flag is_deleted em articles
  - Priority: COULD | Traceability: FR-SOFT-DEL
* **Reading Time Feature** — Calcular tempo de leitura para articles
  - Priority: COULD | Traceability: FR-READING-T
* **Performance Optimization** — Implementar cache lazy loading
  - Priority: COULD | Traceability: FR-CACHE
* [Assumption]: These features implemented after persistence migration

**Theme 7: Quality & Operations** *Elevar padrão de qualidade e operação*
* **Mutation Testing** — Alcançar 95% de cobertura com Pitest
  - Priority: SHOULD | Traceability: FR-QUALITY-01
* **E2E Testing** — Implementar testes end-to-end com Playwright
  - Priority: SHOULD | Traceability: FR-QUALITY-02
* **Observability Stack** — Implementar stack LGTM
  - Priority: COULD | Traceability: FR-OBS
* **Containerization** — Dockerizar aplicação com Compose
  - Priority: COULD | Traceability: FR-DOCKER
* **Validation Scripts** — Script Python para validação Docker + logs
  - Priority: COULD | Traceability: FR-VALIDATION

## Summary
- **Total Themes:** 7
- **Total Features:** 15
- **Assumptions:** 4
- **Cross-cutting Themes:** 3 (Foundation, Quality & Operations, Security)

### Priority Distribution
- MUST: 7 features (Foundation + Platform + Persistence core + Security + Contract)
- SHOULD: 4 features (Foundation branch + Data model + Docs + Quality)
- COULD: 4 features (Enhanced features + Ops/observability)

### Risk Notes
- Theme 3 (Persistence) carries RSK-01 and RSK-02 from PRD
- Theme 2 (Platform) has dependency chain (Gradle → Java → Boot)
- All themes must preserve NFR-PARIDADE (contract compatibility)