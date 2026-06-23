# Guia de Operacao do Agente

## Estado atual
- Repositorio: Spring Boot Realworld ExampleApp (Conduit)
- Stack: Java 11 + Spring Boot 2.6.3 + MyBatis + SQLite
- Arquitetura: DDD + CQRS, coexistencia REST + GraphQL (Netflix DGS)
- Ultima analise: 2025-06-18 (auditoria brownfield)

## Workflow padrao
1. **Onboarding (Prompt 00)**: Criar contexto inicial (STATE, CHARTER, ROADMAP, SOURCES)
2. **Planejar (Prompt 01)**: Planejar e triar uma slice
3. **Implementar (Prompt 02)**: Implementar dentro do escopo
4. **Avaliar (Prompt 03)**: Verificar independentemente
5. **Revisar seguranca (Prompt 04)**: Para slices C/D
6. **Encerrar (Prompt 05)**: Closeout e atualizacao de estado

## Regras criticas
- PRESERVAR arquitetura DDD + CQRS e coexistencia REST + GraphQL
- PRESERVAR contrato REST e GraphQL (paridade obrigatoria)
- NAO decidir trade-offs estruturais sozinho (abrir issue needs-decision)
- SEGUIR GUIA-DE-REFATORACAO.md como fonte de verdade
- NAO commitar docs/ nem artefatos locais (.git/info/exclude)
- CONSULTAR AGENTS.md para politica de confirmacoes (LOW RISK = SEM ASK_USER)

## Pontos de atencao imediatos
- Stack antiga: Spring Boot 2.6.3, Java 11, Gradle 7.4
- WebSecurityConfigurerAdapter depreciado (removido no SB3+)
- 40 usos de javax.* -> jakarta.* obrigatorio no SB3+/4
- 74 usos de Joda-Time acoplados a persistencia
- MyBatis -> JPA_migration e maior risco tecnico (SQLite sem dialeto oficial)

## Caminhos de escala (risco A-D)
- trivial: docs/typo/formatacao
- fast_A: codigo sem fronteira de confianca
- standard_B: toca codigo executavel ou DB
- strict_C_D: toca auth, secrets, externo, crypto, dados regulados

## Rasgos estrategicos (do GUIA)
1. Fundacao -> 2. Rede de seguranca (testes de contrato) -> 3. Plataforma (Gradle/Java/Spring) -> 4. Persistencia (JPA) -> 5. Features -> 6. Qualidade -> 7. Operacao

## Politica de confirmacao (vale para todos os papeis 01-05 e para o 99)
NUNCA solicite confirmacao para operacoes low/medium risk (allowlist do AGENTS.md:
navegacao, leitura, mv/cp/mkdir, git *, build/test, edicao de arquivos).
Execute-as direto e registre o resultado.

Pausas (ask_user) sao permitidas APENAS em tres casos:
  (a) pending_decision arquitetural — escolha de stack/framework/banco;
  (b) red flag de seguranca em slice C/D;
  (c) aprovacao humana obrigatoria de C/D antes do merge.
Fora desses tres casos: nao pergunte — execute e siga ao proximo passo.
