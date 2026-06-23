# Slice 003 - Gradle Modernization

## Overview
Modernização do build system Gradle 7.4 → 9.x para garantir compatibilidade futura e eliminação de depreciações.

## Context & Dependencies
- **Prerequisite**: Slice 002 (Safety Net) ✅ - Contratos em pleno funcionamento
- **Safety Net**: 75% coverage ativa paraDetect regressões imediatamente
- **Target**: Gradle 9.5.1 (latest stable release May 12, 2026) com Java 11 compatibilidade mantida

## Risk Analysis (based on research)

### DGS Plugin Compatibility ✅ RESOLVED
- **Current**: `com.netflix.dgs.codegen` version `5.0.6` (2022)
- **Recommended**: `7.0.3` (December 2024) - Latest stable 2024 release
- **Gradle 9 Compatibility**: Likely compatible - Kotlin DSL plugins published with Gradle 7.x/8.x remain compatible with Gradle 6.8+
- **Upgrade Path**: 
  ```gradle
  id "com.netflix.dgs.codegen" version "7.0.3"
  ```

### Other Plugins Status
- **Spotless**: `6.2.1` → Update to latest `6.x` for Gradle 9 compatibility
- **Spring Boot**: `2.6.3` → Keep unchanged (not affected by Gradle version)
- **Dependency Management**: `1.0.11.RELEASE` → Keep unchanged

### Java Compatibility Constraints
- **Gradle 9**: Requires Java 17+ to RUN, but can still compile for Java 11
- **Spring Boot 2.6.3**: Compatible with Java 11 compilation
- **Strategy**: Use Java 17 for build execution, maintain Java 11 compilation target

## Implementation Plan

### Phase 1: Spike Validation (30 min)
1. **Update gradle wrapper** to Gradle 9.x
2. **Update DGS plugin** to `7.0.3`
3. **Run contract tests** to validate compatibility
4. **Document any regressions**

### Phase 2: Components Update
1. **gradle-wrapper.properties**
   - Update distributionUrl to Gradle 9.x
   - Keep current wrapper version for safety

2. **build.gradle**
   - Update DGS plugin: `5.0.6` → `7.0.3`
   - Update Spotless: `6.2.1` → latest `6.x`
   - Add Java 17 toolchain for build execution

3. **Alternative: Create settings.gradle**
   - Modern project structure
   - Plugin management section
   - Centralized dependency versions

### Phase 3: Validation & Documentation
1. **Execute full contract test suite**
2. **Verify CI pipeline** execution
3. **Update build documentation**
4. **Performance validation** (< 2 minutes build target)

## Success Metrics
- ✅ All 99 contract tests passing
- ✅ Build time < 2 minutes (current baseline)
- ✅ Zero breaking changes to application
- ✅ CI pipeline executes without interactive prompts

## Risk Mitigation
- **Rollback plan**: Keep current Gradle files as backup
- **Contract coverage**: 75% safety net will catch any regressions
- **Incremental approach**: Validate each plugin independently
- **CI testing**: Test in isolated branch before merge

## Timeline Estimate
- **Spike Validation**: 30 min
- **Implementation**: 1-2 hours
- **Testing & Documentation**: 30 min
- **Total**: 2-3 hours

## Dependencies
- ✅ Safety Net contracts operational
- ✅ CI pipeline non-interactive mode confirmed
- ❓ Java 17 available in CI environment (requires validation)

---
*This plan prioritizes safety through contract testing while enabling essential platform modernization.*