# Definition of Done (DoD)

## Introdução
O Definition of Done estabelece os critérios que uma tarefa deve atender para ser considerada completa. Isso garante qualidade, consistência e entregáveis prontos para produção.

## Critérios obrigatórios

### 1. Código
- [ ] Código implementado segue patterns do repositório
- [ ] Sem TODOs ou FIXMEs sem justificativa documentada
- [ ] Comments apenas para código não-óbvio
- [ ] Convenções de nomenclatura respeitadas

### 2. Testes
- [ ] Testes unitários escritos (>80% cobertura do novo código)
- [ ] Testes de integração quando触碰边界
- [ ] Testes de contrato para mudanças de API
- [ ] Todos os testes passando localmente
- [ ] Novos testes adicionados ao contrato de segurança

### 3. Documentação
- [ ] README ou documentação relevante atualizada
- [ ] APIs documentadas (OpenAPI/Swagger) se REST
- [ ] Schema GraphQL atualizado se aplicável
- [ ] Comentários de código complexo justificados

### 4. Qualidade técnica
- [ ] Build sem warnings ou erros
- [ ] Lint passando (sem violações)
- [ ] Typecheck passando (se aplicável)
- [ ] Code review aprovado por pelo menos um peer
- [ ] Sem dependências vulneráveis críticas

### 5. Segurança e compliance
- [ ] Secrets/Senhas não hardcoded
- [ ] Logs não contém PII
- [ ] Autorizações seguem padrões
- [ ] Input validation implementado

### 6. Operação
- [ ] Logs adequados para debugging
- [ ] Métricas se aplicável
- [ ] Tratamento de erros implementado
- [ ] Performance dentro de SLA se aplicável

## Critérios específicos por tipo de mudança

### Features
- [ ] Critérios de aceite verificados
- [ ] User story produz o valor esperado
- [ ] API contracts mantidos (REST + GraphQL)
- [ ] Migrações de banco testadas backward/forward
- [ ] Documentação de usuário atualizada

### Bugs
- [ ] Fix validado com caso de teste
- [ ] Root cause documentada
- [ ] Regressão mitigada
- [ ] Logs de depuração aprimorados se necessário

### Migrações técnicas
- [ ] Migrações/testes compatibilidade
- [ ] Rollback testado
- [ ] Performance benchmarkado
- [ ] Documentação de migração completa

### Refactoring
- [ ] Comportamento inalterado
- [ ] Testes existentes ainda passam
- [ ] Código mais simples/manutenível
- [ ] Technical debt reduzido

## Gates de lançamento

### Validação local
- [ ] `./gradlew clean build` sucesso
- [ ] `./gradlew test` 100% pass
- [ ] Aplicação sobe e responde
- [ ] smoke tests manuais passam

### Validação integrada
- [ ] Pipeline CI passando
- [ ] Deploy em staging validado
- [ ] Testes E2E validados
- [ ] Performance verificada (se aplicável)

## Não está completo se...

### Code smells
- Complexidade ciclomática alta (>10)
- Código duplicado significativo
- "Magic numbers" sem constante
- Exceptions não manejadas

### Testes
- Testes frágeis (flaky)
- Mock excessivo
- Sem testes para caminho crítico
- Dependências externas não mockadas

### Documentação
- README desatualizado
- Mudanças de API não documentadas
- Decisões arquiteturais não registradas

## Checklist final antes de fechar issue

### Verificação
- [ ] Issue criteria atendidos
- [ ] Commits seguem conventional commit
- [ ] Branch limpa, mergeável
- [ ] Versão/tag atualizada se necessário

### Pós-merge
- [ ] Issue closed no GitHub
- [ ] Release notes atualizadas
- [ ] Stakeholders comunicados
- [ ] Métricas coletadas

## Exceções

### Hotfixes
- [ ] Issue de hotfix aberta
- [ ] Risco aceito documentado
- [ ] Fixes completos aplicados

### MVPs
- [ ] MVP features flagadas
- [ ] Redução de escopo documentada
- [ ] Roadmap de completude claro

## Definição de "pronto para merge"
Uma PR está pronta para merge quando:
- All checks green
- Code review approved
- Minimum 1 business day wait (se for production)
- Conflicts resolved
- Labels de quality gates aplicados

## Pergunta final
> "Posso dormir tranquilo sabendo que este código está em?"

Se sim, está Done. Se não, precisa mais trabalho.