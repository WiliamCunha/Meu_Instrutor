# Matriz de Rastreabilidade - Meu Instrutor

**Versao:** 1.0
**Data:** 22/07/2026
**Proposito:** relacionar requisitos e tarefas do backlog ao codigo, testes e evidencias disponiveis.
**Responsavel:** Wiliam Thiago Braz Da Cunha

## Regras de uso

- Cada tarefa iniciada deve ter uma linha antes de ser marcada como concluida.
- Uma linha sem codigo ou teste deve indicar `Nao aplicavel` ou `Pendente`, nunca omitir a lacuna.
- Evidencias devem ser verificaveis no repositorio, no GitHub ou no resultado de validacao registrado.
- Esta matriz cobre as tarefas concluidas ate esta data. As demais devem ser incluidas antes do inicio de sua implementacao.

## Governanca e baseline

| Requisito/Tarefa | Codigo ou configuracao | Teste/validacao | Evidencia | Estado |
|---|---|---|---|---|
| GOV-001 | Nao aplicavel | Revisao documental | `docs/registro-de-decisoes-iniciais.md` | Concluido |
| GOV-002 | Nao aplicavel | Revisao documental | `docs/registro-de-decisoes-iniciais.md` | Concluido |
| GOV-003 | Nao aplicavel | Revisao documental; reavaliar apos GOV-004 | `docs/registro-de-decisoes-iniciais.md` | Concluido provisoriamente |
| GOV-004 | Nao aplicavel | Pendente de definicao institucional | `docs/registro-de-decisoes-iniciais.md` | Bloqueado |
| GOV-005 | Nao aplicavel | Revisao documental | `docs/registro-de-decisoes-iniciais.md` | Concluido |
| GOV-006 | `AGENTS.md` e regras de desenvolvimento | Revisao documental | `docs/registro-de-decisoes-iniciais.md` | Concluido |
| GOV-007 | Nao aplicavel | Revisao de riscos e prazos | `docs/registro-de-riscos.md` | Concluido |
| GOV-008 | Nao aplicavel | Revisao do fluxo de aceite | `docs/processo-de-aceite-de-riscos.md` | Concluido |
| GOV-009 | Nao aplicavel | Revisao da cadencia | `docs/cadencia-de-desenvolvimento.md` | Concluido |
| GOV-010 | Nao aplicavel | Revisao dos canais definidos | `docs/canais-de-comunicacao-e-suporte.md` | Concluido |
| GOV-011 | Nao aplicavel | Revisao desta matriz | `docs/matriz-de-rastreabilidade.md` | Concluido |
| GOV-012 | Nao aplicavel | Revisao de escopo e status de implementacao | `docs/documentacao-funcional-original.md` | Concluido |
| REP-001 | `.gitignore` | Revisao do estado do repositorio | `docs/revisao-baseline-repositorio.md` | Concluido |
| REP-002 | `.gitignore` | Varredura de segredos documentada | `docs/revisao-segredos-baseline.md` | Concluido |
| REP-003 | `.gitignore` | Revisao das regras de exclusao | `docs/todo-desenvolvimento.md` | Concluido |
| REP-004 | `docs/politica-de-branches.md`, branch local `main` | Verificacao de branch local | `docs/politica-de-branches.md` | Concluido localmente; configuracao remota pendente |
| REP-005 | Protecao remota de `main` no GitHub | Revisao obrigatoria e check `Build, Unit Tests and Lint` configurados | `docs/politica-de-branches.md` | Concluido; workflow ainda precisa ser integrado via pull request |
| REP-006 | `README.md` | Revisao documental | `README.md` | Concluido |
| REP-007 | `CONTRIBUTING.md` | Revisao documental | `CONTRIBUTING.md` | Concluido |
| REP-008 | `CHANGELOG.md` | Revisao documental | `CHANGELOG.md` | Concluido |
| REP-009 | `docs/adr/ADR-001-separacao-mvp-e-escopo-ampliado.md` | Revisao documental | ADR-001 | Concluido |
| REP-010 | Commit `0937a37` e tag `baseline-auditado-20260722` | `compileDebugKotlin` | Historico Git local | Concluido |
| DOC-015 | `docs/doumentacao.txt` | Revisao documental | `docs/doumentacao.txt` | Concluido |

## Build e dependencias

| Requisito/Tarefa | Codigo ou configuracao | Teste/validacao | Evidencia | Estado |
|---|---|---|---|---|
| BUILD-001 | `gradle/libs.versions.toml` | `compileDebugKotlin` | `docs/todo-desenvolvimento.md` e `docs/auditoria-tecnica.md` | Concluido |
| BUILD-002 | `gradle/libs.versions.toml`, `app/build.gradle.kts` | `compileDebugKotlin` | `docs/todo-desenvolvimento.md` e `docs/auditoria-tecnica.md` | Concluido |
| BUILD-003 | `gradle/libs.versions.toml`, `app/build.gradle.kts` | `compileDebugKotlin` | `docs/todo-desenvolvimento.md` e `docs/auditoria-tecnica.md` | Concluido |
| BUILD-004 | `gradle/libs.versions.toml` | Compilacao e testes unitarios registrados | `docs/todo-desenvolvimento.md` e `docs/auditoria-tecnica.md` | Concluido |
| BUILD-005 | `app/build.gradle.kts` | `compileDebugKotlin` | `docs/todo-desenvolvimento.md` | Concluido |

## Itens pendentes

As tarefas abertas de seguranca, sessao, banco, armazenamento, auditoria, privacidade, arquitetura, UI, MVP e release ainda nao possuem rastreabilidade completa. Cada uma deve receber uma linha nesta matriz antes de ser marcada como concluida.
