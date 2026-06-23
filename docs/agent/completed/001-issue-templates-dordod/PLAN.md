# PLAN — 001-issue-templates-dordod

## Status
State: READY

## Objetivo
Criar issues templates e DoR/DoD para estabelecer disciplina de desenvolvimento.

## Escopo
- Incluído:
  - Criar template de issue para features
  - Criar template de issue para bugs
  - Criar template de issue para migrações (needs-decision)
  - Definir DoR (Definition of Ready)
  - Definir DoD (Definition of Done)
  - Configurar .git/info/exclude para itens locais
- Fora de escopo:
  - Mudar processo de approvals do GitHub
  - Implementar automação de CI/CD
- files_owned:
  - .github/ISSUE_TEMPLATE/
  - docs/
  - .git/info/exclude

## Origem e fase
- Fase (ROADMAP): 1 — Fundação
- Documento/bloco de origem: GUIA-DE-REFATORACAO.md §6 (DoR/DoD) e §7 (Commits/branches)
- context_sources:
  - documentacao: ["documentacao/GUIA-DE-REFATORACAO.md"]
  - skills: []
  - design: null
- affects_design_system_core: false

## Dados, segurança e compliance
- Dados envolvidos / sensibilidade: Nenhum
- Permissões / minimização / mascaramento: N/A
- Auditoria / log (sem PII, sem secrets): N/A
- Revisão humana: Apenas dos templates para clareza

## API, entidades e integrações
- Endpoints/contratos / entidades/tabelas / integrações externas / jobs/eventos: Nenhuma

## Critérios de aceite
- [ ] Templates de issue criados em .github/ISSUE_TEMPLATE/
- [ ] Template para feature com escopo, critérios e checkpoints
- [ ] Template para bug com steps de reprodução e impacto
- [ ] Template para needs-decision com opções autorizadas
- [ ] DoR definindo critérios pré-desenvolvimento
- [ ] DoD definindo critérios pós-desenvolvimento
- [ ] .git/info/exclude configurado para itens locais
- [ ] Documentação atualizada em docs/ referenciando os templates

## Operational path & risk
- risk_category: A   # gatilho: apenas templates/docs, sem fronteira de confiança
- operational_path: fast_A

## Model Profile
```yaml
risk_category: A
planner:   { tier: light, effort: low }
generator: { tier: light, effort: low }
evaluator: { tier: light, effort: low }
reviewer:  { tier: light, effort: low }
cross_family_evaluator: false
budget_max_usd: 7.50
rationale: |
  Categoria A com gatilho de apenas criação de templates/documentação.
  Tier light para todos os papéis devido à simplicidade da tarefa.
  Esforço baixo pois envolve apenas edição de arquivos .md.
```

## Deterministic gates (a rodar antes de READY)
- lint (markdownlint se disponível)
- verify_templates_exist

## Condições de parada
- Se GitHub não suportar custom templates no repositório
- Se templates exigirem mudança no fluxo atual de approvals
- Se DoD/DoR conflitar com processos existentes não documentados

## Riscos e pendências
- Risco: Templates não serem adotados pelo time
- Pendência: Nenhuma