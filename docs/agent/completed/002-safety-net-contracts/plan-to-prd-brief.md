# Project Brief - PRD para Slice 002 Safety Net & Contracts

## Contexto do Projeto
Spring Boot Realworld Example App - projeto open-source demonstrando arquitetura DDD + CQRS com API REST + GraphQL coexistente.

## Problema Identificado
Antes de iniciar migrações de plataforma (Gradle 9/Java 25/Spring Boot 4), precisamos estabelecer uma rede de segurança para validar paridade de contrato e evitar regressões não detectadas.

## Target Users
- DevOps Engineers - Responsáveis por pipelines e validações contínuas
- Backend Developers - Mantêm e evoluem as APIs REST + GraphQL
- System Architects - Garantem coesão e consistência arquitetural

## Features & Requerimentos Principais
1. **Contratos REST**: Configurar OpenAPI/Swagger para documentação e validação
2. **Testes de Contrato REST**: Cobrir endpoints principais da API RealWorld
3. **Testes de Contrato GraphQL**: Validar schema.graphqls existente
4. **Pipeline CI**: Validação contínua de ambos contratos
5. **Documentação**: Docs de contrato disponíveis em docs/api/

## Success Metrics
- Cobertura de contrato REST/GraphQL ≥ 80%
- Tempo de validação < 2 minutos por PR
- Zero regressões de contrato detectadas no pipeline
- Documentação dos contratos disponível em docs/api/

## Constraints & Considerações
- Não alterar arquitetura DDD + CQRS existente
- Não alterar API RealWorld existente
- Preservar coexistência REST + GraphQL
- Testes devem rodar em CI/CD sem ambiente manual
- Branch bleeding (EPIC-016) para isolamento ideal

## Dependencies
- Slice 001 Templates & DoR/DoD (✅ READY)
- Deve executar ANTES de migrações de plataforma (EPIC-006/007/008/009)
- Build e testes atuais funcionando

## Background
Baseado em GUIA-DE-REFATORACAO.md §2, §4, §5 - estabelecida necessidade crítica de rede de segurança antes de qualquer modernização da stack tecnológica.

---
*Sintetizado a partir de PLAN.md e GUIA-DE-REFATORACAO.md*