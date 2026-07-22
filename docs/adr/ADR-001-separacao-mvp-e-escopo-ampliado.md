# ADR-001: Separacao entre MVP seguro e escopo ampliado

**Status:** Aceita
**Versao:** 1.0
**Data:** 22/07/2026
**Proposito:** registrar a decisao de limitar o desenvolvimento imediato ao MVP seguro.
**Responsavel:** Wiliam Thiago Braz Da Cunha

## Contexto

O aplicativo possui documentacao que inclui usuarios, clientes/alunos, instrutores, processos CNH, turmas, aulas, frequencia, avaliacoes, relatorios e integracao institucional. A auditoria tecnica identificou riscos abertos em credenciais, migracoes, backup, sessao, integridade e auditoria.

Implementar o escopo ampliado antes de resolver esses riscos aumentaria a superficie de dados, regras e autorizacoes sem uma base segura e testavel.

## Decisao

O desenvolvimento imediato fica restrito ao MVP seguro:

- Autenticacao local segura.
- Usuarios e perfis autorizados.
- Clientes/alunos e instrutores.
- Processos CNH e suas transicoes.
- Sessao, auditoria transacional e exportacoes controladas.
- Privacidade, exclusao, acessibilidade e testes necessarios ao MVP.

Turmas, aulas, matriculas, frequencia, avaliacoes, desempenho, backend, sincronizacao e integracoes institucionais permanecem fora do escopo ate a conclusao dos gates aplicaveis e aprovacao formal de necessidade.

## Consequencias

- Novas tarefas do escopo ampliado nao devem iniciar enquanto os riscos P0 e gates do MVP estiverem abertos.
- Documentacao e UI devem identificar recursos futuros como planejados, nao como entregues.
- O MVP deve priorizar migracoes, autorizacao, privacidade, auditoria e testes antes de novas capacidades.

## Evidencias relacionadas

- `docs/registro-de-decisoes-iniciais.md` (`GOV-005` e `GOV-006`).
- `docs/plano-de-desenvolvimento.md`.
- `docs/auditoria-tecnica.md`.
- `docs/documentacao-funcional-original.md`.
