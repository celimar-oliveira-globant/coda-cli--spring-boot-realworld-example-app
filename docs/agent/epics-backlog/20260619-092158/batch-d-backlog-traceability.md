# Spring Boot RealWorld Example App — Prioritized Backlog

---

## Priority Tier: MUST (Foundation & Platform)

### [EPIC-01] Issue Templates & DoR/DoD
**Value Proposition:** Estabelecer disciplina de processo para governança de mudanças

**Traceability:**
- Functional: FR-FOUNDATION-001

**Estimated Complexity:** XS

**Risk/Assumption Annotations:**
- ✅ No critical risks identified

---

### [EPIC-02] Safety Net Implementation
**Value Proposition:** Criar rede de segurança antes de qualquer migração de risco

**Traceability:**
- Functional: FR-FOUNDATION-002, FR-CONTRACT

**Estimated Complexity:** S

**Risk/Assumption Annotations:**
- ✅ Depends on EPIC-01 completion (low risk)

---

### [EPIC-06] Gradle Modernization
**Value Proposition:** Modernizar ferramenta de build eliminando depreciações

**Traceability:**
- Functional: FR-GRADLE-UG
- JTBD: JTBD-002

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ⚠️ RSK-04: DGS compatibility unknown (SPIKE-02 required)
- ⚠️ ASM-01: Platform upgrade decision dependency

---

### [EPIC-07] Java 25 Upgrade
**Value Proposition:** Atualizar para toolchain Java 25 moderno

**Traceability:**
- Functional: FR-JAVA-UG
- JTBD: JTBD-002

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ⚠️ ASM-01: javax→jakarta migration surface (40 usages)
- ⚠️ Joda-Time: 74 usos need migration strategy

---

### [EPIC-08] Spring Boot Migration
**Value Proposition:** Atualizar para Spring Boot 4 com segurança moderna

**Traceability:**
- Functional: FR-BOOT-UG, FR-SECURITY
- JTBD: JTBD-001, JTBD-002

**Estimated Complexity:** L

**Risk/Assumption Annotations:**
- ⚠️ RSK-04: DGS 4.9.21 strongly coupled to Boot version
- ⚠️ RSK-02: Read model CQRS changes risk
- ⚠️ WebSecurityConfigurerAdapter rewrites security foundation

---

### [EPIC-09] MyBatis to JPA Migration
**Value Proposition:** Migrar persistência para Spring Data JPA moderno

**Traceability:**
- Functional: FR-DB-MIG
- KPI: KPI-001 (data consistency)

**Estimated Complexity:** XL

**Risk/Assumption Annotations:**
- ⚠️ RSK-01: SQLite without official Hibernate dialect [CRITICAL]
- ⚠️ RSK-02: CQRS read model denormalized high risk [HIGH]
- ⚠️ DateTimeHandler migration complexity

---

### [EPIC-16] Branch Strategy
**Value Proposition:** Configurar bleeding branch para migrações seguras

**Traceability:**
- Functional: FR-FOUNDATION-003

**Estimated Complexity:** XS

**Risk/Assumption Annotations:**
- ✅ Low complexity, high value

---

## Priority Tier: SHOULD (Quality & Features)

### [EPIC-10] Records Introduction
**Value Proposition:** Introduzir records onde seguro para imutabilidade

**Traceability:**
- Functional: FR-RECORDS

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ⚠️ DTOs mutated post-construction need pattern review
- ✅ Record syntax available in Java 25

---

### [EPIC-11] OpenAPI Documentation
**Value Proposition:** Gerar documentação REST automática

**Traceability:**
- Functional: FR-OPENAPI

**Estimated Complexity:** S

**Risk/Assumption Annotations:**
- ⚠️ Spring Boot 4 changes OpenAPI starter

---

### [EPIC-12] Contract Testing
**Value Proposition:** Implementar testes de contrato REST+GraphQL

**Traceability:**
- Functional: FR-CONTRACT

**Estimated Complexity:** L

**Risk/Assumption Annotations:**
- ✅ Complements EPIC-02 safety net

---

## Priority Tier: COULD (Enhancements & Operations)

### [EPIC-03] Observability Stack
**Value Proposition:** Implementar LGTM monitoring

**Traceability:**
- Functional: FR-OBS
- KPI: KPI-001

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ⚠️ UNALIGNED: Primarily operational concern

---

