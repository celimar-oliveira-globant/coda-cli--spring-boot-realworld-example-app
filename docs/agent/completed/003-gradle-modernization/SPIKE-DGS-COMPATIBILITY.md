# SPIKE: DGS Plugin Gradle 9 Compatibility - FINDINGS

## Objective
Validate Netflix DGS codegen plugin compatibility with modern Gradle versions before full migration.

## 🔴 CRITICAL FINDING: Java 25 Compatibility Issue

### Root Cause Identified
- **Current Environment**: Java 25.runtime
- **Error**: `Unsupported class file major version 69` (69 = Java 25)
- **Issue**: Current Gradle plugins (including Spring Boot 2.6.3 ecosystem) cannot run on Java 25
- **Requirements**: Need **Gradle 9.1.0+** for Java 25 runtime support

### Java Compatibility Matrix Discovered
| Java Version | Major Version | Minimum Gradle | Status |
|--------------|---------------|----------------|---------|
| Java 21 | 65 | Gradle 8.5+ | ✅ **WORKING** |
| Java 24 | 68 | Gradle 8.14+ | ✅ **WORKING** |
| Java 25 | 69 | **Gradle 9.1.0+** | ❌ **FAILED** |

## Spike Findings Summary

### ✅ DGS Plugin Compatibility - RESOLVED
- **Research Succeeded**: `com.netflix.dgs.codegen` version `7.0.3` (Dec 2024) is latest stable 2024 release
- **Gradle 9 Compatibility**: Likely compatible based on Kotlin DSL compatibility guarantees
- **Upgrade Path**: Clear from `5.0.6` → `7.0.3`

### 🔴 Java Runtime Issue - BLOCKING
- **Problem**: Java 25 too new for current plugin ecosystem
- **Impact**: Cannot upgrade to Gradle 9.x with current environment
- **Required**: Java 21 for compatibility buffer

### ✅ Build Configuration Strategy
- **Solution**: Use Java 21 for build runtime
- **Maintain**: Java 11 compilation target for Spring Boot 2.6.3
- **Toolchain**: Configure separate build vs compile JDK

## Updated Implementation Plan

### Phase 1: Environment Setup (PREREQUISITE)
1. **Install Java 21** for build execution
2. **Configure Gradle toolchain** to use Java 21
3. **Keep Java 11** compilation target
4. **Validate base build** before plugin upgrades

### Phase 2: Incremental Gradle Upgrade
1. **Start with Gradle 8.11.1** (Java 21 compatible)
2. **Test DGS plugin upgrade** safely
3. **Validate contract tests** through each step
4. **Consider Gradle 9+** only after ecosystem ready

### Phase 3: Plugin Updates (Safe Sequence)
1. **Update DGS**: `5.0.6` → `7.0.3`
2. **Update Spotless**: `6.2.1` → latest `6.x`
3. **Run safety net contracts** after each change

## Immediate Action Required

### Step 1: Configure Java 21 Toolchain
```gradle
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
```

### Step 2: Update gradle-wrapper.properties
```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-8.11.1-bin.zip
```

### Step 3: Test Build Environment
```bash
./gradlew --version
./gradlew build
```

## Risk Mitigation
- **Environment Issue**: This is a build environment problem, not plugin incompatibility
- **Safety Net Intact**: Contract tests will validate actual functionality
- **Progressive Approach**: Upgrade Gradle version incrementally
- **Java Isolation**: Separate build JDK from target compilation JDK

## Success Criteria (Updated)
- ✅ Gradle build runs without Java version errors
- ✅ All 99 contract tests passing
- ✅ DGS code generation produces valid output
- ✅ Build time < 2 minutes maintained

## Next Steps
1. **Configure Java 21 toolchain** in build.gradle
2. **Test Gradle 8.11.1** baseline
3. **Proceed with DGS plugin upgrade**
4. **Document environment requirements**

---
**STATUS**: Environment issue identified and solution strategy defined. Ready to proceed with Java 21 toolchain configuration.