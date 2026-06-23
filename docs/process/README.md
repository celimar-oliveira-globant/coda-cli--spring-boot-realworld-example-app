# Processos e Templates

## Visão geral
Este diretório contém os processos, templates e definições que estabelecem a disciplina de desenvolvimento do projeto.

## Artefatos

### Templates de Issues
- `.github/ISSUE_TEMPLATE/feature.md` - Template para novas funcionalidades
- `.github/ISSUE_TEMPLATE/bug.md` - Template para report de bugs
- `.github/ISSUE_TEMPLATE/needs-decision.md` - Template para decisões arquiteturais

### Definições de processus
- `DoR.md` - Definition of Ready: critérios para iniciar o desenvolvimento
- `DoD.md` - Definition of Done: critérios para considerar uma tarefa completa

## Como usar

1. **Criar uma nova issue?** Use o template apropriado em `.github/ISSUE_TEMPLATE/`
2. **Verificar se está pronto para desenvolver?** Siga o checklist em `DoR.md`
3. **Verificar se está pronto para merge?** Siga o checklist em `DoD.md`
4. **Precisa de uma decisão técnica?** Abra uma issue usando o template `needs-decision.md`

## Relação com o Guia de Refatoração

Estes processos implementam as diretrizes de:
- GUIA-DE-REFATORACAO.md §6 (Disciplina de Issues)
- GUIA-DE-REFATORACAO.md §7 (Commits, branches)
- GUIA-DE-REFATORACAO.md §13 (Itens que NUNCA devem ser commitados)

## Integração com o workflow

Estes templates e definições são referenciados noROADMAP.md fase 1 (Fundação) e devem ser usados em todas as fases subsequentes.