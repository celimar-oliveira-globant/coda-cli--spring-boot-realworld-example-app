# Slice 007 - Persistencia (MyBatis -> JPA)

## Status: EM EXECUCAO (007.1, 007.2 e 007.3 concluidas)

## Referencia de rastreio
- Issue: **#0 (bloqueado)** - GitHub Issues desabilitado no repositorio.

## Objetivo da slice
Planejar a migracao de persistencia com seguranca de arquitetura e contrato, sem iniciar alteracao estrutural sem decisao explicita.

## Concluido neste turno
1. Inventario inicial dos acoplamentos MyBatis (write + read + XML) realizado.
2. Mapa de impacto em camadas REST/GraphQL atualizado.
3. Rascunho de decisao arquitetural (formato `needs-decision`) preparado para SQLite + JPA.
4. Plano de execucao com sub-slices definido.
5. Sub-slice 007.1 executada: baseline JPA em coexistencia com MyBatis (sem troca de wiring de repositorios).
6. Sub-slice 007.2 executada: adapter JPA para `UserRepository` implementado com ativacao via profile `jpa-user-repository`.
7. Entidades/repositories JPA de usuario e follow adicionados (`JpaUserEntity`, `JpaFollowRelationEntity`, `JpaFollowRelationId`, repositorios Spring Data).
8. Conversao dominio-persistencia formalizada com `User.fromPersistence(...)`.
9. Qualidade validada: `compileTestJava`, `testContracts`, `spotlessCheck` verdes (com `spotlessApply` aplicado).
10. Disciplina de issue validada: nova tentativa de criar issue via `gh issue create` falhou porque o repositorio permanece com Issues desabilitadas.
11. Verificacao de slices concluidas em `docs/agent/work/`: nenhuma slice elegivel para mover neste turno.

## Artefatos gerados
- `docs/agent/work/007-persistence-planning/inventory-mybatis-couplings.md`
- `docs/agent/work/007-persistence-planning/needs-decision-draft-persistence.md`
- `docs/agent/work/007-persistence-planning/execution-plan.md`

## Proximos passos imediatos
1. Iniciar sub-slice 007.3 (`ArticleRepository` + `ArticleFavoriteRepository` em adapters JPA).
2. Definir estrategia de ativacao progressiva para adapters JPA (rollout por profile e checks de regressao).
3. Preparar validacao de contratos REST/GraphQL para fluxos de artigo/favorito.
4. Abrir `needs-decision` oficial assim que o repositorio habilitar Issues.

## Criterios de saida do planejamento
- Escopo tecnico da migracao quebrado em sub-slices executaveis.
- Riscos e decisoes obrigatorias explicitados e aprovados.
- Ordem de implementacao compativel com DDD + CQRS e contratos REST/GraphQL.
