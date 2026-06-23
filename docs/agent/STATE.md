# STATE — Agente

## Repositorio
- Nome: spring-boot-realworld-example-app
- Remote: git@github.com:celimar-oliveira-globant/spring-boot-realworld-example-app.git
- Branch: master

## Horizonte epicos
- Epic principal: Refatoracao e modernizacao da stack Conduit Backend
- Inicio: 2025-06-18
- Fase atual: PERSISTENCIA (slice 010 concluida - JPA em CI/CD)

## At slice(s) ativa
- Previous: `docs/agent/completed/011-remove-mybatis-adapters` (DONE)
- Current: Aguardando slice 012 (opcional) — Validacao em CI/CD
- Next: Slice 012 — Confirmar compilacao JPA em GitHub Actions

## Estado do repositorio
- Commit base: `ee17e31aafe733d98c4853c8b9a74d7f2f6c924a`
- Status: em alteracao (JPA ativado em CI/CD, workflow corrigido)

## Modo operacional
- Path: `standard_B` (codigo executavel + contratos)
- Agente: `planner`

## Contexto criado
- STATE.md atualizado
- OPERATING-GUIDE.md existente
- AGENTS.md reloaded
- context/* existente
- epics-backlog/* existente

## Ultima sincronizacao
- Data: 2026-06-23
- Turno: Conclusao slice 011 (MyBatis removido, JPA unificado)
- Evidencia: 4x MyBatis adapters removidos, 4x MyBatis tests removidos, /mybatis inteira removida, 4x testes de app migrados para JPA, build.gradle atualizado (JPA adicionado, MyBatis removido).

## Disciplina de issues
- Referencia operacional: **#0 (bloqueado)**

## Briefing — o que o proximo agente faz primeiro (Slice 012)
1. Ler `AGENTS.md` (raiz) — NUNCA pedir confirmacao para LOW/MEDIUM RISK.
2. Ler `docs/agent/completed/011-remove-mybatis-adapters/slice-011-final-summary.md`.
3. Iniciar slice 012 (opcional) — Validacao em CI/CD:
   - Fazer push das mudancas (build.gradle + testes + remocoes MyBatis)
   - Monitorar GitHub Actions: confirmar gates passam
   - Se compilacao falhar, analisar e corrigir
   - Se compilacao passar, documentar como sucesso
4. Gates esperados: compileTestJava, testContracts, spotlessCheck, Performance ✓
5. Nao parar — executar ate conclusao ou validacao CI/CD completa.
