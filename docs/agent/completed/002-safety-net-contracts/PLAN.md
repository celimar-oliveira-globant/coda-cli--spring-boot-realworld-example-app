# PLAN — 002-safety-net-contracts

## Status
State: READY

## Objetivo
Implementar rede de segurança com testes de contrato REST + GraphQL antes das migrações de plataforma.

## Escopo
- Incluído:
  - OpenAPI/Swagger para contrato REST
  - Testes de contrato REST + GraphQL
  - Ampliação de testes de integração existentes
  - Pipeline de validação contínua
- Fora de escopo:
  - Mudar API RealWorld existente
  - Implementar(features novas)
  - Alterar arquitetura DDD + CQRS
- files_owned:
  - build.gradle (dependências OpenAPI)
  - src/test/java/ (novos testes de contrato)
  - docs/api/ (documentação OpenAPI gerada)

## Origem e fase
- Fase (ROADMAP): 2 — Rede de segurança
- Documento/bloco de origem: GUIA-DE-REFATORACAO.md §2 (antecipar vulnerabilidades), §4. (Rede de segurança), §5 (Qualidade)
- context_sources:
  - documentacao: ["documentacao/GUIA-DE-REFATORACAO.md"]
  - skills: []
  - epics: ["EPIC-002", "EPIC-012"]
- affects_design_system_core: false

## Dados, segurança e compliance
- Dados envolvidos / sensibilidade: Nenhum (contratos API existentes)
- Permissões / minimização / mascaramento: N/A
- Auditoria / log (sem PII, sem secrets): Logs de validação de contrato
- Revisão humana: Apenas para validação dos testes

## API, entidades e integrações
- Endpoints/contratos: API REST RealWorld existente (artigos, usuários, etc.)
- Contrato GraphQL: schema.graphqls existente
- Integrações externas: Nenhuma

## Critérios de aceite
- [ ] OpenAPI/Swagger configurado e gera documentação REST
- [ ] Testes de contrato REST implementados para endpoints principais
- [ ] Testes de contrato GraphQL implementados para schema existente
- [ ] Pipeline CI validando ambos contratos
- [ ] Cobertura de contrato ≥ 80% dos endpoints GraphQL + REST
- [ ] Documentação dos contratos disponível em docs/api/

## Operational path & risk
- risk_category: B   # gatilho: toca execução mas não fronteira de confiança crítica
- operational_path: standard_B
- justification: Rede de segurança necessita de setup de infraestrutura de testes

## Model Profile
```yaml
risk_category: B
planner:   { tier: standard, effort: medium }
generator: { tier: standard, effort: medium }
evaluator: { tier: standard, effort: medium }
reviewer:  { tier: standard, effort: medium }
cross_family_evaluator: false
budget_max_usd: 15.00
rationale: |
  Categoria B com gatilho de implementação de infraestrutura de testes.
  Tier standard para todos os papéis devido à complexidade de setup de contratos.
  Esforço médio pois envolve configuração de múltiplos componentes.
```

## Deterministic gates (a rodar antes de READY)
- build: successful
- lint: spotlessCheck
- tests: test + integration
- contract_openapi: openapi generation
- contract_graphql: schema validation

## Condições de parada
- Se OpenAPI conflitar com versão Swagger existente (não há)
- Se testes de contrato exigirem mock excessivo
- Se CI GitHub Actions não suportar validação contínua

## Riscos e pendências
- Risco: Testes de contrato podem ser frágeis sem ambiente isolado
- Pendência: Nenhuma

## Dependências
- Deve ser executado ANTES de qualquer migração de plataforma (EPIC-006/007/008/009)
- Necessita branch bleeding (EPIC-016) para isolamento

## Medições & KPIs
- Cobertura de contrato REST/GraphQL ≥ 80%
- Tempo de validação < 2 minutos por PR
- Zero regressões de contrato detectadas no pipeline