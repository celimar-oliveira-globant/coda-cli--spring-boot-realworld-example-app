# LESSONS LEARNED — 001-issue-templates-dordod

## Visão Geral
Primeira slice executada no novo processo de agentes com papéis definidos. Implementação de templates de issue e documentação DoR/DoD para estabelecer disciplina de desenvolvimento.

## O que funcionou bem

### Processo
- **Separação clara de papéis**: planner → builder → evaluator → reviewer → closer
- **Fast path para categoria A**: Sem burocracia desnecessária para mudanças de baixo risco
- **Verificação por critérios objetivos**: Checklist baseado nos critérios de aceite
- **Documentação de rota**: Cada etapa deixou trilha clara no PROGRESS.md

### Implementação
- **Templates úteis e práticos**: Estruturados para capturar informação essencial sem sobrecarga
- **Alinhamento ao guia existente**: Referências explícitas ao GUIA-DE-REFATORACAO.md
- **DoD/DoR adequados**: critérios SMART e verificáveis

## Desafios encontrados

### Ferramentas
- **markdownlint não disponível**: Verificação manual de sintaxe Markdown foi necessária
- **Impacto**: Baixo - verificação visual suficiente para este escopo

### Coordenação
- **Mudança de estado manual**: Necessidade de atualizar STATE.md manualmente a cada transição
- **Sugestão**: Automatizar atualizações via script quando possível

## Lições para próximas slices

### Processo
1. **Verificar disponibilidade de ferramentas antes** de incluir como deterministic gate
2. **Documentar riscos residuais** já na fase de planejamento para gestão posterior
3. **Considerar automação de状态的更新** para reduzir trabalho manual

### Conteúdo
1. **Templates devem evoluir com base no uso real**: Monitorar adoção e ajustar
2. **DoR/DoD podem ser específicos por tipo de slice**: Considerar templates baseados em categoria
3. **Integração com GitHub Actions**: Futuramente automatizar verificações

### Técnico
1. **UTF-8 integrity**: Sempre verificar encoding em arquivos novos
2. **Versionamento de documentação**: Considerar versionamento dos próprios templates

## Métricas da slice
- Duração: 1 dia (planejamento + implementação + revisão)
- Arquivos criados: 7 (3 templates + 2 process docs + 2 docs de processo)
- Gates passados: 2/2 (existência de templates, git exclude)
- Risco residual: Adoção dos templates

## Próximos passos
- Monitorar uso dos templates nas próximas issues
- Evoluir templates baseado em feedback real
- Explorar automação de verificação de DoR/DoD
- Considerar integração com CI para validar preenchimento

 ---