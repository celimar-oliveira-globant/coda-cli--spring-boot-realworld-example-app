# SOURCES — Fontes de contexto

## Documentos fonte
- `documentacao/GUIA-DE-REFATORACAO.md` - Guia completo (fonte de verdade)
- `build.gradle` - Configuração atual da stack
- `.github/workflows/gradle.yml` - CI atual
- `src/main/resources/schema.graphqls` - Contrato GraphQL

## Código fonte
- `src/main/java/io/spring/` - Código principal (93 arquivos .java)
  - `api/` - REST controllers + security
  - `application/` - CQRS query/command services
  - `core/` - Domain entities + repository interfaces
  - `infrastructure/` - MyBatis mappers + repository impls
  - `graphql/` - DGS datafetchers
- `src/test/java/` - Testes (23 arquivos)

## Configurações
- `gradle/wrapper/` - Gradle wrapper versão 7.4
- `src/main/resources/` - Recursos Spring (application.yml, etc)
- `V1__create_tables.sql` - Migração Flyway atual

## Estado das tecnologias (baseline)
- Java: 11 (sem toolchain)
- Spring Boot: 2.6.3
- Gradle: 7.4 (Groovy DSL)
- MyBatis: 2.2.2
- Banco: SQLite (jdbc:sqlite:dev.db)
- Joda-Time: 2.10.13 (74 usos)
- DGS: 4.9.21
- Security: WebSecurityConfigurerAdapter (depreciado)
- JWT: jjwt 0.11.2 (HS512)

## Não fontes (itens locais)
- `documentacao/` -Não versionar (§13)
- `docs/agent/` - Contexto do agente
- `.git/info/exclude` - Exclusões locais

## Atualizações esperadas
- Este arquivo crescerá com novas Skills/ADR conforme trabalho avança

## Skills aplicadas
- planning-epics (20250619-092158) - Estruturação de backlog em épicos

## ADRs (Architecture Decisions)
- N/A (sem decisões arquiteturais na slice 001)