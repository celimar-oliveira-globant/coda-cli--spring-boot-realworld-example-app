# Spring Boot RealWorld Example App — Dependencies Map

## Dependencies Map

| EPIC-ID | Epic (Blocked) | Dependency (Blocker) | Type | Impact | Mitigation |
|---------|---------------|---------------------|------|--------|------------|
| EPIC-01 | Issue Templates & DoR/DoD | None | — | — | — |
| EPIC-02 | Safety Net Implementation | EPIC-01: Process must exist first | Epic-to-Epic | Cannot validate without process | Risk: LOW - EPIC-01 is simple |
| EPIC-03 | Observability Stack | EPIC-04: Need containers first | Epic-to-Epic | Cannot instrument non-containerized app | Risk: MEDIUM - delays observability |
| EPIC-04 | Containerization | EPIC-08: Spring Boot 4 compatibility issues | Technical | Docker setup incompatible with old Boot | Mitigation: Build with Java 25, fix later |
| EPIC-05 | Validation Scripts | EPIC-04: Need container environment | Technical | Scripts validate Docker deployment | Risk: LOW - EPIC-04 parallelizable |
| EPIC-06 | Gradle Modernization | SPIKE-02: DGS compatibility unknown | Technical | Gradle 9 may break DGS build | Mitigation: Test in isolated branch |
| EPIC-07 | Java 25 Upgrade | EPIC-06: Gradle toolchain requires newer Gradle | Technical | Toolchain fails with old Gradle | Mitigation: EPIC-06 must complete first |
| EPIC-08 | Spring Boot Migration | EPIC-07: javax→jakarta migration prerequisite | Technical | Boot 4 requires Jakarta namespace | Risk: CRITICAL - blocks everything |
| EPIC-09 | MyBatis to JPA Migration | EPIC-08: Spring Boot 4 changes persistence APIs | Technical | JPA configuration incompatible | Mitigation: SPIKE-01 to test SQLite+Hibernate |
| EPIC-10 | Records Introduction | EPIC-07: Records require Java 17+, prefer 25 | Technical | Records syntax invalid in Java 11 | Risk: LOW - Java 25 already planned |
| EPIC-11 | OpenAPI Documentation | EPIC-08: Spring Boot 4 changes OpenAPI support | Technical | Different OpenAPI starter | Mitigation: Use springdoc-openapi-starter-webflux-ui |
| EPIC-12 | Contract Testing | EPIC-02: Need safety net before testing | Epic-to-Epic | Cannot validate broken contracts | Risk: LOW safety check |
| EPIC-13 | Soft Delete Implementation | EPIC-09: JPA entities required for soft delete | Technical | Cannot implement without JPA | Risk: LOW - natural dependency |
| EPIC-14 | Reading Time Feature | EPIC-09: Need entities to calculate reading time | Technical | Reading time calculation requires article data | Risk: LOW - natural dependency |
| EPIC-15 | Performance Caching | EPIC-09: Caching layer depends on repository interface | Technical | Cannot cache MyBatis mappers directly | Risk: LOW - cache works with Spring Data |
| EPIC-16 | Branch Strategy | None | — | — | — |
| SPIKE-01 | Database Migration Strategy | External: SQLite Hibernate dialect availability | External | May not find compatible dialect | Mitigation: Plan to migrate DB or use community dialect |
| SPIKE-02 | Dependency Compatibility | External: DGS maintainers timeline for Boot 4 | External | May need to replace GraphQL framework | Mitigation: Evaluate Spring for GraphQL as fallback |

## Critical Path Analysis

### Platform Migration Chain
```
SPIKE-02 → EPIC-06 → EPIC-07 → EPIC-08
                ↓
            EPIC-04 → EPIC-03 → EPIC-05
```

### Data Layer Chain
```
SPIKE-01 → EPIC-09 → EPIC-13 → EPIC-14 → EPIC-15
                ↓
            EPIC-10 → EPIC-11 → EPIC-12
```

### Foundation Chain
```
EPIC-01 → EPIC-02 → EPIC-12
      ↘ EPIC-16 (parallel)
```

## Dependency Summary

### By Type
- **Technical Dependencies:** 13 (platform upgrades, persistence layer)
- **Epic-to-Epic Dependencies:** 3 (process flow)
- **External Dependencies:** 2 (SQLite dialect, DGS compatibility)

### By Risk Level
- **CRITICAL:** 1 (EPIC-08 → Platform blocker)
- **HIGH:** 2 (SPIKE-01 affect persistence, EPIC-09 data migration)
- **MEDIUM:** 2 (EPIC-03 observability, EPIC-04 container compatibility)
- **LOW:** 11 (documented dependencies with clear mitigation)

### Circular Dependency Check
**✅ NO CIRCULAR DEPENDENCIES DETECTED**

All dependencies form a directed acyclic graph (DAG).
No circular imports found in Epic-to-Epic relationships.

## Bottleneck Epics
1. **EPIC-08 (Spring Boot Migration)** - Blocks 8 other epics
2. **SPIKE-02 (Dependency Compatibility)** - Must resolve before Gradle migration
3. **SPIKE-01 (Database Migration Strategy)** - Critical for persistence foundation

## Parallel Execution Opportunities
- **Foundation Track:** EPIC-01, EPIC-16 can run immediately
- **Operations Track:** EPIC-04, EPIC-05 can parallel after EPIC-08
- **Documentation Track:** EPIC-11 can parallel EPIC-09