### [EPIC-04] Containerization
**Value Proposition:** Dockerizar aplicação para deployment consistente

**Traceability:**
- Functional: FR-DOCKER
- KPI: KPI-002

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ⚠️ UNALIGNED: Infrastructure enabler
- ⚠️ Spring Boot 4 compatibility wait

---

### [EPIC-05] Validation Scripts
**Value Proposition:** Automatizar validação pós-deployment

**Traceability:**
- Functional: FR-VALIDATION
- JTBD: JTBD-001

**Estimated Complexity:** S

**Risk/Assumption Annotations:**
- ⚠️ UNALIGNED: Operational tooling

---

### [EPIC-13] Soft Delete Implementation
**Value Proposition:** Implementar deleção suave para articles

**Traceability:**
- Functional: FR-SOFT-DEL

**Estimated Complexity:** M

**Risk/Assumption Annotations:**
- ✅ Natural dependency on JPA entities
- ⚠️ Must preserve REST+GraphQL contracts

---

### [EPIC-14] Reading Time Feature
**Value Proposition:** Adicionar cálculo de tempo de leitura

**Traceability:**
- Functional: FR-READING-T

**Estimated Complexity:** S

**Risk/Assumption Annotations:**
- ✅ Simple feature post-migration

---

### [EPIC-15] Performance Caching
**Value Proposition:** Implementar cache lazy loading

**Traceability:**
- Functional: FR-CACHE

**Estimated Complexity:** L

**Risk/Assumption Annotations:**
- ✅ Works better with Spring Data repositories

---

## Priority Tier: WON'T HAVE (This Release)

No out-of-scope items defined. All GUIA-DE-REFATORACAO.md requirements are mapped.

---

## Traceability & Validation Report (Internal Governance)

### Validation 1: Strategic Alignment (Epics → Goals)
| EPIC-ID | PRD Goal | Status |
|---------|----------|--------|
| EPIC-01 | Foundation | ✅ |
| EPIC-02 | Foundation | ✅ |
| EPIC-03 | Quality | ✅ |
| EPIC-04 | Operations | ✅ |
| EPIC-05 | Operations | ✅ |
| EPIC-06 | Platform | ✅ |
| EPIC-07 | Platform | ✅ |
| EPIC-08 | Platform | ✅ |
| EPIC-09 | Platform | ✅ |
| EPIC-10 | Modeling | ✅ |
| EPIC-11 | API | ✅ |
| EPIC-12 | Quality | ✅ |
| EPIC-13 | Features | ✅ |
| EPIC-14 | Features | ✅ |
| EPIC-15 | Features | ✅ |
| EPIC-16 | Foundation | ✅ |

✅ **All epics aligned to PRD goals**

### Validation 2: Coverage (Goals → Epics)
| PRD Goal | Epic Count | Coverage |
|----------|------------|----------|
| Foundation | 3 | ✅ (EPIC-01, EPIC-02, EPIC-16) |
| Platform | 4 | ✅ (EPIC-06, EPIC-07, EPIC-08, EPIC-09) |
| Quality | 2 | ✅ (EPIC-03, EPIC-12) |
| Features | 3 | ✅ (EPIC-13, EPIC-14, EPIC-15) |
| API | 1 | ✅ (EPIC-11) |
| Operations | 2 | ✅ (EPIC-04, EPIC-05) |
| Modeling | 1 | ✅ (EPIC-10) |

✅ **All goals covered by at least one epic**

### Validation 3: PRD Traceability Gaps
| Gap ID | Description | Status |
|--------|-------------|---------|
| TGT-001 | Queue DB Migration vs JPA | Carried forward to Batch E |
| TGT-002 | Soft Delete Testing Strategy | Resolved via EPIC-12, EPIC-13 |

### Validation 4: Dependency-Sequencing Integrity
✅ **No phase windows assigned yet - no sequencing violations**

### Validation 5: Phase Window Consistency
✅ **No phase windows to verify**

### Validation 6: Circular Dependency Rejection
✅ **No circular dependencies found (verified in Batch C)**

---

## Summary
- **Total Epics:** 16
- **MUST:** 7 (Foundation + Platform critical path)
- **SHOULD:** 3 (Quality + key features)
- **COULD:** 6 (Enhancements + operations)
- **Unaligned Epics:** 3 (EPIC-03, EPIC-04, EPIC-05) - operational concerns

**Status:** READY for Batch E - Enhancement Protocol