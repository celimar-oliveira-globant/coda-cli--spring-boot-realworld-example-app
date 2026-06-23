# CHARTER — Projeto Conduit Backend Refatoração

## Identidade
- **Nome do projeto:** Spring Boot Realworld ExampleApp (Conduit)
- **Tipo:** Backend REST + GraphQL para blog platform
- **Linguagem/Framework:** Java 11 + Spring Boot 2.6.3
- **Dono atual:** celimar-oliveira-globant

## Origem e motivação
- **Fonte:** Repositório público RealWorld example
- **Motivação:** Modernizar stack legada preservando contrato
- **Horizonte:** Refatoração completa (plataforma + persistência + features)

## Contrato escopo
- **IMUTÁVEL:** Arquitetura DDD + CQRS e coexistência REST + GraphQL
- **IMUTÁVEL:** API RealWorld (rotas, autorização, formato JSON)
- **MUTÁVEL:** Stack interna (Java/Spring/Gradle/persistência)
- **MUTÁVEL:** Implementação interna (MyBatis → JPA, Joda → java.time)

## NFRs (requisitos não funcionais)
- **Performance:** Manter performance equivalente
- **Segurança:** Preservar JWT/autorização durante migrações
- **Manutenibilidade:** Modernizar para Spring Boot 4 + Java 25
- **Compatibilidade:** Paridade REST + GraphQL durante todo processo
- **Testabilidade:** Rede de segurança de testes antes de cada migração

## Restrições
- **Proibido:** Alterar contrato REST ou GraphQL
- **Proibido:** Mudar arquitetura de camadas DDD+CQRS
- **Proibido:** Decisões estruturais sem permissão (needs-decision)
- **Obrigatório:** Seguir GUIA-DE-REFATORACAO.md literalmente
- **Obrigatório:** Testes de contrato para cada migração

## Riscos conhecidos
- **Crítico:** SQLite não tem dialeto Hibernate oficial
- **Alto:** Read model CQRS denormalizado (cursor pagination)
- **Médio:** 40 javax.* → jakarta.* + 74 Joda-Time + WebSecurityConfigurerAdapter
- **Baixo:** Bumps de dependências (DGS, jjwt, rest-assured)

## Sucesso
- Stack moderna (Java 25 + Spring Boot 4 + Gradle 9)
- Persistência JPA com paridade MyBatis
- Features (soft delete, reading time, cache)
- Observabilidade LGTM + Docker/Compose
- Testes de mutação ≥95% + E2E Playwright