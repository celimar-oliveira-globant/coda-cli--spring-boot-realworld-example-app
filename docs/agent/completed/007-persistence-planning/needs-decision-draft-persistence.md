# [DECISION DRAFT] Estratégia de persistência para migração MyBatis → JPA

## Contexto
A aplicação mantém DDD + CQRS com coexistência REST e GraphQL. O write side usa repositórios de domínio implementados por MyBatis, enquanto o read side usa read services MyBatis com SQL dinâmico e paginação por cursor.

## Decisão necessária
Definir a estratégia de persistência para a fase de migração, especialmente para SQLite com JPA/Hibernate e para a convivência temporária entre stacks.

## Opções autorizadas
### Opção 1 — JPA para write side + read side temporariamente em MyBatis
- **Descrição:** Migrar primeiro repositórios de comando (agregados) para Spring Data JPA; manter read services MyBatis até segunda etapa.
- **Prós:** menor risco imediato, preserva contratos de consulta.
- **Contras:** convivência de duas tecnologias por mais tempo.
- **Impacto:** moderado; execução incremental e validável por contratos.

### Opção 2 — Migração completa (write + read) para JPA/Hibernate de uma vez
- **Descrição:** Substituir MyBatis em ambos os lados da arquitetura numa única fase.
- **Prós:** simplifica stack final rapidamente.
- **Contras:** alto risco de regressão em consultas, paginação e performance.
- **Impacto:** alto; exige janela maior e forte cobertura de regressão.

### Opção 3 — Write side em JPA + read side em JDBC/native (sem MyBatis)
- **Descrição:** Retirar MyBatis do read side e reimplementar consultas complexas em JDBC/projections.
- **Prós:** elimina dependência MyBatis mais cedo e mantém controle de SQL.
- **Contras:** aumento de esforço e possível duplicação de mapeamentos.
- **Impacto:** médio-alto; boa opção se o objetivo estratégico for remover MyBatis integralmente.

## Restrições
- Preservar contratos REST e GraphQL.
- Preservar DDD + CQRS.
- Não quebrar comportamento de paginação por cursor.
- Evitar alteração estrutural sem decisão explícita aprovada.

## Recomendação
Seguir **Opção 1** para reduzir risco e manter throughput: migrar write side primeiro, manter read side MyBatis até fechar paridade e observabilidade das consultas.

## Critérios de decisão
- **Performance:** latência e custo de consultas críticas (feed/articles/comments).
- **Manutenibilidade:** complexidade de código e clareza de mapeamento.
- **Risco:** probabilidade de regressão funcional entre REST/GraphQL.
- **Custo:** esforço de implementação e validação por etapa.
- **Outro:** compatibilidade real de SQLite com dialeto/estratégia de geração de schema.

## Prazo
Definir antes de iniciar implementação da sub-slice de persistência write side.

## Impacto de não decidir
Bloqueio da fase de Persistência, aumento de retrabalho e risco de decisões ad hoc em código crítico.

---
Observação operacional: abrir issue formal no template `.github/ISSUE_TEMPLATE/needs-decision.md` quando o repositório habilitar GitHub Issues.
