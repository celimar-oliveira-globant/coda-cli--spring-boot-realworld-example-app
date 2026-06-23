# Slice 015 — Integration Tests with Real Data (PLAN)

## Objetivo
Implementar testes de integração com dados reais para validar ReadServices.

## Sub-slices

### 015.1 — Setup Test Data (Flyway Fixtures)
- Create test-data.sql with realistic articles, users, comments, tags
- Add @Sql annotation to tests
- Validate data persistence

### 015.2 — Enhance ArticleReadServiceTest
- Test with real article data
- Test countArticle(tag, author, favoritedBy) with data
- Test filtering, sorting, pagination

### 015.3 — Enhance UserReadServiceTest
- Test user queries with relationships
- Test follow relationships
- Test user profile data

### 015.4 — Add CommentReadServiceTest
- Test comment queries
- Test nested comment data
- Validate timestamps

### 015.5 — Add TagReadServiceTest
- Test tag queries
- Test findByArticleId() with real tags
- Test tag aggregation

### 015.6 — Coverage Validation
- Run test suite
- Generate coverage report
- Target: 70%+ coverage

## Key Metrics

| Metrica | Target |
|---------|--------|
| Test classes | 6+ |
| Test methods | 40+ |
| Coverage | 70%+ |
| Execution time | < 30s |
| Failures | 0 |

## Next: Slice 016
Performance benchmarking (MyBatis vs JPA)

---
Status: PLANNING
Date: 2026-06-23
