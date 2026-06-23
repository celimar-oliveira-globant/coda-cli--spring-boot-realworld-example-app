# Definition of Ready (DoR)

## Introdução
O Definition of Ready estabelece os critérios que uma issue deve atender antes de iniciar o desenvolvimento. Isso garante clareza, completude e redução de retrabalho.

## Critérios obrigatórios

### 1. Titulação e classificação
- [ ] Título seguindo padrão: `[TIPO] breve descrição`
- [ ] Labels aplicadas: `type: feature|bug|decision|chore`
- [ ] Sprint/Release atribuída (se aplicável)

### 2. Contexto e escopo
- [ ] Contexto claro do problema ou necessidade
- [ ] Proposta de solução bem definida
- [ ] Escopo explícito (incluído vs fora de escopo)

### 3. Critérios de aceite
- [ ] Critérios de aceite SMART (Específicos, Mensuráveis, Atingíveis, Relevantes, Temporais)
- [ ] Critérios testáveis e verificáveis

### 4. Análise de impacto
- [ ] Impacto no contrato API (REST/GraphQL) avaliado
- [ ] Migrações de banco documentadas (se aplicável)
- [ ] Dependências identificadas e validadas

### 5. Aspectos técnicos
- [ ] Arquitetura respeitada (DDD + CQRS)
- [ ] Invariantes do domínio preservadas
- [ ] Pontos de permissão (GUIA-DE-REFATORACAO.md §14) resolvidos

### 6. Testes
- [ ] Estratégia de testes definida
- [ ] Casos de borda considerados
- [ ] Dados de teste preparados (se aplicável)

### 7. Conformidade com o guia
- [ ] Mapeamento para GUIA-DE-REFATORACAO.md claro
- [ ] Seção específica (§4.x) identificada
- [ ] Riscos da seção §16 avaliados

## Critérios específicos por tipo

### Features
- [ ] Valor para o negócio claro
- [ ] User story ou caso de uso completo
- [ ] Métricas de sucesso definidas

### Bugs
- [ ] Passos para reproduzir claros
- [ ] Comportamento esperado vs atual
- [ ] Logs e evidências anexados

### Decisões arquiteturais
- [ ] Opções autorizadas apresentadas
- [ ] Análise trade-off completa
- [ ] Recomendação justificada

## Gates de validação
### Checklist técnico
- [ ] Não conflita com的在trabalho ativo
- [ ] Recursos necessários disponíveis
- [ ] Conhecimento técnico presente na equipe

### Checklist de processo
- [ ] Issue revisada por pelo menos um peer
- [ ] Estimativa de esforço razoável
- [ ] Risco mitigado aceitável

## Exceções
Em casos de emergência (hotfix), o DoR pode ser relaxado, mas:
1. Pós-mortem obrigatório
2. Retrospectiva de processo
3. Documentação补完

## Definição de "não está pronto"
Uma issue NÃO está pronta se:
- Ambiguidade no escopo
- Critérios de aceite não testáveis
- Dependências não resolvidas
- Impacto nos invariantes não avaliado
- Ponto de permissão pendente

## Última verificação
Antes de iniciar o desenvolvimento, faça a pergunta:
> "Se eu começar agora, sei exatamente o que fazer, como testar e quando terminar?"

Se a resposta for "não", a issue não está pronta.