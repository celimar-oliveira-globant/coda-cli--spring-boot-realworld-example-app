# Spring Boot RealWorld Example App — Story Map

## Personas Identificadas

### Persona 1: DevOps Engineer
- **Responsibility:** Infrastructure, CI/CD, deployment, monitoring
- **Goals:** Stable deployments, observability, automated validation
- **JTBD:** "When I deploy the upgraded application, I want to be confident it works identically"

### Persona 2: Backend Developer  
- **Responsibility:** Feature implementation, code quality, testing
- **Goals:** Clean code, modern stack, easy development
- **JTBD:** "When I write new features, I want to use modern Java patterns without breaking existing contracts"

### Persona 3: System Architect
- **Responsibility:** Technical decisions, architecture integrity,的风险管理
- **Goals:** Preserve architecture, mitigate risks, ensure scalability
- **JTBD:** "When we upgrade the stack, I want to preserve DDD+CQRS principles and API contracts"

---

## User Journey: DevOps Engineer

### Foundation & Process Discipline
[EPIC-01] **Issue Templates & DoR/DoD** _(Persona: DevOps Engineer)_: Estabelecer processo disciplinado para todas as mudanças
  - Traceability: FR-FOUNDATION-001
  - DoD: NFR-QUALIDADE-01 (95% mutation coverage)

[EPIC-02] **Safety Net Implementation** _(Persona: DevOps Engineer)_: Criar rede de segurança antes de qualquer migração
  - Traceability: FR-FOUNDATION-002, FR-CONTRACT
  - DoD: NFR-PARIDADE (contract preservation)

### Quality & Operations
[EPIC-03] **Observability Stack** _(Persona: DevOps Engineer)_: Implementar LGTM monitoring
  - Traceability: FR-OBS, KPI-001 (system health)
  - [⚠️ UNALIGNED] — Primarily operational concern

[EPIC-04] **Containerization** _(Persona: DevOps Engineer)_: Dockerizar aplicação para deployment consistente
  - Traceability: FR-DOCKER, KPI-002 (deployment time)
  - [⚠️ UNALIGNED] — Infrastructure enabler

[EPIC-05] **Validation Scripts** _(Persona: DevOps Engineer)_: Automatizar validação pós-deployment
  - Traceability: FR-VALIDATION, JTBD-001
  - [⚠️ UNALIGNED] — Operational tooling

---

## User Journey: Backend Developer

### Platform Modernization
[EPIC-06] **Gradle Modernization** _(Persona: Backend Developer)_: Migrar para Gradle 9 eliminando warnings
  - Traceability: FR-GRADLE-UG
  - DoD: NFR-OPERACAO (zero warnings)

[EPIC-07] **Java 25 Upgrade** _(Persona: Backend Developer)_: Atualizar para toolchain Java 25
  - Traceability: FR-JAVA-UG
  - DoD: NFR-COMPATIBILIDADE (javax→jakarta)

[EPIC-08] **Spring Boot Migration** _(Persona: Backend Developer)_: Atualizar para Spring Boot 4 com SecurityFilterChain
  - Traceability: FR-BOOT-UG, FR-SECURITY
  - DoD: NFR-PARIDADE (identical REST+GraphQL)

### Persistence & Data Layer
[EPIC-09] **MyBatis to JPA Migration** _(Persona: Backend Developer)_: Migrar persistência para Spring Data JPA
  - Traceability: FR-DB-MIG
  - DoD: NFR-PARIDADE, NFR-ARQUITETURA
  - [CRITICAL] — RSK-01 + RSK-02 carry over

[EPIC-10] **Records Introduction** _(Persona: Backend Developer)_: Introduzir records onde seguro
  - Traceability: FR-RECORDS
  - DoD: NFR-CONTRATO (JSON serialization unchanged)

### API & Documentation
[EPIC-11] **OpenAPI Documentation** _(Persona: Backend Developer)_: Gerar documentação REST automática
  - Traceability: FR-OPENAPI
  - DoD: NFR-DOCUMENTACAO

[EPIC-12] **Contract Testing** _(Persona: Backend Developer)_: Implementar testes de contrato REST+GraphQL
  - Traceability: FR-CONTRACT
  - DoD: NFR-PARIDADE

---

## User Journey: System Architect

### Enhanced Features
[EPIC-13] **Soft Delete Implementation** _(Persona: System Architect)_: Implementar deleção suave para articles
  - Traceability: FR-SOFT-DEL
  - DoD: NFR-ARQUITETURA (preserva CQRS)

[EPIC-14] **Reading Time Feature** _(Persona: System Architect)_: Adicionar cálculo de tempo de leitura
  - Traceability: FR-READING-T
  - DoD: NFR-PERFORMANCE (non-blocking)

[EPIC-15] **Performance Caching** _(Persona: System Architect)_: Implementar cache lazy loading
  - Traceability: FR-CACHE
  - DoD: NFR-PERFORMANCE

---

## Cross-Cutting Concerns

### Spikes
[SPIKE-01] **Database Migration Strategy**: Investigar melhor abordagem para SQLite + JPA
  - Traceability: Pre-requisite for EPIC-09
  - [Blocking] — Must resolve before persistence migration

[SPIKE-02] **Dependency Compatibility**: Verificar compatibilidade DGS 4.9.21 com Spring Boot 4
  - Traceability: Pre-requisite for EPIC-08
  - [High Risk] — RSK-04 resolution required

### Enablers
[EPIC-16] **Branch Strategy Implementation** _(Persona: DevOps Engineer, System Architect)_: Configurar bleeding branch
  - Traceability: FR-FOUNDATION-003
  - Enabler for all migration epics

---

## Persona Coverage Summary
| Persona | Epic Count | EPIC-IDs |
|---|---|---|
| DevOps Engineer | 7 | EPIC-01, EPIC-02, EPIC-03, EPIC-04, EPIC-05, EPIC-16, SPIKE-01 |
| Backend Developer | 6 | EPIC-06, EPIC-07, EPIC-08, EPIC-09, EPIC-10, EPIC-11, EPIC-12 |
| System Architect | 4 | EPIC-13, EPIC-14, EPIC-15, EPIC-16, SPIKE-02 |

## Summary
- **Total Epics:** 16
- **Total Spikes:** 2
- **Total Enablers:** 1 (EPIC-16 serves multiple personas)
- **UNALIGNED Epics:** 3 (EPIC-03, EPIC-04, EPIC-05) — primarily operational
- **Critical Path:** SPIKE-02 → EPIC-06 → EPIC-07 → EPIC-08 → EPIC-09
- **Gate Dependencies:** All epics must preserve NFR-PARIDADE (contract compatibility)