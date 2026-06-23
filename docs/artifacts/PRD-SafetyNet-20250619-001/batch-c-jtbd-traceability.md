# Batch C: JTBD & Traceability
## PRD - Slice 002 Safety Net & Contracts

---

## Section 7: Jobs-to-be-Done & Traceability

### JTBD-001: Quero validar mudanças sem quebrar produção
**Persona**: DevOps Engineer
**Contexto**: Antes deAnyar PRs para main
**When**: Preparando_atualizações_de_plataforma

**Progress-measuring outcome**:
- Saída: Status claro/nítido de compatibilidade
- Ponto de parada: Zero regressões detectadas

**Functional Requirements Mapping**:
- FR-001: OpenAPI visibility
- FR-002: REST validation
- FR-003: GraphQL validation  
- FR-004: CI integration

**Non-functional Requirements Mapping**:
- NFR-001: < 2min feedback loop
- NFR-002: Zero regressions guarantee

---

## Traceability Matrix

| Requirement ID | Source | JTBD | Priority | Status |
|----------------|---------|------|----------|---------|
| FR-001 | project_brief.md §1 | JTBD-001 | MUST | Ready |
| FR-002 | project_brief.md §2 | JTBD-001 | MUST | Ready |
| FR-003 | project_brief.md §3 | JTBD-001 | MUST | Ready |
| FR-004 | project_brief.md §4 | JTBD-001 | MUST | Ready |
| FR-005 | project_brief.md §5 | JTBD-001 | SHOULD | Ready |

| NFR ID | Source | Target | Measurement | Status |
|---------|---------|--------|-------------|---------|
| NFR-001 | project_brief.md | < 2m PR time | CI timing | Ready |
| NFR-002 | project_brief.md | 0 regressions | Count | Ready |
| NFR-003 | project_brief.md | ≥ 80% coverage | Coverage % | Ready |
| NFR-004 | project_brief.md | 0 breaking changes | Lint check | Ready |
| NFR-005 | project_brief.md | < 30% duplicate | Analysis | Ready |

---

## Dependency Graph

```mermaid
graph TD
    A[FR-001: OpenAPI Setup] --> B[FR-002: REST Tests]
    A --> C[FR-003: GraphQL Tests]
    B --> D[FR-004: CI Integration]
    C --> D
    D --> E[FR-005: Documentation]
    
    F[NFR-001: Performance] -.-> D
    G[NFR-002: Reliability] -.-> D
    H[NFR-003: Coverage] -.-> B
    H -.-> C
```

---

## Risk Traceability

| Risk ID | Risk Category | Mitigation in FR | Status |
|---------|---------------|------------------|---------|
| RISK-001 | Implementation | FR-002, FR-003 | Mitigated |
| RISK-002 | Performance | NFR-001, FR-004 | Mitigated |
| RISK-003 | Integration | FR-004 | Mitigated |

---

## Traceability Gaps

| Gap ID | Description | Impact | Resolution Strategy |
|--------|-------------|--------|---------------------|
| GAP-001 | Specific OpenAPI version | Low | Use latest stable |
| GAP-002 | Exact coverage tool | Low | Leverage existing test suite |

---

**Batch Status: COMPLETE** ✓