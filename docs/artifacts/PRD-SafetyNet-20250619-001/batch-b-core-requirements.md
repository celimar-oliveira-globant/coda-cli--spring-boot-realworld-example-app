# Batch B: Core Requirements
## PRD - Slice 002 Safety Net & Contracts

---

## Section 4: Functional Requirements

### FR-001: OpenAPI/Swagger Configuration
**Fonte**: project_brief.md §1
**Descrição**: Configurar OpenAPI para documentação automatizada de contratos REST

**Acceptance Criteria**:
- AC-001.1: OpenAPI gera documentação para todos endpoints REST
- AC-001.2: Documentação acessível em /docs/api/openapi.yaml
- AC-001.3: Build executa com sucesso sem conflitos Swagger
- [PENDING INPUT] - Especificar versão OpenAPI

### FR-002: REST Contract Testing
**Fonte**: project_brief.md §2
**Descrição**: Implementar testes de contrato para endpoints REST principais

**Acceptance Criteria**:
- AC-002.1: Testes cobrem endpoints de CRUD principal (Articles, Users)
- AC-002.2: Validação de schema JSON para requisições/respostas
- AC-002.3: Testes integrados ao build principal
- AC-002.4: Cobertura ≥ 80% dos endpoints REST existentes

### FR-003: GraphQL Contract Testing
**Fonte**: project_brief.md §3
**Descrição**: Implementar testes de contrato para schema GraphQL existente

**Acceptance Criteria**:
- AC-003.1: Testes validam schema.graphqls existente
- AC-003.2: Cobertura de queries/mutations principais
- AC-003.3: Validação de tipos e estruturas GraphQL
- AC-003.4: Cobertura ≥ 80% das operações GraphQL

### FR-004: CI Pipeline Integration
**Fonte**: project_brief.md §4
**Descrição**: Integrar validação de contratos no pipeline CI

**Acceptance Criteria**:
- AC-004.1: GitHub Actions executa testes de contrato
- AC-004.2: Pipeline falha em quebra de contrato
- AC-004.3: Tempo execução < 2 minutos por PR
- AC-004.4: Relatório de validação gerado automaticamente

### FR-005: Contract Documentation
**Fonte**: project_brief.md §5
**Descrição**: Gerar documentação de contratos disponível acessível

**Acceptance Criteria**:
- AC-005.1: Documentação disponível em docs/api/
- AC-005.2: Formatos OpenAPI + GraphQL schema
- AC-005.3: Versão atualizada automaticamente
- AC-005.4: Acessível para desenvolvedores

---

## Section 5: Non-Functional Requirements

### NFR-001: Performance
**Fonte**: project_brief.md Metrics
**Descrição**: Validação deve executar rapidamente
**Target**: < 2 minutos por PR
**Measurement**: Tempo execução pipeline CI

### NFR-002: Reliability
**Fonte**: project_brief.md Success Metrics
**Descrição**: Zero regressões em pipeline
**Target**: 0 falhas em validação de contrato
**Measurement**: Count de regressões detectadas vs produção

### NFR-003: Coverage
**Fonte**: project_brief.md Success Metrics
**Descrição**: Cobertura completa de contratos
**Target**: ≥ 80% endpoints GraphQL + REST
**Measurement**: Percentual de cobertura de testes

### NFR-004: Compatibility
**Fonte**: project_brief.md Constraints
**Descrição**: Não alterar arquitetura existente
**Target**: Zero breaking changes
**Measurement**: [PENDING INPUT] - Ferramenta de análise

### NFR-005: Maintainability
**Fonte**: project_brief.md Constraints
**Descrição**: Testes fáceis de manter
**Target**: < 30% código duplicado em testes
**Measurement**: Análise estática de código

---

## Section 6: Technical Constraints

### TC-001: Technology Stack
**Fonte**: project_brief.md Background
- Spring Boot 2.6.3 (atual)
- Gradle 7.4 (atual)
- Java 11 (atual)
- GraphQL DGS 4.9.21
- MyBatis + SQLite

### TC-002: Architecture Constraints
- Preservar DDD + CQRS
- Manter coexistência REST + GraphQL
- Não alterar schema GraphQL existente
- Não modificar API RealWorld

### TC-003: Integration Constraints
- GitHub Actions como pipeline
- Não usar APIs externas
- Ambientes standalone sem dependências cloud

### TC-004: Environment Constraints
- Branch bleeding para isolamento ideal
- CI headless mode
- Non-interactive execution

---
**Batch Status: COMPLETE** ✓