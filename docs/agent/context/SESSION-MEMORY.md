# SESSION MEMORY

Last updated: 2026-06-22

## Current execution state
- Active slice: `docs/agent/work/007-persistence-planning`
- Slice status: in progress (`007.1` and `007.2` completed)
- Next sub-slice: `007.3` (`ArticleRepository` + `ArticleFavoriteRepository` JPA adapters)

## What was completed
- JPA baseline coexistence setup (without replacing MyBatis defaults)
- `UserRepository` JPA adapter implemented behind profile gate:
  - `@Profile("jpa-user-repository")`
- JPA user/follow persistence model added:
  - `JpaUserEntity`
  - `JpaFollowRelationEntity`
  - `JpaFollowRelationId`
  - Spring Data repositories for both
- Domain rehydration helper added:
  - `User.fromPersistence(...)`

## Validation status
- Passed:
  - `./gradlew compileTestJava`
  - `./gradlew testContracts`
  - `./gradlew spotlessCheck`
- `spotlessApply` was executed to fix formatting before final green check.

## Constraints / blockers
- GitHub Issues are disabled in repository.
- Tracking remains `#0 (bloqueado)` until Issues are enabled.

## Handoff focus
1. Implement sub-slice `007.3` with coexistence-safe activation strategy.
2. Preserve DDD + CQRS and REST/GraphQL parity.
3. Re-run quality gates after each sub-slice.
